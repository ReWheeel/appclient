package org.app.rewheel.utils

import com.ionspin.kotlin.bignum.integer.BigInteger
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
    fun geoPointsToString(geoPoints: List<GeoPoint>): String {
        return geoPoints.joinToString(prefix = "[", postfix = "]", separator = ",") { point ->
            "{\"lat\":${point.latitude},\"lng\":${point.longitude}}"
        }
    }

    fun calculateTotalDistance(geoPoints: List<GeoPoint>): Double {
        var totalDistance = 0.0
        for (i in 0 until geoPoints.size - 1) {
            totalDistance += geoPoints[i].distanceToAsDouble(geoPoints[i + 1])
        }
        return totalDistance / 1000.0
    }

    fun calculatePoints(distanceKm: Double, minutes: Int): BigInteger {
        val points: BigInteger = BigInteger.fromInt(((distanceKm * 10).toInt()) + (minutes * 2))
        return points
    }

    fun convertGeoPointsToModel(geoPoints: List<GeoPoint>): List<org.app.rewheel.models.GeoPoint> {
        return geoPoints.map { point ->
            org.app.rewheel.models.GeoPoint(latitude = point.latitude, longitude =  point.longitude)
        }
    }
    fun convertModelToGeoPoints(geoPoints: List<org.app.rewheel.models.GeoPoint>): List<GeoPoint> {
        return geoPoints.map { point ->
            GeoPoint(point.latitude, point.longitude)
        }
    }
}