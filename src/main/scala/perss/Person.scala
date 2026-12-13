package perss

case class Person(firstName: String, lastName: String, age: Int) extends Comparable[Person] {

  override def compareTo(that: Person): Int = {
    var c = this.lastName.compareTo(that.lastName)
    if (c != 0) return c
    c = this.firstName.compareTo(that.firstName)
    if (c != 0) return c
    Integer.compare(this.age, that.age)
  }

}

val persons = java.util.List.of(
  Person("Hans", "Maier", 23),
  Person("Franz", "Kafka", 44),
  Person("Sigmund", "Freud", 78),
  Person("Hermann", "Hesse", 65),
  Person("Henry", "Miller", 32),
  Person("Oskar", "Kokoschka", 45),
  Person("Franz", "Kafka", 44),
  Person("Hermann", "Hesse", 65),
  Person("Oskar", "Kokoschka", 45),
  Person("Hermann", "Hesse", 65),
)
