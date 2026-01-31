FROM eclipse-temurin:21-jdk-jammy

# Set working directory
WORKDIR /app

# Copy entire project
COPY . .

# Make run.sh executable
RUN chmod +x run.sh

# Expose Spring Boot default port
EXPOSE 8080

# Run the application via run.sh
ENTRYPOINT ["./run.sh"]
