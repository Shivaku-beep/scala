@main
def matchExample(): Unit = {
  val day = 2
  day match {
    case 1 => println("Monday")
    case 2 => println("Tuesday")
    case 3 => println("Wednesday")
    case 4 => println("Thursday")
    case 5 => println("Friday")
    case 6 => println("Saturday")
    case 7 => println("Sunday")
    case _ => println("Invalid day")
  }
}
@main
def matchExample1(): Unit = {

  val day = 3

  val result = day match {
    case 1 => "Monday"
    case 2 => "Tuesday"
    case 3 => "Wednesday"
    case _ => "Invalid"
  }

  println(result)
}
@main
def MatchMultiple():Unit={
  val day =6
  day match{
    case 1|2|3|4|5 =>
      println("weekday")
    case 6|7 =>
      println("weekend")
    case _=>
      println("Invalid")
  }
}