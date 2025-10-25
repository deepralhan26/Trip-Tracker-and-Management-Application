package com.journey.app.modules.tripsummary.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.journey.app.modules.data.*
import com.journey.app.R
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date


class TripSummaryAdapter : RecyclerView.Adapter<TripSummaryAdapter.StudentViewHolder>() {

  private var stdList: ArrayList<TripModel> = ArrayList()
  private var onClickItem: ((TripModel) -> Unit)? = null

  fun addItems(items: ArrayList<TripModel>) {
    this.stdList = items
    notifyDataSetChanged()
  }

  fun setOnclickItem(callback: (TripModel) -> Unit) {
    this.onClickItem = callback
  }

  override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = StudentViewHolder(
    LayoutInflater.from(parent.context).inflate(R.layout.row_view_trip, parent, false)
  )

  override fun onBindViewHolder(holder: TripSummaryAdapter.StudentViewHolder, position: Int) {
    val std = stdList[position]
    holder.bindView(std)
    holder.itemView.setOnClickListener { onClickItem?.invoke(std) }

  }

  override fun getItemCount(): Int {
    return stdList.size
  }

  class StudentViewHolder(var view: View) : RecyclerView.ViewHolder(view) {

    private var startCordi = view.findViewById<TextView>(R.id.txtRecyclerView)
    private var startTime = view.findViewById<TextView>(R.id.txtTime)
    private var endCordi = view.findViewById<TextView>(R.id.txtObjectAdapter)
    private var endTime = view.findViewById<TextView>(R.id.txtTimeOne)
    private var distance = view.findViewById<TextView>(R.id.txtDistance)
    private var duration = view.findViewById<TextView>(R.id.txtDuration)


    fun bindView(trp: TripModel) {

      startCordi.text = "${trp.startLati},${trp.startLong}"
      startTime.text = "${trp.startTime}"
      endCordi.text = "${trp.endLati},${trp.endLong}"
      endTime.text = "${trp.endTime}"
      if(trp.distance == -1.0){
        distance.text = "0.0"
      }else{
        distance.text = (trp.distance.toString() + " KM")
      }

      val dateFormat = SimpleDateFormat(
        "dd/MM/yyyy HH:mm:ss"
      )

      var startDate: Date;
      if(trp.startTime != "-1"){
        startDate= dateFormat.parse(trp.startTime)
      }else{
        startDate = Calendar.getInstance().time
      }
      var endDate: Date
      if(trp.endTime != "Yet To End"){
        endDate= dateFormat.parse(trp.endTime)
      }else{
        endDate =Calendar.getInstance().time
      }
      val diff: Long = endDate.getTime() - startDate.getTime()
      val seconds = diff / 1000
      val minutes = seconds / 60
      val hours = minutes / 60
      val days = hours / 24
      val updatedMinutes = minutes - 60*hours

      duration.text = "$hours H $updatedMinutes M"

    }
  }
}

