
package collext

import java.util.Collection
import java.util.TreeSet
import java.util.SortedSet

extension [E <: Comparable[_ >: E]](coll: Collection[E])

  // Create a naturally sorted TreeSet
  def toSortedSet: SortedSet[E] =
    new TreeSet[E](coll)

  // Find the smallest element
  def min: Option[E] =
    val iterator = coll.iterator()

    if !iterator.hasNext then
      None
    else
      var smallest = iterator.next()

      while iterator.hasNext do
        val current = iterator.next()

        if current.compareTo(smallest) < 0 then
          smallest = current

      Some(smallest)

  // Find the greatest element
  def max: Option[E] =
    val iterator = coll.iterator()

    if !iterator.hasNext then
      None
    else
      var greatest = iterator.next()

      while iterator.hasNext do
        val current = iterator.next()

        if current.compareTo(greatest) > 0 then
          greatest = current

      Some(greatest)
