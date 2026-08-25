@main
def higherOrderExample(): Unit = {

  def add(a: Int, b: Int): Int = {
    a + b
  }

  def sub(a: Int, b: Int): Int = {
    a - b
  }

  def mul(a: Int, b: Int): Int = {
    a * b
  }

  def div(a: Int, b: Int): Int = {
    a / b
  }

  def calculator(
                  a: Int,
                  b: Int,
                  operation: (Int, Int) => Int
                ): Int = {
    operation(a, b)
  }

  println(calculator(10, 5, add))
  println(calculator(10, 5, sub))
  println(calculator(10, 5, mul))
  println(calculator(10, 5, div))
}