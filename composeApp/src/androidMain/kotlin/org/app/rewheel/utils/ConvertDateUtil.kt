package org.app.rewheel.utils
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class ConvertDateUtil {

    fun formatToDDMMYY(dateString: String): String {
        val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(dateString)
        val formatter = SimpleDateFormat("dd-MM-yy", Locale.getDefault())
        return formatter.format(date!!)
    }

    fun formatToFullDateWithName(dateString: String): String {
        val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(dateString)
        val formatter = SimpleDateFormat("d 'de' MMMM 'del' yyyy", Locale("es", "ES"))
        return formatter.format(date!!)
    }

    fun formatToDDMM(dateString: String): String {
        val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(dateString)
        val formatter = SimpleDateFormat("dd-MM", Locale.getDefault())
        return formatter.format(date!!)
    }

    fun formatToDDMMWithTime(dateString: String): String {
        val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(dateString)
        val formatter = SimpleDateFormat("dd-MM 'a las' HH:mm", Locale.getDefault())
        return formatter.format(date!!)
    }

    fun formatToFullDateWithNameAndTime(dateString: String): String {
        val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(dateString)
        val formatter = SimpleDateFormat("d 'de' MMMM 'del' yyyy 'a las' HH:mm", Locale("es", "ES"))
        return formatter.format(date!!)
    }

}
