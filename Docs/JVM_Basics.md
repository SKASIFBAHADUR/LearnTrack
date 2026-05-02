# JDK vs JRE vs JVM

## JDK (Java Development Kit)

JDK is a complete package used to develop Java applications. It contains:

- JRE (Java Runtime Environment)
- Development tools like javac (compiler), debugger, etc.

We use JDK to write, compile, and run Java programs.

## JRE (Java Runtime Environment)

JRE provides the environment required to run Java programs. It contains:

- JVM
- Libraries and supporting files

JRE does not include development tools like compiler.

## JVM (Java Virtual Machine)

JVM is a part of JRE that is responsible for executing Java bytecode. It:

- Converts bytecode into machine code
- Manages memory
- Handles garbage collection

## Relationship

JDK > JRE > JVM

## What is Bytecode?

Bytecode is the intermediate code generated when Java source code (.java) is compiled using the javac compiler.

It is stored in a .class file and is not directly understood by the machine. The JVM converts this bytecode into machine code so the program can run.

This is the reason Java supports platform independence.

# java virtual machine

the code we write in english is known as source code when we want to run our java code we cant directly run our source code in machine so to run our codeI n Java, source code is compiled into bytecode by the Java compiler (javac). The bytecode is stored in a .class file. The JVM loads this bytecode, converts it into machine code using the JIT compiler when needed, and then the machine executes it.

the flow should look like this:

![FLOW](images/IMG.png)



the jvm will load the class into memory and it is responsible to allocate memory for different objects variables methods jvm do a lot of things lets understand the architecture of jvm

# jvm architecutre

The Java Virtual Machine is a part of Java that runs Java programs.

When you write Java code, the code is first converted into something called bytecode by the Java compiler.

Then the JVM takes that bytecode and does the following:

1. Loads the class files.
2. Verifies that the code is safe and valid.
3. Converts bytecode into machine code that the computer can understand.
4. Runs the program.
5. Manages memory automatically.
6. Handles garbage collection (removing unused objects from memory).
7. Manages threads and exceptions.

Simple flow:

```
Java Code (.java)
        ↓
Compiler (javac)
        ↓
Bytecode (.class)
        ↓
JVM
        ↓
Machine Code
        ↓
Program Runs
```

One of the biggest advantages of JVM is:

```
Write Once, Run Anywhere
```

This means if you compile Java code once, the same bytecode can run on any operating system that has a JVM, like:

- Windows
- Linux
- macOS

For example:

If you create a Java program on Windows, you can run the same `.class` file on Linux without changing the code, because the JVM on Linux converts the bytecode into Linux machine code.

You can think of the JVM as a translator between Java bytecode and the computer's operating system.

Main responsibilities of JVM:

- Load classes
- Manage memory
- Execute code
- Handle threads
- Perform garbage collection
- Provide security checks
- Convert bytecode into machine code

A very simple real-world analogy:

```
Java Program = English
Computer Machine Code = Telugu/Hindi
JVM = Translator
```

Without the JVM, the computer cannot directly understand Java bytecode.

JVM Architecture explains the internal components of the Java Virtual Machine and how Java code moves from source code to bytecode to machine execution. It includes concepts like Class Loader, Method Area, Heap Memory, Stack Memory, Execution Engine, Garbage Collector, and JIT Compiler.

there are lot of components in jvm  they are:

JVM
├── Class Loader Subsystem
├── Runtime Data Areas
│   ├── Method Area
│   ├── Heap Area
│   ├── Stack Area
│   ├── PC Register
│   └── Native Method Stack
├── Execution Engine
├── JNI
└── Native Method Libraries

# Class Loader SubSystem

the jvm first loads the main class using application class loader once the main class is loaded and memory allocated for main class it start execution and when any class needed jvm load that class using class loaders

jvm contains a main component known as class loader  SubSystem this is responsible to load byte code into memory

class loader subsystem is a totatl classloading system and each loader in class loader subsystem called as class loader

Class Loader Subsystem
├── Bootstrap ClassLoader
├── Platform ClassLoader
├── Application ClassLoader
├── Loading
├── Linking
└── Initialization

# BootStrap Class Loader

bootstrap class loader is a fundamental class loader in jvm which is responsilbe to laod core runtime classes it initializes the class loading hierarchy and load essential classes from jre such as java.lang and other standard libraries

boot strap class loader is a root component of jvm class loading chain  it load core system classers before oading userdefined or extension classes  are processed it pesence ensure that all other extension and userdefined classloader rely on  a stable foundation of core api

