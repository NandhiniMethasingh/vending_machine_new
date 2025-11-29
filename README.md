###  Need to start 3 servers :

## Server 1: Backend Server
cd vending-machine/backend
java -jar target/vending-backend-0.0.1-SNAPSHOT.jar

# build command (if JAR not present)
mvn clean install


## Server 2: Intermediate Server
cd vending-machine/intermediate
java -jar target/vending-intermediate-0.0.1-SNAPSHOT.jar

# build command (if JAR not present)
mvn clean install

# alternative (Maven)
mvn spring-boot:run



## Server 3: Frontend Server
cd vending-machine/ui/flutter-customer-app
flutter pub get
flutter run

