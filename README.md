###  Need to start 3 servers :

## Server 1: Backend Server
cd "c:/Users/frl/Music/prominous/vending machine/vending-machine/backend"
java -jar target/vending-backend-0.0.1-SNAPSHOT.jar

# build command (if JAR not present)
mvn clean install


## Server 2: Intermediate Server
cd "c:/Users/frl/Music/prominous/vending machine/vending-machine/intermediate"
java -jar target/vending-intermediate-0.0.1-SNAPSHOT.jar

# build command (if JAR not present)
mvn clean install

# alternative (Maven)
mvn spring-boot:run



## Server 3: Frontend Server
cd "c:\Users\frl\Music\prominous\vending machine\vending-machine\ui\flutter-customer-app"
flutter pub get
flutter run

