import breeze.linalg._


object BreezeMatrixSlicing {
  def main(args: Array[String]): Unit = {
    // 1. Create a sample 4x4 matrix
    val matrix = DenseMatrix(
      (1, 2, 3, 4),
      (5, 6, 7, 8),
      (9, 10, 11, 12),
      (13, 14, 15, 16)
    )


    println("Original 4x4 Matrix:")
    println(matrix)
    println("----------------------------------------")


    // 2. Slice the matrix to extract a 2x2 sub-matrix
    val subMatrix = matrix(1 to 2, 1 to 2)


    println("Extracted Sub-Matrix (Rows 1-2, Cols 1-2):")
    println(subMatrix)
    println("----------------------------------------")


    // 3. Calculate Row Sums (Axis 1 sums across columns for each row)
    val rowSums = sum(subMatrix, Axis._1)
    println("Row Sums of the Sub-Matrix:")
    println(rowSums)


    // 4. Calculate Column Sums (Axis 0 sums across rows for each column)
    val colSums = sum(subMatrix, Axis._0)
    println("\nColumn Sums of the Sub-Matrix:")
    println(colSums)
  }
}
