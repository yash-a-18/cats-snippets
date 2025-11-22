package functorExample

// A Functor is like saying:
// “I can lift a toy inside a box and change the toy without opening the box.”

// Analogy:
// You have a gift box with a candy. You can paint the candy blue without opening the box.

// map is the magic that helps you change the toy inside the box.

import cats.Functor
import cats.implicits.*

def firstExample(text: String): Unit = 
    val box: Option[Int] = Some(5)

    // Functor lets you change the toy inside the box
    val newBox = Functor[Option].map(box)(x => x + 1)
    // newBox = Some(6)
    println(s"$text: $newBox")