When the JVM starts, the Bootstrap ClassLoader loads fundamental Java packages and hands control to descendant class loaders, maintaining a secure and consistent environment for executing Java applications.

### **Implementation and Operation**

Unlike other class loaders written in Java, the Bootstrap ClassLoader is implemented in native code, typically in C or C++. It operates within the JVM itself, using the native system libraries to locate and load classes. Because it has no parent, class lookups that reach the Bootstrap level represent the final step in class resolution.

### **Importance in Security and Performance**

By loading only trusted, platform-signed classes, the Bootstrap ClassLoader enforces Java’s security model. Its optimized native implementation improves startup speed and ensures the integrity of the Java core library, minimizing risks of tampering or class conflicts.

Top packages commonly loaded by Bootstrap ClassLoader:

| Package | Top 3 Common Classes |
| --- | --- |
| `java.lang` | `String`, `Object`, `System` |
| `java.util` | `ArrayList`, `HashMap`, `Scanner` |
| `java.io` | `File`, `BufferedReader`, `FileInputStream` |
| `java.net` | `URL`, `Socket`, `HttpURLConnection` |
| `java.nio` | `Path`, `Files`, `ByteBuffer` |
| `java.math` | `BigInteger`, `BigDecimal`, `MathContext` |
| `java.time` | `LocalDate`, `LocalTime`, `LocalDateTime` |
| `java.text` | `SimpleDateFormat`, `DecimalFormat`, `NumberFormat` |
| `java.security` | `MessageDigest`, `SecureRandom`, `KeyPairGenerator` |
| `java.lang.reflect` | `Method`, `Field`, `Constructor` |

# Platform Class Loader

Platform ClassLoader is the class loader present between Bootstrap ClassLoader and Application ClassLoader in the JVM class loading hierarchy. It is responsible for loading platform-specific Java classes and modules that are not part of the basic core runtime classes loaded by Bootstrap ClassLoader.

The Platform ClassLoader loads important Java platform libraries such as SQL, XML, desktop GUI, cryptography, naming services, and many other standard modules that are required by Java applications but are not essential enough to be placed inside the basic `java.base` module.

Examples of classes usually loaded by Platform Class Loader include:

| Package / Area | Top 3 Common Classes |
| --- | --- |
| `java.sql` | `DriverManager`, `Connection`, `PreparedStatement` |
| `javax.crypto` | `Cipher`, `SecretKey`, `KeyGenerator` |
| `javax.xml.parsers` | `DocumentBuilder`, `DocumentBuilderFactory`, `SAXParser` |
| `javax.naming` | `Context`, `InitialContext`, `NamingException` |

Platform ClassLoader is an important intermediate component in the JVM class loading chain because it acts as a bridge between the Bootstrap ClassLoader and the Application ClassLoader. It ensures that advanced Java platform modules are loaded before application-specific classes and external libraries.

When the JVM starts, Bootstrap ClassLoader first loads the most basic classes from the `java.base` module. After that, Platform ClassLoader loads additional platform modules such as SQL, XML, networking, desktop libraries, security, and naming services. Finally, Application ClassLoader loads user-defined classes and external JAR files.

### Implementation and Operation

Platform ClassLoader is implemented in Java and is a child of Bootstrap ClassLoader. Whenever a class is requested, Application ClassLoader first delegates the request upward to Platform ClassLoader. If the required class belongs to a platform module, Platform ClassLoader loads it. Otherwise, the request is passed back to Application ClassLoader.

Platform ClassLoader mainly loads classes from modules such as:

- java.sql
- java.xml
- java.desktop
- java.naming

Before Java 9, Platform ClassLoader was known as Extension ClassLoader because it loaded extension libraries from:

```
<JAVA_HOME>/jre/lib/ext
```

After Java 9, the old extension mechanism was removed, modules were introduced, and Extension ClassLoader was renamed to Platform ClassLoader because it now loads Java platform modules instead of extension JARs.

### Importance in Security and Performance

Platform ClassLoader helps JVM keep platform libraries separate from application classes. This separation improves modularity, reduces class conflicts, and increases security because user-defined code cannot easily override important platform classes.

It also improves application startup and class organization by loading only the required platform modules rather than loading all libraries together.

