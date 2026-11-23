# Running on Replit

This is a Java console application, not a website. Keep its existing Java
source structure under `src/main/java`.

Click **Run** to execute the **Start application** workflow. It compiles the
three source files with `javac`, runs `Main`, prints students in the Console,
and exits normally. No web preview or listening port is expected.

Equivalent command from the project root:

```sh
javac -d . src/main/java/Main.java src/main/java/Service.java src/main/java/Student.java && java -cp . Main
```

The configured Java toolchain supplies `java` and `javac`. The application
uses only the Java standard library; its existing Maven JUnit dependency
is not needed to run it. No secrets or external services are required.

## Data behavior

`db.txt` is read and written relative to the working directory, which must be
the project root. Every run appends the two sample students defined in `Main`
before printing all stored students. Repeated runs therefore add duplicates.
Back up `db.txt` before experimenting if you want to retain its original data.

## Current limitations

The imported program silently catches file I/O errors in `Main`, and
`findStudentByName` is not implemented. These behaviors have not been
changed as part of environment setup.
