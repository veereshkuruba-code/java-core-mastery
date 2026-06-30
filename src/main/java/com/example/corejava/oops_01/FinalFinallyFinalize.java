package com.example.corejava.oops_01;

/**
 * =========================================================
 * Topic: final finally finalize
 * =========================================================
 *
 * 1. Definition
 *
 * final:
 * Keyword used to restrict modification.
 *
 * finally:
 * Block used in exception handling.
 *
 * finalize:
 * Method called before garbage collection.
 *
 * =========================================================
 *
 * 2. Real-world Example
 *
 * final:
 * Constant value like PI.
 *
 * finally:
 * Closing database/file connection.
 *
 * finalize:
 * Cleaning unused objects before memory removal.
 *
 * =========================================================
 *
 * 3. Important Notes
 *
 * final:
 * 1. final variable -> value cannot change.
 * 2. final method -> cannot override.
 * 3. final class -> cannot inherit.
 *
 * finally:
 * 1. Executes always.
 * 2. Used for cleanup code.
 * 3. Executes whether exception occurs or not.
 *
 * finalize:
 * 1. Called by Garbage Collector.
 * 2. Used before object destruction.
 * 3. Deprecated in modern Java.
 *
 * =========================================================
 *
 * 4. Interview Questions
 *
 * Q1. What is final keyword?
 * Answer:
 * Used to restrict modification.
 *
 * Q2. Can final variable be changed?
 * Answer:
 * No.
 *
 * Q3. Purpose of finally block?
 * Answer:
 * Used for cleanup operations.
 *
 * Q4. Will finally execute always?
 * Answer:
 * Mostly yes.
 *
 * Q5. What is finalize() method?
 * Answer:
 * Method called before garbage collection.
 *
 * Q6. Is finalize() recommended?
 * Answer:
 * No. Deprecated in modern Java.
 *
 * =========================================================
 *
 * 5. Code Example
 *
 * final variable demonstration.
 *
 * finally block demonstration.
 *
 * finalize() method demonstration.
 *
 * =========================================================
 *
 * 6. Output
 *
 * Final Variable : 100
 *
 * Inside try block
 * Finally block executed
 *
 * finalize() called
 *
 * =========================================================
 */

public class FinalFinallyFinalize {

    public static void main(String[] args) {

        // final variable
        final int number = 100;

        System.out.println(
                "Final Variable : " + number
        );

        System.out.println();

        // finally example
        try {

            System.out.println("Inside try block");

        }  finally {

            System.out.println(
                    "Finally block executed"
            );
        }

        System.out.println();

        // finalize example
        FinalFinallyFinalize obj =
                new FinalFinallyFinalize();

        obj = null;

        System.gc();
    }

    @Override
    protected void finalize() throws Throwable {

        System.out.println("finalize() called");
    }
}