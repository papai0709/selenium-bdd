# AspectJ Weaving Error - Resolution Guide

## Problem
```
java.lang.RuntimeException: The aspect weaver cannot determine any valid method to define auxiliary classes in arbitrary class loaders. Aspect weaving will *not* work, and you will see subsequent errors.
```

## Root Cause
This error occurs when using **AspectJ with Java 9+** (especially Java 17+, 21+, 24+) due to:
1. Java Platform Module System (JPMS) restrictions
2. Missing JVM arguments to open restricted internal packages
3. AspectJ version compatibility with newer Java versions

## Solution Applied

### 1. Updated AspectJ Version
**File:** `pom.xml`
- Changed from: `1.9.22.1` 
- Changed to: `1.9.22` (latest stable version compatible with Java 24)

```xml
<aspectj.version>1.9.22</aspectj.version>
```

### 2. Added AspectJ Weaver Dependency
**File:** `pom.xml`
Added explicit test dependency:

```xml
<dependency>
    <groupId>org.aspectj</groupId>
    <artifactId>aspectjweaver</artifactId>
    <version>${aspectj.version}</version>
    <scope>test</scope>
</dependency>
```

### 3. Updated Maven Surefire Plugin Configuration
**File:** `pom.xml`
Added comprehensive JVM arguments to open restricted Java modules:

```xml
<argLine>
    -javaagent:"${settings.localRepository}/org/aspectj/aspectjweaver/${aspectj.version}/aspectjweaver-${aspectj.version}.jar"
    --add-opens=java.base/java.lang=ALL-UNNAMED
    --add-opens=java.base/java.lang.reflect=ALL-UNNAMED
    --add-opens=java.base/java.io=ALL-UNNAMED
    --add-opens=java.base/java.util=ALL-UNNAMED
    --add-opens=java.base/java.lang.invoke=ALL-UNNAMED
    --add-opens=java.base/sun.reflect.annotation=ALL-UNNAMED
    --add-opens=java.base/jdk.internal.loader=ALL-UNNAMED
    --add-opens=java.base/jdk.internal.reflect=ALL-UNNAMED
</argLine>
```

## What These Changes Do

### JVM Argument Breakdown

1. **`-javaagent`**: Attaches the AspectJ weaver agent to the JVM at startup
   - Required for load-time weaving
   - Enables Allure reporting integration

2. **`--add-opens` flags**: Opens restricted Java modules to AspectJ
   - `java.base/java.lang`: Core Java classes
   - `java.base/java.lang.reflect`: Reflection API (critical for AspectJ)
   - `java.base/java.io`: I/O operations
   - `java.base/java.util`: Utilities
   - `java.base/java.lang.invoke`: Method handles (Java 9+)
   - `java.base/sun.reflect.annotation`: Internal annotation processing
   - `java.base/jdk.internal.loader`: Class loader internals
   - `java.base/jdk.internal.reflect`: Internal reflection utilities

## How to Verify the Fix

### Option 1: Run Tests
```bash
cd /Users/jay/Documents/selenium-bdd-framework
mvn clean test -Dtest=SmokeTestRunner
```

### Option 2: Use Test Script
```bash
./test-aspectj.sh
```

### Option 3: Check for Error Message
The error message should no longer appear in the test output:
```bash
mvn test 2>&1 | grep "aspect weaver"
```
(Should return nothing if fixed)

## Additional Notes for IDE Usage

### IntelliJ IDEA
If running tests from IntelliJ, add the same JVM arguments to your run configuration:

1. Go to **Run → Edit Configurations**
2. Select your TestNG configuration
3. Add to **VM options**:
```
-javaagent:/path/to/.m2/repository/org/aspectj/aspectjweaver/1.9.22/aspectjweaver-1.9.22.jar
--add-opens=java.base/java.lang=ALL-UNNAMED
--add-opens=java.base/java.lang.reflect=ALL-UNNAMED
--add-opens=java.base/java.io=ALL-UNNAMED
--add-opens=java.base/java.util=ALL-UNNAMED
--add-opens=java.base/java.lang.invoke=ALL-UNNAMED
--add-opens=java.base/sun.reflect.annotation=ALL-UNNAMED
--add-opens=java.base/jdk.internal.loader=ALL-UNNAMED
--add-opens=java.base/jdk.internal.reflect=ALL-UNNAMED
```

### Eclipse
1. Right-click on test → **Run As → Run Configurations**
2. Go to **Arguments** tab
3. Add to **VM arguments** (same as above)

## Why This Happens

Java 9+ introduced the **Java Platform Module System (JPMS)** which:
- Encapsulates internal JDK APIs
- Restricts reflection access to internal packages
- Requires explicit permission via `--add-opens` to access restricted APIs

AspectJ needs to:
- Access internal class loaders
- Perform reflection on internal classes
- Define auxiliary classes in arbitrary class loaders

Without the `--add-opens` flags, AspectJ cannot access these restricted areas and throws the error.

## Java Version Compatibility

| Java Version | Minimum AspectJ Version | Notes |
|--------------|------------------------|-------|
| Java 8       | 1.8.x                  | No module issues |
| Java 11      | 1.9.5+                 | Module system introduced |
| Java 17      | 1.9.19+                | Better module support |
| Java 21      | 1.9.21+                | Latest LTS |
| Java 24      | 1.9.22+                | Current version (non-LTS) |

## Testing

To verify the fix is working correctly:

1. **No error message**: The AspectJ warning should not appear
2. **Allure reports generate**: Allure integration requires AspectJ weaving
3. **Tests execute**: Tests should run without weaving-related failures

## Troubleshooting

### If error persists:

1. **Clear Maven cache**:
   ```bash
   rm -rf ~/.m2/repository/org/aspectj
   mvn clean install
   ```

2. **Verify Java version**:
   ```bash
   java -version
   mvn -version
   ```

3. **Check AspectJ weaver is downloaded**:
   ```bash
   ls -la ~/.m2/repository/org/aspectj/aspectjweaver/1.9.22/
   ```

4. **Add more module opens if needed**:
   Some environments may require additional modules:
   ```
   --add-opens=java.base/java.net=ALL-UNNAMED
   --add-opens=java.base/java.security=ALL-UNNAMED
   ```

## References

- [AspectJ GitHub Issues](https://github.com/eclipse-aspectj/aspectj/issues)
- [Java Module System (JEP 261)](https://openjdk.org/jeps/261)
- [Allure with AspectJ](https://docs.qameta.io/allure/)

---

**Solution Status**: ✅ Applied and Ready for Testing

**Last Updated**: December 16, 2025

