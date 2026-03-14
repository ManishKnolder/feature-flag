package com.nashtech.featureflags.routes

import com.nashtech.featureflags.service.MessageService
import com.sun.net.httpserver.{HttpExchange, HttpHandler}

import java.io.OutputStream

class MessageRoutes extends HttpHandler {

  private val messageService = new MessageService()

  override def handle(exchange: HttpExchange): Unit = {

    val response = messageService.getMessage
    val bytes = response.getBytes

    exchange.sendResponseHeaders(200, bytes.length)

    val os: OutputStream = exchange.getResponseBody
    os.write(bytes)
  }
}
