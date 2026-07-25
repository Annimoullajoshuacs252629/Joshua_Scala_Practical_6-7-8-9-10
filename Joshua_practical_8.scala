import java.io.File
import scala.util.Try
import scala.math._


// Crucial Scala 3 import to enable .sum, .min, and .max on Doubles
import scala.math.Numeric.Implicits._


object Pract_8_ReadCSVStats {
  def main(args: Array[String]): Unit = {
    // 1. Open and parse the CSV file using the exact name from your project sidebar
    val reader = CSVReader.open(new File("heart - heart.csv"))
    val allRows = reader.allWithHeaders()
    reader.close()
    if (allRows.isEmpty) {
      println("The CSV file is empty or could not be read.")
      return
    }


    // 2. Filter for numeric columns using the first data row safely
    val numericCols = allRows.head.keys.filter { col =>
      Try(allRows.head(col).toDouble).isSuccess
    }.toList


    println(s"Numeric Columns: ${numericCols.mkString(", ")}\n")
    println("--------------------------------------------------")


    // 3. Process statistics for each column
    for (col <- numericCols) {
      val values = allRows.flatMap(row => Try(row(col).toDouble).toOption)


      val count = values.size
      val mean = values.sum / count
      val minVal = values.min
      val maxVal = values.max


      // Standard Deviation calculation
      val stdDev = sqrt(values.map(x => pow(x - mean, 2)).sum / count)


      // 4. Print results formatted to 2 decimal places
      println(s"Column: $col")
      println(f"  Count   : $count")
      println(f"  Mean    : $mean%.2f")
      println(f"  Min     : $minVal%.2f")
      println(f"  Max     : $maxVal%.2f")
      println(f"  Std Dev : $stdDev%.2f\n")
      println("--------------------------------------------------")
    }
  }
}
