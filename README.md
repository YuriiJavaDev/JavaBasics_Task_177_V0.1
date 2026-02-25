# System Log Analyzer (JavaBasics_Task_177_V0.1)

## 📖 Description
This project demonstrates the handling of `IOException` during file operations in Java. It simulates a log analysis utility that delegates the responsibility of handling input/output errors to the caller using the `throws` keyword.

## 📋 Requirements Compliance
- **Task**: Create `analyzeSystemLog(String logFileName)` method.
- **Mechanism**: Use `throws IOException` in the method signature.
- **Implementation**: Attempt to initialize `BufferedReader` and `FileReader` without local error handling.
- **Goal**: Catch the exception in the `main` method and provide a user-friendly error message.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
The `analyzeSystemLog` method identifies itself as a potential source of `IOException`. By not catching the exception locally, it forces the calling environment (`main`) to decide how to respond to the failure. This structure is essential for building modular and maintainable error-handling logic in Java applications.

## 📋 Expected result
```text
System error: A failure occurred while attempting to read the system log file. File read error.
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Solution {

    public static void main(String[] args) {
        try {
            analyzeSystemLog("non_existent_log.txt");
        } catch (IOException e) {
            System.out.println("System error: A failure occurred while attempting to read the system log file. File read error.");
        }
    }

    public static void analyzeSystemLog(String logFileName) throws IOException {
        BufferedReader reader = new BufferedReader(new FileReader(logFileName));
        reader.close();
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
