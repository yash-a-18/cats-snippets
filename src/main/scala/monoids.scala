package monoidExample

// A Monoid is a Semigroup plus a zero toy that does nothing.

// Analogy:
// A blank piece of paper that doesn’t change your drawing if you put it next to it.

// empty is the magic that gives you the zero toy.
// combine is the magic that helps you join the drawings.
// combineAll is the magic that helps you join a list of drawings.

import cats.Monoid
import cats.implicits.*
    
def firstExample(text: String): Unit =
    val total = Monoid[Int].empty + Monoid[Int].combine(2, 3) 
    // 0 + (2 + 3)
    println(s"$text: $total") // 5