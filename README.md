# Hadith Testing Java

A Java application for managing and testing Hadith (Islamic traditions) data with MySQL database integration.

## Project Overview

This project implements a three-tier architecture for managing Hadith collections, including traditional Islamic texts like "جامع الترمذي" (Jami' al-Tirmidhi) and "صحيح مسلم" (Sahih Muslim). The application provides comprehensive CRUD operations and specialized functionality for analyzing Hadith chains of narration (Sanad).

## Architecture

The project follows a clean three-tier architecture:

### 1. Data Transfer Object (TO) Layer
- **`HadithTO.java`**: Represents a Hadith entity with properties:
  - `book`: The collection name (e.g., "جامع الترمذي")
  - `num_Hadith`: Hadith number within the collection
  - `matn`: The actual text/content of the Hadith
  - `sanad`: Chain of narrators
  - `sanad_Length`: Length of the narration chain

### 2. Data Access Layer (DAL)
- **`IDAL.java`**: Interface defining data access operations
- **`HadithDAO.java`**: Implementation of data access operations with MySQL integration

#### Key Features:
- **CRUD Operations**: Insert, Read, Update, Delete Hadith records
- **Sanad Analysis**: 
  - `directlyNarrateTo()`: Find who a narrator directly narrated to
  - `directlyNarrateFrom()`: Find who a narrator directly narrated from
  - `ListNarratorUnique()`: Get unique narrators from a specific book
- **Database Integration**: MySQL connectivity with prepared statements

### 3. Business Logic Layer (BLL)
- **`HadithBLL.java`**: Main application class demonstrating all functionality

## Database Schema

The application expects a MySQL table named `test_data` with the following structure:
```sql
CREATE TABLE test_data (
    Book VARCHAR(255),
    Num_hadith INT,
    Matn TEXT,
    Sanad TEXT,
    Sanad_Length INT
);
```

## Features

### Core Operations
- ✅ **Insert Hadith**: Add new Hadith records to the database
- ✅ **Read Operations**: 
  - Read all Hadith records
  - Read specific Hadith by book and number
- ✅ **Update Operations**: Modify Sanad length for specific Hadith
- ✅ **Delete Operations**: Remove Hadith records

### Advanced Sanad Analysis
- ✅ **Narration Chain Analysis**: Track direct narration relationships
- ✅ **Unique Narrator Listing**: Extract unique narrators from specific books
- ✅ **Bidirectional Narration**: Find both "narrated to" and "narrated from" relationships

### Testing
- ✅ **JUnit 5 Integration**: Comprehensive test suite in `dalTest.java`
- ✅ **Test Coverage**: 
  - Insert operation testing
  - Update operation testing
  - Delete operation testing
  - Narration relationship testing (both positive and negative cases)

## Dependencies

- **Java**: JDK 8 or higher
- **MySQL**: MySQL Server with JDBC connector
- **JUnit 5**: For testing framework
- **MySQL Connector**: `mysql-connector-j-8.0.31.jar` (included in `/jar` directory)

## Setup Instructions

1. **Database Setup**:
   ```sql
   CREATE DATABASE mysql;
   USE mysql;
   CREATE TABLE test_data (
       Book VARCHAR(255),
       Num_hadith INT,
       Matn TEXT,
       Sanad TEXT,
       Sanad_Length INT
   );
   ```

2. **Database Configuration**:
   - Update connection details in `HadithDAO.java`:
     ```java
     String url = "jdbc:mysql://localhost:3306/mysql?useSSL=false";
     String user = "root";
     String password = ""; // Set your MySQL password
     ```

3. **Compilation**:
   ```bash
   javac -cp "jar/mysql-connector-j-8.0.31.jar" src/*/*.java
   ```

4. **Running Tests**:
   ```bash
   java -cp ".:jar/mysql-connector-j-8.0.31.jar" tests.test_dal.dalTest
   ```

## Usage Example

```java
// Initialize data access object
IDAL hadithDAO = new HadithDAO();

// Insert a new Hadith
hadithDAO.insert("جامع الترمذي", 4000, "test1", "test1", 2);

// Read a specific Hadith
HadithTO hadith = hadithDAO.readOne("جامع الترمذي", 4000);
hadith.printHadith();

// Analyze narration chains
ArrayList<String> narrators = hadithDAO.directlyNarrateTo("عبد الرحمن");
```

## Project Structure

```
├── src/
│   ├── bll/           # Business Logic Layer
│   ├── dal/           # Data Access Layer
│   └── to/            # Transfer Objects
├── tests/
│   └── test_dal/      # Test classes
├── jar/               # External JAR dependencies
└── bin/               # Compiled classes
```

## Authors

- **Awais Shahid**: Insert operations and main application logic
- **Basit Saeed**: Read operations and narration analysis
- **Abrar Hameed**: Delete operations

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## License

This project is open source and available under the [MIT License](LICENSE).

## Future Enhancements

- [ ] Add more comprehensive error handling
- [ ] Implement connection pooling
- [ ] Add REST API endpoints
- [ ] Support for more Hadith collections
- [ ] Advanced Sanad analysis algorithms
- [ ] Web-based user interface
