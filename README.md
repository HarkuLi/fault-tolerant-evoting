# FTC Project

Project of [NYCU Fault Tolerant Computing course at 111 spring semester](https://timetable.nycu.edu.tw/?r=main/crsoutline&Acy=111&Sem=2&CrsNo=535510&lang=zh-tw).

## System Architecture

![system architecture](assets/ftc_project_system_architecture.png)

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

## Run Admin

1.  [Run server](#run-server).

2.  Run the admin shell to register/unregister users:

    ```bash
    $ make prod.admin.run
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
*   **DB_DATABASE**: Name of database to be used.
*   **DB_USERNAME**: Username of database.
*   **DB_PASSWORD**: Password of database.

### For Client

*   **CLIENT_SERVER_IP**: The IP address where gRPC server is being hosted at.
*   **CLIENT_SERVER_PORT**: The port which gRPC server is listening on.

## Available Commands

### Admin

#### register-voter

```shell
shell:>register-voter -h
NAME
       register-voter - Register a new voter.

SYNOPSIS
       register-voter [-n String] [-g String] [-k String] --help

OPTIONS
       -n String
       name
       [Mandatory]

       -g String
       group
       [Mandatory]

       -k String
       ed25519 public key
       [Mandatory]

       --help or -h
       help for register-voter
       [Optional]
```

#### unregister-voter

```shell
shell:>unregister-voter -h
NAME
       unregister-voter - Unregister a voter with specific name.

SYNOPSIS
       unregister-voter [-n String] --help

OPTIONS
       -n String
       name
       [Mandatory]

       --help or -h
       help for unregister-voter
       [Optional]
```

### Client

#### gen-key-pair

```shell
shell:>gen-key-pair -h
NAME
       gen-key-pair - Generate a key pair for authentication.

SYNOPSIS
       gen-key-pair --help

OPTIONS
       --help or -h
       help for gen-key-pair
       [Optional]
```

#### sign-in

```shell
shell:>sign-in -h
NAME
       sign-in - Sign in a voter to use commands that requires authentication.

SYNOPSIS
       sign-in [-n String] [-k String] --help

OPTIONS
       -n String
       voter name
       [Mandatory]

       -k String
       base64 encoded ed25519 secret key
       [Mandatory]

       --help or -h
       help for sign-in
       [Optional]
```

#### create-election

Require calling [`sign-in`](#sign-in) first.

```shell
shell:>create-election -h
NAME
       create-election - Create an election.

SYNOPSIS
       create-election [-n String] [-g String[]] [-c String[]] [-e Long] --help

OPTIONS
       -n String
       name of the election
       [Mandatory]

       -g String[]
       group names separated by commas
       [Mandatory]

       -c String[]
       choices separated by commas
       [Mandatory]

       -e Long
       end time in Unix time format
       [Mandatory]

       --help or -h
       help for create-election
       [Optional]
```

#### cast-vote

Require calling [`sign-in`](#sign-in) first.

```shell
shell:>cast-vote -h
NAME
       cast-vote - Create a vote.

SYNOPSIS
       cast-vote [-e String] [-c String] --help

OPTIONS
       -e String
       name of the election
       [Mandatory]

       -c String
       choice for the election
       [Mandatory]

       --help or -h
       help for cast-vote
       [Optional]
```

#### get-election-result

```
shell:>get-election-result -h
NAME
       get-election-result - Get result of a finished election.

SYNOPSIS
       get-election-result [-n String] --help

OPTIONS
       -n String
       name of the election
       [Mandatory]

       --help or -h
       help for get-election-result
       [Optional]
```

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

4.  Enter shells:

    Server/Admin:

    ```bash
    $ make server.sh
    ```

    Client:

    ```bash
    $ make client.sh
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
*   [Docker Compose Setup for InnoDB Cluster](https://dev.mysql.com/blog-archive/docker-compose-setup-for-innodb-cluster)
