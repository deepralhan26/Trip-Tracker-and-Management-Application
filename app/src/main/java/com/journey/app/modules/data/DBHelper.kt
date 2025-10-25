package com.journey.app.modules.data

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import android.util.Log


class DBHelper(context: Context):
    SQLiteOpenHelper(context,DATABASE_NAME,null,DATABASE_VERSION) {

    companion object {
        // Database version, name, table name and columns are defined here as constants.

        private const val PURPOSE_COL = "Purpose"
        private val DATABASE_NAME = "ARRYA"
        private val DATABASE_VERSION = 1
        val TABLE_NAME = "Trip"
        val ID_COL = "id"
        val START_LAT_COL = "start_lat"
        val START_LON_COL = "start_lon"
        val START_TIME_COL = "start_time"
        val END_LAT_COL = "end_lat"
        val END_TIME_COL = "end_time"
        val END_LON_COL = "end_lon"
        val DIS_COL = "distance"
        val USER_COL = "user"
    }
    // creation of tables
    override fun onCreate(db: SQLiteDatabase?) {

        val createTableTrips = ("CREATE TABLE " + TABLE_NAME + "("
                + ID_COL + " INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                USER_COL + " TEXT, " +
                START_TIME_COL + " TEXT, " +
                START_LAT_COL + " TEXT, " +
                START_LON_COL + " TEXT, " +
                END_TIME_COL + " TEXT, " +
                END_LAT_COL + " TEXT, " +
                END_LON_COL + " TEXT, " +
                DIS_COL + " REAL, " +
                PURPOSE_COL + " TEXT " + ")")
        db?.execSQL(createTableTrips)

    }
    // Called when the database needs to be upgraded. This method will only be called if a database already exists
    // on disk with the same DATABASE_NAME, but the DATABASE_VERSION is lower than the version of the current application.
    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db!!.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }
    // Insert Student data into SQLite
    fun startTrip(t1: TripModel): Long {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put(START_TIME_COL, t1.startTime)
        values.put(START_LAT_COL, t1.startLati)
        values.put(START_LON_COL, t1.startLong)
        values.put(PURPOSE_COL, t1.purpose)
        values.put(END_LAT_COL ,t1.endLati)
        values.put(END_LON_COL , t1.endLong)
        values.put(END_TIME_COL , t1.endTime)
        values.put(DIS_COL , t1.distance)
        values.put(USER_COL , t1.user)

        val success = db.insert(TABLE_NAME, null, values)
        db.close()
        return success
    }
    // Get all Students data from SQLite
    fun getLastTrip(): TripModel{
        var trp : TripModel = TripModel(endLati = "dummy obj")

        val selectQuery = "SELECT * FROM $TABLE_NAME  WHERE id=(SELECT MAX(id) FROM $TABLE_NAME)"
        val db = this.readableDatabase
        val cursor: Cursor?
        try {
            cursor = db.rawQuery(selectQuery, null)
        } catch (e: Exception) {
            // If an exception is thrown during the query execution,the stack trace is printed if caught
            e.printStackTrace()
            // The SELECT query is executed again
            db.execSQL(selectQuery)
            // If an error occurs, an empty ArrayList is returned.
            return trp
        }
        if (cursor.moveToFirst()) {
            // loop, we traverse each row in the result set.
            do {

                try {
                    // Get the data for each student from the cursor using column names.
                    val id = cursor.getInt(cursor.getColumnIndexOrThrow(ID_COL))
                    val user =  cursor.getString(cursor.getColumnIndexOrThrow(USER_COL))
                    val startLati = cursor.getString(cursor.getColumnIndexOrThrow(START_LAT_COL))
                    val startLong = cursor.getString(cursor.getColumnIndexOrThrow(START_LON_COL))
                    val startTime = cursor.getString(cursor.getColumnIndexOrThrow(START_TIME_COL))
                    val endLong = cursor.getString(cursor.getColumnIndexOrThrow(END_LON_COL))
                    val endTime = cursor.getString(cursor.getColumnIndexOrThrow(END_TIME_COL))
                    val endLati = cursor.getString(cursor.getColumnIndexOrThrow(END_LAT_COL))
                    val distance = cursor.getDouble(cursor.getColumnIndexOrThrow(DIS_COL))
                    val purpose = cursor.getString(cursor.getColumnIndexOrThrow(PURPOSE_COL))


                   trp = TripModel(user = user, startLati = startLati , startLong = startLong , startTime = startTime , endLati = endLati , endLong = endLong , endTime = endTime , distance = distance , purpose = purpose)

                } catch (e: Exception) {
                    // If an exception is thrown during the data retrieval, it is caught here and the stack trace is printed.
                    e.printStackTrace()
                }
                // The loop continues moving to the next row until there are no more rows in the result set.
            } while (cursor.moveToNext())
        }
        return trp
    }
    fun getAllTrips(): ArrayList<TripModel> {
        // A new ArrayList of StudentModel is created to store the students fetched from the database.
        val tripList: ArrayList<TripModel> = ArrayList<TripModel>()
        //SELECT QUERY - fetch all rows from the student table.
        val selectQuery = "SELECT * FROM $TABLE_NAME"
        // A readable database instance
        val db = this.readableDatabase
        // Cursor is used to read the result set returned
        val cursor: Cursor?

        try {
            cursor = db.rawQuery(selectQuery, null)
        } catch (e: Exception) {
            // If an exception is thrown during the query execution,the stack trace is printed if caught
            e.printStackTrace()
            // The SELECT query is executed again
            db.execSQL(selectQuery)
            // If an error occurs, an empty ArrayList is returned.
            return ArrayList()
        }
         //function is used to move the cursor to the first row in the result set.
        if (cursor.moveToFirst()) {
            // loop, we traverse each row in the result set.
            do {

                try {
                    // Get the data for each student from the cursor using column names.
                    val id = cursor.getInt(cursor.getColumnIndexOrThrow(ID_COL))

                    val user =  cursor.getString(cursor.getColumnIndexOrThrow(USER_COL))
                    val startLati = cursor.getString(cursor.getColumnIndexOrThrow(START_LAT_COL))
                    val startLong = cursor.getString(cursor.getColumnIndexOrThrow(START_LON_COL))
                    val startTime = cursor.getString(cursor.getColumnIndexOrThrow(START_TIME_COL))
                    val endLong = cursor.getString(cursor.getColumnIndexOrThrow(END_LON_COL))
                    val endTime = cursor.getString(cursor.getColumnIndexOrThrow(END_TIME_COL))
                    val endLati = cursor.getString(cursor.getColumnIndexOrThrow(END_LAT_COL))
                    val distance = cursor.getDouble(cursor.getColumnIndexOrThrow(DIS_COL))
                    val purpose = cursor.getString(cursor.getColumnIndexOrThrow(PURPOSE_COL))


                    tripList.add(TripModel(user = user, startLati = startLati , startLong = startLong , startTime = startTime , endLati = endLati , endLong = endLong , endTime = endTime , distance = distance , purpose = purpose))

                } catch (e: Exception) {
                    // If an exception is thrown during the data retrieval, it is caught here and the stack trace is printed.
                    e.printStackTrace()
                }
                // The loop continues moving to the next row until there are no more rows in the result set.
            } while (cursor.moveToNext())
        }
        // Close the cursor and database when you're finished with them.
        cursor.close()
        db.close()
        // Return the ArrayList with the students.
        return tripList
    }
    // Update Student data in SQLite
    fun endTrip(t1: TripModel): Int {
        val db = this.writableDatabase
        val values = ContentValues()

        values.put(START_TIME_COL, t1.startTime)
        values.put(START_LAT_COL, t1.startLati)
        values.put(START_LON_COL, t1.startLong)
        values.put(PURPOSE_COL, t1.purpose)
        values.put(END_LAT_COL ,t1.endLati)
        values.put(END_LON_COL , t1.endLong)
        values.put(END_TIME_COL , t1.endTime)
        values.put(DIS_COL , t1.distance)
        values.put(USER_COL , t1.user)

        val success = db.update(TABLE_NAME, values, "id=(SELECT MAX(id) FROM $TABLE_NAME)", null)
        db.close()
        return success
    }
    fun deleteTripbyID(): Int{
        val db= this.writableDatabase
        val success = db.delete(TABLE_NAME,"id=(SELECT MIN(id) FROM $TABLE_NAME)",null)
        db.close()
        return success
    }
    fun getAllTripsOnDate(date : String): ArrayList<TripModel> {
        // A new ArrayList of StudentModel is created to store the students fetched from the database.
        val tripList: ArrayList<TripModel> = ArrayList<TripModel>()
        //SELECT QUERY - fetch all rows from the student table.
        val selectQuery =   "SELECT * FROM $TABLE_NAME WHERE (SUBSTR($START_TIME_COL, 1 , 10) = '$date');";
        // A readable database instance
        val db = this.readableDatabase
        // Cursor is used to read the result set returned
        val cursor: Cursor?

        try {
            cursor = db.rawQuery(selectQuery, null)
        } catch (e: Exception) {
            // If an exception is thrown during the query execution,the stack trace is printed if caught
            e.printStackTrace()
            // The SELECT query is executed again
            db.execSQL(selectQuery)
            // If an error occurs, an empty ArrayList is returned.
            return ArrayList()
        }
        //function is used to move the cursor to the first row in the result set.
        if (cursor.moveToFirst()) {
            // loop, we traverse each row in the result set.
            do {

                try {
                    // Get the data for each student from the cursor using column names.
                    val id = cursor.getInt(cursor.getColumnIndexOrThrow(ID_COL))

                    val user =  cursor.getString(cursor.getColumnIndexOrThrow(USER_COL))
                    val startLati = cursor.getString(cursor.getColumnIndexOrThrow(START_LAT_COL))
                    val startLong = cursor.getString(cursor.getColumnIndexOrThrow(START_LON_COL))
                    val startTime = cursor.getString(cursor.getColumnIndexOrThrow(START_TIME_COL))
                    val endLong = cursor.getString(cursor.getColumnIndexOrThrow(END_LON_COL))
                    val endTime = cursor.getString(cursor.getColumnIndexOrThrow(END_TIME_COL))
                    val endLati = cursor.getString(cursor.getColumnIndexOrThrow(END_LAT_COL))
                    val distance = cursor.getDouble(cursor.getColumnIndexOrThrow(DIS_COL))
                    val purpose = cursor.getString(cursor.getColumnIndexOrThrow(PURPOSE_COL))


                    tripList.add(TripModel(user = user, startLati = startLati , startLong = startLong , startTime = startTime , endLati = endLati , endLong = endLong , endTime = endTime , distance = distance , purpose = purpose))

                } catch (e: Exception) {
                    // If an exception is thrown during the data retrieval, it is caught here and the stack trace is printed.
                    e.printStackTrace()
                }
                // The loop continues moving to the next row until there are no more rows in the result set.
            } while (cursor.moveToNext())
        }
        // Close the cursor and database when you're finished with them.
        cursor.close()
        db.close()
        // Return the ArrayList with the students.
        return tripList
    }
}

