@main
def impure():Unit={
  var bonus=5000
  def calculator (salary:Int):Int={
    salary+bonus
  }
  println(calculator(20000))
}