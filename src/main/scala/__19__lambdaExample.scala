import scala.io.StdIn

@main
def lambdaExample(): Unit = {

  val square = (x: Int) => x * x
  println(square(3))

  val add = (a: Int, b: Int) => a + b
  println(add(10, 20))

  val calculate = (a: Int, b: Int) => {
    val sum = a + b
    sum * 2
  }

  println(calculate(10, 20))

  val checkEven = (n: Int) => {
    if (n % 2 == 0) {
      "even"
    } else {
      "odd"
    }
  }

  print("Enter number: ")
  val n = StdIn.readLine().toInt

  println(checkEven(n))
}