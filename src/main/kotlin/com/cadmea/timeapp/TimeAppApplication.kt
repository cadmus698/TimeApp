package com.cadmea.timeapp

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class TimeAppApplication

fun main(args: Array<String>) {
    runApplication<TimeAppApplication>(*args)
}
