package boundsemilatticeExample

// Imagine you have a magic rule for toys called a BoundedSemilattice.
// This rule says three things:
// You can combine two toys into one toy
// The order does not matter
// There is a special smallest toy that behaves like nothing

// Let us break it into tiny baby pieces.
// 1. Combine two toys
// If you put toy A and toy B together, you always get one toy that follows the same rule.
// Example:
// Take two piles of sand. Mixing them gives you a bigger pile of sand.

// 2. Order does not matter
// If you combine A with B or B with A, it gives the same result.
// Example:
// Sand plus sand is the same no matter which way you pour it.

// 3. There is a smallest toy
// There is a special toy that is the smallest possible.
// If you combine anything with this toy, nothing changes.
// Example:
// A pile of sand combined with zero sand stays the same pile.


// A BoundedSemilattice is a type class from Cats with:
// An associative, commutative, idempotent operation called combine
// An identity element called empty that acts like the minimum
// Idempotence: combining something with itself returns the same value
// This is stronger than a Monoid.

import cats.kernel.BoundedSemilattice
import cats.implicits.*

def firstExample(text: String): Unit = 
    implicit val setBSL: BoundedSemilattice[Set[Int]] =
        new BoundedSemilattice[Set[Int]] {
            def empty: Set[Int] = Set.empty
            def combine(a: Set[Int], b: Set[Int]): Set[Int] = a union b
        }

    val a = Set(1, 2)
    val b = Set(2, 3)

    val result = a |+| b   // Set(1, 2, 3)
    println(s"$text: $result")

def secondExample(text: String): Unit =
    implicit val maxIntBSL: BoundedSemilattice[Int] =
        new BoundedSemilattice[Int] {
            def empty: Int = Int.MinValue
            def combine(a: Int, b: Int): Int = a max b
        }

    val biggest = 5 |+| 10   // 10
    println(s"$text: $biggest")

def thirdExample(text: String): Unit =
    implicit val minIntBSL: BoundedSemilattice[Int] =
        new BoundedSemilattice[Int] {
            def empty: Int = Int.MaxValue
            def combine(a: Int, b: Int): Int = a min b
        }

    val smallest = 5 |+| 10  // 5
    println(s"$text: $smallest")
