import breeze.linalg._


object ElementwiseDemo {
  def main(args: Array[String]): Unit = {
    // 1. Define two simple 2x2 matrices
    val A = DenseMatrix((4.0, 6.0), (8.0, 10.0))
    val B = DenseMatrix((2.0, 2.0), (2.0,  2.0))


    // 2. Perform operations element-by-element
    val add = A + B     // Adds matching elements
    val sub = A - B     // Subtracts matching elements
    val mul = A *:* B   // Element-wise multiplication (notice stars on both sides)
    val div = A /:/ B   // Element-wise division (notice slashes on both sides)


    // 3. Print results
    println("Matrix A:\n" + A)
    println("Matrix B:\n" + B)
    println("----------------------------------------")
    println("Addition:\n" + add)
    println("Subtraction:\n" + sub)
    println("Multiplication:\n" + mul)
    println("Division:\n" + div)
  }
}
