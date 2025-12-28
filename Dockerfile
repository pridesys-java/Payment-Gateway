FROM eclipse-temurin:21-jre

WORKDIR /app

COPY SslPaymentGateway-1.jar SslPaymentGateway-1.jar

EXPOSE 8090

ENTRYPOINT ["java", "-jar", "SslPaymentGateway-1.jar"]
