package applicativeExample

// Applicative is like having a box of tools that can apply functions inside boxes to toys inside boxes.

// Analogy:
// You have a magic box with a paintbrush that knows how to paint toys.
// You also have a box with a toy.
// Applicative lets the brush paint the toy without opening either box.

// ap is the magic that helps you use the tools on the toys.
// mapN is the magic that helps you combine multiple toys inside boxes.

import cats.Applicative
import cats.implicits.*

def firstExample(text: String): Unit =
    val boxF: Option[Int => Int] = Some(_ + 1)
    val boxA: Option[Int] = Some(10)

    val result = Applicative[Option].ap(boxF)(boxA)
    // Some(11)
    println(s"$text: $result")