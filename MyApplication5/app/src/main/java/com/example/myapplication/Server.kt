package com.example.myapplication

/**
 * Created by Rishi Porwal
 */


import io.ktor.http.*
import io.ktor.server.application.call
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.request.receiveText
import io.ktor.server.response.respondText
import io.ktor.server.routing.post
import io.ktor.server.routing.routing

fun main() {
    embeddedServer(Netty, port = 8080) {
        routing {
            post("/execute") {
                // Read the command sent in the POST body
                val command = call.receiveText()
                println("Received command: $command")

                // Execute the command (in this case, handle ADB commands)
                val result = executeAdbCommand(command)

                // Send the response back to the client
                call.respondText(result, status = HttpStatusCode.OK)
            }
        }
    }.start(wait = true)
}

// Function to execute ADB commands
fun executeAdbCommand(command: String): String {
    return try {
        val process = ProcessBuilder("sh", "-c", command)
            .redirectErrorStream(true)
            .start()

        val result = process.inputStream.bufferedReader().use { it.readText() }
        process.waitFor()
        result
    } catch (e: Exception) {
        e.printStackTrace()
        "Error: ${e.message}"
    }
}