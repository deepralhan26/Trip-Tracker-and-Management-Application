package com.journey.app.modules.data

data class TripModel(
    var user: String = "a",
    var startLati : String = "-1",
    var startLong : String = "-1",
    var startTime : String = "-1",
    var endLati : String = "Yet To End",
    var endLong : String = "Yet To End",
    var endTime : String = "Yet To End",
    var purpose : String = "-1",
    var distance :Double = -1.0

)
