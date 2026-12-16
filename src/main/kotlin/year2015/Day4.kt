package year2015

import input
import java.security.MessageDigest

object Day4 {
    val input = input()[0]
    val MD5: MessageDigest = MessageDigest.getInstance("MD5")

     fun part1() = (1..Int.MAX_VALUE).first { "$input$it".md5().startsWith("00000") }

     fun part2() = (1..Int.MAX_VALUE).first { "$input$it".md5().startsWith("000000") }

     fun String.md5() = MD5.digest(this.toByteArray()).toHexString()
}