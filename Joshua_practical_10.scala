import com.github.tototoshi.csv._
import java.io.File
import scala.util.Try

object FilterRowThreshold {
  def main(args: Array[String]): Unit = {
    // 1. Target CSV file
    val inputFile = new File("insurance.csv")

    // Safety check to verify file existence
    if (!inputFile.exists()) {
      println(s"Error: '${inputFile.getAbsolutePath}' not found.")
      println("Please create 'insurance.csv' in your project root folder (Joshua_9).")
      return
    }

    // 2. Open and read CSV data
    val reader = CSVReader.open(inputFile)
    val data = reader.allWithHeaders()
    reader.close()

    if (data.isEmpty) {
      println("The dataset is empty.")
      return
    }

    // 3. Define target column and numerical threshold (filtering medical charges > 10000.0)
    val targetColumn = "charges"
    val threshold = 300

    println(s"Total records loaded: ${data.size}")
    println(s"Filtering rows where '$targetColumn' > $threshold...\n")

    // 4. Filter rows where charges exceed the threshold
    val filteredRows = data.filter { row =>
      val rawVal = row.getOrElse(targetColumn, "").trim
      Try(rawVal.toDouble).toOption.exists(_ > threshold)
    }

    // 5. Output total count and display matching rows
    println(s"Total Rows with $targetColumn > $threshold: ${filteredRows.length}\n")

    println("--- MATCHING ROWS ---")
    filteredRows.foreach { row =>
      println(row.values.mkString(", "))
    }

    // 6. Export filtered results to a new CSV file
    val outputFile = new File("filtered_insurance.csv")
    val writer = CSVWriter.open(outputFile)
    val headers = data.head.keys.toSeq

    writer.writeRow(headers)
    filteredRows.foreach(row => writer.writeRow(headers.map(row)))
    writer.close()

    println(s"\nSuccessfully exported ${filteredRows.size} filtered rows to 'filtered_insurance.csv'.")
  }
}