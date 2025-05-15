package org.app.rewheel.utils

import org.json.JSONArray
import org.json.JSONException
import org.osmdroid.util.GeoPoint


class JsonGeoPointsUtil {
    fun parseGeoPoints(jsonString: String): List<GeoPoint> {
      try {
          val geoPoints = mutableListOf<GeoPoint>()
          val jsonArray = JSONArray(jsonString)
          for (i in 0 until jsonArray.length()) {
              val jsonObject = jsonArray.getJSONObject(i)
              val lat = jsonObject.getDouble("lat")
              val lng = jsonObject.getDouble("lng")
              geoPoints.add(GeoPoint(lat, lng))
          }
          return geoPoints
      }catch (e: JSONException){
          return listOf()
      }
    }
}