| Package | Top 3 Common Classes |
| --- | --- |
| `java.sql` | `Connection`, `DriverManager`, `PreparedStatement` |
| `javax.sql` | `DataSource`, `RowSet`, `ConnectionPoolDataSource` |
| `javax.xml.parsers` | `DocumentBuilder`, `DocumentBuilderFactory`, `SAXParser` |
| `javax.xml.transform` | `Transformer`, `TransformerFactory`, `Source` |
| `javax.crypto` | `Cipher`, `KeyGenerator`, `SecretKey` |
| `javax.naming` | `Context`, `InitialContext`, `NamingException` |
| `java.desktop` | `Desktop`, `Robot`, `SystemTray` |
| `javax.swing` | `JFrame`, `JButton`, `JLabel` |
| `java.rmi` | `Remote`, `Naming`, `RemoteException` |
| `java.management` | `ManagementFactory`, `MemoryMXBean`, `ThreadMXBean` |

Top packages commonly loaded by Platform ClassLoader:

# Application Class Loader

# Application Class Loader

Application ClassLoader is the class loader in JVM responsible for loading application-specific classes, user-defined classes, external JAR files, third-party libraries, and dependencies required by the program.

It is the lowest class loader in the standard JVM class loader hierarchy and is also known as the System ClassLoader.

Application ClassLoader loads classes from the classpath and module path, such as project classes, Maven dependencies, Gradle libraries, Spring libraries, Hibernate libraries, database drivers, and other external APIs.

Application ClassLoader is a child of Platform ClassLoader and follows the parent delegation model. Whenever a class loading request comes to Application ClassLoader, it first delegates the request to Platform ClassLoader, which then delegates to Bootstrap ClassLoader. If parent class loaders cannot find the class, then Application ClassLoader loads it.

When the JVM starts, Application ClassLoader usually loads the main class of the application first and then loads other required classes when they are needed during execution.

### **Implementation and Operation**

Unlike Bootstrap ClassLoader, Application ClassLoader is implemented in Java. It loads classes from locations provided in the classpath, module path, IDE build folders, Maven repositories, and external JAR files.

It can load:

- User-defined classes
- Project classes
- Main class of the application
- External JAR files
- Third-party libraries
- Maven/Gradle dependencies
- Spring and Hibernate libraries
- Database drivers
- Configuration files and resources

Because it follows parent delegation, Application ClassLoader only loads a class if Bootstrap and Platform ClassLoader cannot load it.

### **Importance in Security and Performance**

Application ClassLoader helps JVM separate application code from platform code. It ensures that user-defined classes do not override trusted Java core classes loaded by Bootstrap and Platform ClassLoader.

It also supports lazy loading, meaning classes are loaded only when they are first needed, which improves memory usage and application startup time.

Top packages commonly loaded by Application ClassLoader:

| Package / Library | Top 3 Common Classes |
| --- | --- |
| `com.myapp` | `Main`, `Employee`, `Student` |
| `org.springframework` | `ApplicationContext`, `BeanFactory`, `RestTemplate` |
| `org.hibernate` | `Session`, `SessionFactory`, `Query` |
| `com.mysql.cj.jdbc` | `Driver`, `MysqlDataSource`, `ConnectionImpl` |
| `org.junit` | `Test`, `Assert`, `BeforeEach` |
| `org.apache.commons.io` | `FileUtils`, `IOUtils`, `FilenameUtils` |
| `com.fasterxml.jackson.databind` | `ObjectMapper`, `JsonNode`, `SerializationFeature` |
| `org.slf4j` | `Logger`, `LoggerFactory`, `MDC` |
| `jakarta.servlet` | `HttpServlet`, `HttpServletRequest`, `HttpServletResponse` |
| `org.apache.http` | `HttpClient`, `HttpGet`, `HttpResponse` |

# Example Code

`package jvm_architecture.classLoader;`

`public class BootstrapClassLoader {`

`public static void main(String args[]) {`

     `String name="bahadur";`      

`BootstrapClassLoader myobj=new BootstrapClassLoader();        System.out.println(myobj.getClass().getClassLoader());        System.out.println(name.getClass().getClassLoader());        System.out.println(BootstrapClassLoader.class.getClassLoader());`

`}`

`}`

jdk.internal.loader.ClassLoaders$AppClassLoader@76ed5528  // myobj
null // string
jdk.internal.loader.ClassLoaders$AppClassLoader@76ed5528 // class

Bootstrap ClassLoader is implemented in native code inside JVM, not asa normal Java object.

Because of this, Java cannot return an actual Java object reference for it, so JVM returns `null`.

#****