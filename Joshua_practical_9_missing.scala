import com.github.tototoshi.csv._
import java.io.File
import scala.util.Try

object Pract_9_MissingValues {
  def main(args: Array[String]): Unit = {
    val inputFile = new File("metacritic_Toppc_games.csv")

    if (!inputFile.exists()) {
      println("Error: 'metacritic_Toppc_games.csv' was not found in the project root folder.")
      return
    }

    val reader = CSVReader.open(inputFile)
    val allRows = reader.allWithHeaders()
    reader.close()

    if (allRows.isEmpty) {
      println("The CSV file is empty.")
      return
    }

    // Identify numeric columns dynamically from the first row
    val numericColumns = allRows.head.keys.filter { col =>
      Try(allRows.head(col).toDouble).isSuccess
    }.toSeq

    println(s"Detected Numeric Columns: ${numericColumns.mkString(", ")}")

    // Step 1: Compute means and missing counts for each numeric column
    val stats: Map[String, (Double, Int)] = numericColumns.map { col =>
      val values = allRows.map(row => row.getOrElse(col, "").trim)
      val validNumbers = values.flatMap(v => Try(v.toDouble).toOption)
      val missingCount = values.count(v => Try(v.toDouble).isFailure)
      val mean = if (validNumbers.nonEmpty) validNumbers.sum / validNumbers.size else 0.0
      (col, (mean, missingCount))
    }.toMap

    // Step 2: Print stats for each column
    println("\n--- Missing Data Report ---")
    stats.foreach { case (col, (mean, missingCount)) =>
      println(f"Column: $col | Missing values: $missingCount | Replaced with mean: $mean%.2f")
    }

    // Step 3: Replace missing values with column means
    val cleanedRows = allRows.map { row =>
      numericColumns.foldLeft(row) { (accRow, col) =>
        val value = accRow.getOrElse(col, "").trim
        val replaced = Try(value.toDouble).toOption match {
          case Some(_) => value
          case None    => f"${stats(col)._1}%.2f"
        }
        accRow.updated(col, replaced)
      }
    }

    // Step 4: Save cleaned dataset
    val outputFile = new File("metacritic_cleaned.csv")
    val writer = CSVWriter.open(outputFile)
    val headers = cleanedRows.head.keys.toSeq

    writer.writeRow(headers)
    cleanedRows.foreach(row => writer.writeRow(headers.map(row)))
    writer.close()

    println("\nMissing values successfully replaced and saved to 'metacritic_cleaned.csv'!")
  }
}