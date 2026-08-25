import scala.io.StdIn
@main
//def UserInput(): Unit = {
//  val age=StdIn.readLine("enter number:").toInt
//  println(s"your age is $age")
//  if (age>=18){
//    println("you are eligible for vote")
//  }
//  else{
//    println("you are not eligible")
//  }
//
//}
@main
def UserInput(): Unit = {
  val salary=StdIn.readLine("enter salary:").toInt
  println(s"your salary is $salary")
  if (salary>=100000){
    println("keka")
  }
  else if(salary>=50000) {
    println("sar sarle")
  }

}