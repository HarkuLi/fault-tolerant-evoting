# FTC Project

Project of [NYCU Fault Tolerant Computing course at 111 spring semester](https://timetable.nycu.edu.tw/?r=main/crsoutline&Acy=111&Sem=2&CrsNo=535510&lang=zh-tw).

## Prerequisite

1.  [GNU Make](https://www.gnu.org/software/make/)
2.  [Docker](https://www.docker.com/)
3.  [Docker Compose](https://docs.docker.com/compose/install/)

## Run Server

1.  Build server image:

    ```bash
    $ make prod.server.image
    ```

2.  Run the server:

    ```bash
    $ make prod.server.up
    ```

3.  The gRPC server will listen at localhost:8080.
4.  You can stop the server by:

    ```bash
    $ make prod.server.up
    ```

## Run Client

1.  Build client image:

    ```bash
    $ make prod.client.image
    ```

2.  Run the client:

    ```bash
    $ make prod.client.run
    ```

## Dev Environment

### Get Started

1.  Start services:

    ```bash
    $ make up
    ```

2.  Enter the shell:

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
