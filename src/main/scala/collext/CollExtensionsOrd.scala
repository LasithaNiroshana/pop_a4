
package collext

import java.util.Collection
import java.util.SortedSet
import java.util.TreeSet
import java.util.Comparator

extension [E](coll: Collection[E])

  // Find the element with the smallest mapped value
  def minOrd[O](orderedBy: E => O)
      (using ord: Ord[O]): Option[E] =

    val iterator = coll.iterator()

    if !iterator.hasNext then
      None
    else
      var smallest = iterator.next()

      while iterator.hasNext do
        val current = iterator.next()

        if ord.lt(orderedBy(current), orderedBy(smallest)) then
          smallest = current

      Some(smallest)


  // Find the element with the greatest mapped value
  def maxOrd[O](orderedBy: E => O)
      (using ord: Ord[O]): Option[E] =

    val iterator = coll.iterator()

    if !iterator.hasNext then
      None
    else
      var greatest = iterator.next()

      while iterator.hasNext do
        val current = iterator.next()

        if ord.gt(orderedBy(current), orderedBy(greatest)) then
          greatest = current

      Some(greatest)


  // Create a TreeSet sorted by the mapped values
  def toOrdSet[O](orderedBy: E => O)
      (using ord: Ord[O]): SortedSet[E] =

    val comparator = new Comparator[E]:

      override def compare(x: E, y: E): Int =
        ord.compare(orderedBy(x), orderedBy(y))

    val result = new TreeSet[E](comparator)

    coll.forEach { element =>
      result.add(element)
    }

    result
