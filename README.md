# BFHL API Assignment

A production-ready Spring Boot API that processes a list of strings containing numbers, alphabets, and special characters.

## Features
- **POST /bfhl**: Processes data and returns structured information.
- **Numbers**: Separates odd and even numbers, calculates sum.
- **Alphabets**: Extracts alphabets, converts to uppercase.
- **Concat Logic**: Reverses character sequence and applies alternating capitalization.
- **Global Exception Handling**: Returns consistent error responses.
- **Dockerized**: Easy to containerize and deploy.

## Tech Stack
- Java 17
- Spring Boot 3.2.5
- Maven
- Lombok
- JUnit 5 & Mockito

## Getting Started

### Prerequisites
- JDK 17
- Maven 3.x

### Run Locally
1. Clone the repository.
2. Navigate to the project directory:
   ```bash
   cd bfhl-api
   ```
3. Build the project:
   ```bash
   mvn clean install
   ```
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```
The API will be available at `http://localhost:8080/bfhl`.

### Build with Docker
1. Build the image:
   ```bash
   docker build -t bfhl-api .
   ```
2. Run the container:
   ```bash
   docker run -p 8080:8080 bfhl-api
   ```

## API Usage

### Endpoint: `POST /bfhl`

**Request Body:**
```json
{
  "data": ["A", "1", "22", "ABCD", "@", "DOE"]
}
```

**Response Body:**
```json
{
  "is_success": true,
  "user_id": "shaifali_bachhall_15081999",
  "email": "shaifali.bachhall@example.com",
  "roll_number": "ROLL_123456",
  "odd_numbers": ["1"],
  "even_numbers": ["22"],
  "alphabets": ["A", "ABCD", "DOE"],
  "special_characters": ["@"],
  "sum": "23",
  "concat_string": "EoDdCbAa"
}
```

## Deployment

### Render Deployment
The project includes a `render.yaml` for easy deployment on [Render](https://render.com/).
1. Connect your GitHub repository to Render.
2. Render will automatically detect the `render.yaml` and configure the service.
3. Use the Blueprint feature on Render to deploy.

## Author
- Shaifali Bachhall
