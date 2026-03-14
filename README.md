# Scala Feature Flag Project - Setup and Run

This project demonstrates a simple feature flag system in Scala. It includes a boolean flag and a string variation flag. The API endpoint `/message` returns a message based on the current feature flag values.

---

## Prerequisites

Before running this project, ensure you have the following installed on your system:

- **Java 8 or higher** – Required for compiling and running Scala.
- **SBT (Scala Build Tool)** – Used to compile and run the project.

Check your installed versions by running:

```bash
java -version
sbt sbtVersion
  ```

## Compile the project
> sbt compile

## Run the project
> sbt run

After running, the HTTP server will start and listen on port 8080. The /message endpoint will be available at: **http://localhost:8080/message**   

![img.png](img.png)