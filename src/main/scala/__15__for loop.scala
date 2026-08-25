@main
////def ForloopExample():Unit={
////  for (i <- 1 to 5){
////    println(i)
////  }
//}
//def ForloopExample():Unit={
//  for (i <- 1 until 5){
//    println(i)
//  }
//}
@main
//def ForloopExample():Unit={
//  for (i <- 1 to 5 if i>2){
//    println(i)
//  }
//}
def froLOOp():Unit={
  for (i <- 1 to 8 if i%2==0){
    println(i)
  }

}
@main
def forloop():Unit={
  val lst=List("apple","banana","mango","zip")
  for (i <- lst){
    println(s"outerloop $i")
    for(j <- 1 to 5){
      println(s"inner loop $j")
    }
  }

}