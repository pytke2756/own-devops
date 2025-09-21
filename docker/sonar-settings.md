miután elindult a sonar be kell állítani egy jelszót pl: Admin123456?
készíts egy új projektet
pl.:
    Project display name: Java Test
    Project key: java-test
    Main branch name: master

ezután account-> my account -> security -> generate token:
Java test token - Project Analysis Token - no exp -> GENERATE

ha maven profillal futtatod:
mvn clean verify sonar:sonar -Psonar

ha nem akkor:
mvn clean verify sonar:sonar -Dsonar.projectKey=java-test -Dsonar.host.url=http://localhost:9000 -Dsonar.token=TOKEN 

