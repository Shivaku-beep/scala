import scala.io.StdIn
@main

def NestedIF():Unit={
  val age =StdIn.readLine("enter your age:" ).toInt
  val citizen = StdIn.readLine("Enter are yoy citizen with True/False").toBoolean

  if ( age >=18){
    if (citizen){
      println("Eligible for vote")
    }
    else{
      println("you are not a citizen")
    }
  }
  else{
    println("Under age")
  }
}