TASK MANAGEMENT SYSTEM (Spring Boot + MySQL)

1. Create the database:
   CREATE DATABASE task_management;

2. Edit src/main/resources/application.properties:
   Replace YOUR_MYSQL_USERNAME and YOUR_MYSQL_PASSWORD with your MySQL credentials.

3. Open this folder in IntelliJ IDEA as a Gradle project.
   Use JDK 25 for the Gradle JVM.

4. Wait for Gradle to finish downloading dependencies.

5. Run TaskManagement.demo.DemoApplication.

6. Open http://localhost:8080

The Task table is created/updated automatically by Hibernate.

If your Spring Initializr generated Gradle wrapper files, keep them. This ZIP contains
the application source and Gradle build files; IntelliJ can import it and use its
configured Gradle installation to run the project.
