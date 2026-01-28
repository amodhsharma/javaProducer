# changes made for using mysql as the dababase for the producer

1. **`src/main/resources/application.properties`**: Updated to include MySQL connection details and set `spring.jpa.hibernate.ddl-auto=update` for automatic schema management.
2. **`src/main/java/com/example/javaProducer/entity/Student.java`**: Changed `studentId` type from `String` to `int` and added `@GeneratedValue(strategy = GenerationType.IDENTITY)` for automatic ID generation.
3. **`src/main/java/com/example/javaProducer/repository/StudentRepository.java`**: Created a new JPA Repository interface to handle database operations for the Student entity.
4. **`src/main/java/com/example/javaProducer/service/StudentServiceImpl.java`**: Injected `StudentRepository` and implemented CRUD methods, replacing previous placeholders with actual persistence logic.
5. **`src/main/java/com/example/javaProducer/controller/Controller.java`**: Corrected a typo in the `editSingleStudentInformation` method name to match the service interface.


Prequisite to running the command mvn spring-boot:run
Make sure your database server is up and running 

brew services start mysql@8.4
mysql -u root

------------------------------------------------------------------------------------------------

Changes would be made in producer for circuit breaker and fallback 
note- in application.properties, the name of the service will be the name of the fallback method 
------------------------------------------------------------------------------------------------
------------------------------------------------------------------------------------------------

While implementing Eureka, make sure in POM, the version is set to 3.5.8

make the webmvc in to web 

add <spring-cloud.version>2025.0.1</spring-cloud.version> in properties 

add a new depenendency 

<dependency>
			<groupId>org.springframework.cloud</groupId>
			<artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
    	</dependency>	


Add new artifact id <artifactId>spring-boot-starter-test</artifactId>

Add new depenendency management 

	<dependencyManagement>
    <dependencies>
      <dependency>
        <groupId>org.springframework.cloud</groupId>
        <artifactId>spring-cloud-dependencies</artifactId>
        <version>${spring-cloud.version}</version>
        <type>pom</type>
        <scope>import</scope>
      </dependency>
    </dependencies>
  </dependencyManagement>


and in application.properties, add 

eureka.client.serviceUrl.defaultZone=http://localhost:8083/eureka

------------------------------------------------------------------------------------------------

CLI code for generation of ssl key 

keytool -genkeypair -alias amodhalso -keyalg RSA -keysize 2048 -validity 365 -keystore batch4.p12 -storetype PKCS12
This will ask for a password while making it, put the same password in the applications. properties

The certificate will be made in the directory where the code is run. Copy paste that in the resources with the applications.properties. 

Run the mvn spring-boot:run

how to check? Hit the request with https instead of http

------------------------------------------------------------------------------------------------

Changes made on 28th JAN before stable version commit 
change to stable version of spring boot 3.5.9
change the studentId from long to int
@retry and @circuitbreaker name in the studentimpl will remain the same? concept of "instance name" in notion document 
