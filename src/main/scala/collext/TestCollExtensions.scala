package collext
import CollExtensions.given
import perss.{Person, persons}

object TestCollExtensions {

  def main(args: Array[String]): Unit = {

    println(s"persons = $persons")
    println
    println
    println("Task 4.1: Testing extensions")

    val ages = persons.map(p => p.age)
    println(s"ages = $ages")


    val personSet = persons.toSet
    println(s"set of persons = $personSet")


    val seniors = persons.filter(p => p.age >= 60)
    println(s"seniors = $seniors")

    val nameToAge = persons.toMap(p => p.lastName, p => p.age)
    println(s"nameToAge = $nameToAge")


    println
    println
    println("Task 4.2: Testing extensions with Comparable")

    val personsSorted = persons.toSortedSet
    println(s"personsSorted = $personsSorted")

    val firstByLastName = persons.min
    println(s"firstByLastName = $firstByLastName")

    val lastByLastName = persons.max
    println(s"lastByLastName = $lastByLastName")

    println
    println
    println("Task 4.3: Testing extensions with Ord")

    val youngest = persons.minOrd(p => p.age)(using Ord.intOrd)
    println(s"youngest = $youngest")

    val oldest = persons.maxOrd(p => p.age)
    println(s"oldest = $oldest")

    val personsSortedByAge = persons.toOrdSet(p => p.age)
    println(s"personsSortedByAge = $personsSortedByAge")
  }
}
