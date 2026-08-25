@main
def SetOperations(): Unit={
  val set1 = Set(1, 2, 3, 4)
  val set2 = Set(3, 4, 5, 6)
  
//union
  val union1 = set1 union set2
  val union2 = set1 | set2
  val union3 = set1 ++ set2

  println(union1)
  println(union2)
  println(union3)
  
  //intersection
  val intersection1 = set1 intersect set2
  val intersection2 = set1 & set2

  println(intersection1)
  println(intersection2)
  val diff1 = set1 diff set2

  val diff2 = set1 -- set2
  println(diff1)
  println(diff2)



}
