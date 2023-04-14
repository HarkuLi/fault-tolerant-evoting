# FTC Project

Project of [NYCU Fault Tolerant Computing course at 111 spring semester](https://timetable.nycu.edu.tw/?r=main/crsoutline&Acy=111&Sem=2&CrsNo=535510&lang=zh-tw).

## Prerequisite

1.  [GNU Make](https://www.gnu.org/software/make/)
2.  [Docker](https://www.docker.com/)
3.  [Docker Compose](https://docs.docker.com/compose/install/)

## Run Server

1.  Create `.env` file:

    ```bash
    $ make .env
    ```

2.  Set [values in .env File](#values-in-env-file).
3.  Build server image:

    ```bash
    $ make prod.server.image
    ```

4.  Run the server:

    ```bash
    $ make prod.server.up
    ```

5.  The gRPC server will listen on port `SERVER_PORT` of your host.
6.  You can stop the server by:

    ```bash
    $ make prod.server.down
    ```

## Run Client

1.  Create `.env` file:

    ```bash
    $ make .env
    ```

2.  Set [values in .env File](#values-in-env-file).
3.  Build client image:

    ```bash
    $ make prod.client.image
    ```

4.  Run the client:

    ```bash
    $ make prod.client.run
    ```

## Values in .env File

### For Server

*   **SERVER_PORT**: The host port which the server will listen on.

### For Client

*   **CLIENT_SERVER_IP**: The IP address where gRPC server is being hosted at.
*   **CLIENT_SERVER_PORT**: The port which gRPC server is listening on.

## Dev Environment

### Get Started

1.  Create `.env` file:

    ```bash
    $ make .env
    ```

2.  Set [values in .env File](#values-in-env-file).
3.  Start services:

    ```bash
    $ make up
    ```

4.  Enter the shell:

    ```bash
    $ make sh
    ```

### Handy Scripts

See [Makefile](./Makefile) for available scripts.

## References

*   [Protocol Buffer Basics: Java](https://protobuf.dev/getting-started/javatutorial/)
*   [gRPC Basics Tutorial: Java](https://grpc.io/docs/languages/java/basics/)
*   [Spring Boot](https://spring.io/projects/spring-boot)
*   [Structuring and Building a Software Component with Gradle](https://docs.gradle.org/current/userguide/multi_project_builds.html)
*   [yidongnan/grpc-spring-boot-starter](https://github.com/yidongnan/grpc-spring-boot-starter)
*   [A Guide to JPA with Spring](https://www.baeldung.com/the-persistence-layer-with-spring-and-jpa)
*   [Database Migrations with Flyway](https://www.baeldung.com/database-migrations-with-flyway)
