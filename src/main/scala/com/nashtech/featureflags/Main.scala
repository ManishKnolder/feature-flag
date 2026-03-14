package com.nashtech.featureflags

import com.nashtech.featureflags.routes.MessageRoutes
import com.sun.net.httpserver.HttpServer

import java.net.InetSocketAddress

object Main extends App {

  private val server = HttpServer.create(new InetSocketAddress(8080), 0)

  server.createContext("/message", new MessageRoutes())

  server.setExecutor(null)
  server.start()

  println("Server started at http://localhost:8080/message")
}