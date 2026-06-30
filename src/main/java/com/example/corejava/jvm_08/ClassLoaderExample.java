package com.example.corejava.jvm_08;

/**
 * =========================================================
 * Topic: Class Loader Example
 * =========================================================
 *
 * 1. Definition
 *
 * Class Loader is a JVM component responsible
 * for loading .class files into memory.
 *
 * Java classes are loaded dynamically
 * when required.
 *
 * JVM does not load all classes at startup.
 *
 * It loads classes on demand.
 *
 * 2. Real-world Example
 *
 * When application starts:
 *
 * Main Class Loaded
 *
 * During execution:
 *
 * Employee Class Loaded
 *
 * Later:
 *
 * Service Class Loaded
 *
 * JVM loads classes only when needed.
 *
 * 3. Important Notes
 *
 * JVM provides 3 built-in Class Loaders:
 *
 * 1. Bootstrap Class Loader
 * 2. Platform (Extension) Class Loader
 * 3. Application Class Loader
 *
 * Loading Order:
 *
 * Bootstrap
 *      |
 * Platform
 *      |
 * Application
 *
 * 4. Interview Questions
 *
 * Q1: What is Class Loader?
 *
 * Answer:
 *
 * Component responsible for loading
 * classes into JVM memory.
 *
 * Q2: How many built-in Class Loaders exist?
 *
 * Answer:
 *
 * Three.
 *
 * Bootstrap
 * Platform
 * Application
 *
 * Q3: Which Class Loader loads Java core classes?
 *
 * Answer:
 *
 * Bootstrap Class Loader.
 *
 * Example:
 *
 * java.lang.String
 * java.lang.Object
 *
 * Q4: Which Class Loader loads project classes?
 *
 * Answer:
 *
 * Application Class Loader.
 *
 * Q5: What is Parent Delegation Model?
 *
 * Answer:
 *
 * Child Class Loader delegates loading
 * request to parent first.
 *
 * 5. Internal Working
 *
 * Employee Class Request
 *          |
 *          v
 *
 * Application Class Loader
 *          |
 *          v
 *
 * Platform Class Loader
 *          |
 *          v
 *
 * Bootstrap Class Loader
 *
 * If Found
 *      |
 * Return Class
 *
 * Else
 *      |
 * Child Loads Class
 *
 * 6. Memory Representation
 *
 * JVM Memory
 * -----------------------------------
 *
 * Bootstrap Class Loader
 *      |
 * Platform Class Loader
 *      |
 * Application Class Loader
 *
 * Loaded Classes
 *
 * String.class
 * Object.class
 * Employee.class
 *
 * -----------------------------------
 *
 * 7. Time Complexity
 *
 * Class Lookup
 *
 * Approximately O(1)
 *
 * Depends on classpath and JVM internals.
 *
 * 8. Interview Traps
 *
 * Trap 1:
 * JVM loads all classes at startup.
 *
 * False.
 *
 * Trap 2:
 * Bootstrap Class Loader is Java class.
 *
 * False.
 *
 * Implemented in native code.
 *
 * Trap 3:
 * Application Class Loader loads String class.
 *
 * False.
 *
 * Bootstrap loads String.
 *
 * Trap 4:
 * Child loads class before parent.
 *
 * False.
 *
 * Parent Delegation Model.
 *
 * 9. Code Example
 *
 * Demonstrates:
 *
 * - Bootstrap Class Loader
 * - Platform Class Loader
 * - Application Class Loader
 *
 * 10. Output
 *
 * String Class Loader : null
 *
 * Platform Class Loader :
 * jdk.internal.loader.ClassLoaders$PlatformClassLoader
 *
 * Application Class Loader :
 * jdk.internal.loader.ClassLoaders$AppClassLoader
 *
 * =========================================================
 */
public class ClassLoaderExample {

    public static void main(String[] args) {

        System.out.println(
                "String Class Loader : "
                        + String.class.getClassLoader()
        );

        System.out.println();

        System.out.println(
                "Platform Class Loader : "
                        + ClassLoader.getPlatformClassLoader()
        );

        System.out.println();

        System.out.println(
                "Application Class Loader : "
                        + ClassLoader.getSystemClassLoader()
        );
    }
}