# 1.7-Annotations

## 📄Exercises Level 1 and 2 of Sprint1 Task 7

### Level1 Exercice1 :

This exercise focuses on implementing inheritance and demonstrating method overriding using
the @Override annotation in Java.

Create a hierarchy with three classes:
  1. Worker - Parent Class :
      * Attributes: name, surname, costPorHour)
      * Method: calculateSalary():
          * It takes the number of worked hours as a parameter
          * It multiplies hours by costPorHour
          * return totalSalary
  2. Online Worker - Child Class:
      * Additional Constant: Includes a constant for the flat-rate Internet INTERNET_FLAT
      * Method: must override method calculateSalary():
          * It calculates the totalSalary and adds the constant INTERNET_FLAT
  3. Face to face Worker - Child Class:
      * Additional Attribute: Includes a static attribute called costGasoline which is an extra cost
      * Method: must override method calculateSalary():
          *It calculates the totalSalary and adds the costGasoline
  4. Execution Requirement:
    * The Principal class's main() method must contain the necessary invocations to demonstrate the correct functioning
      of the @Override annotation for all three types of workers.

### Level1 Exercise 2

This exercise builds upon the previous class hierarchy, focusing on the use of the @Deprecated and @SuppressWarnings annotations.

1. Deprecate Methods in Child Classes:
  * Add new methods to the child classes
  * Mark these new methods as obsolete or outdated using the @Deprecated annotation.

2. External Invocation:
  * Create a separate, external class
  * In the main() method of this external class, instantiate objects of the child classes.
  * Call/invoke the methods that were marked with @Deprecated.

3. Suppressing Warnings:
  * In the external class where the deprecated methods are being called, use the @SuppressWarnings annotation.
  * This annotation should be configured specifically to suppress the compiler warnings related to using deprecated elements.
     The necessary parameter is typically ("deprecated").

### Level2 Exercise 1

This exercise requires you to create a user-defined annotation and implement the logic needed to use it for serializing
an object's data into a JSON file.

1. Custom Annotation Creation:
  * Define a new Java annotation 
  * Use the @interface keyword to declare it.

2. Annotation Retention and Target:
  * The annotation must be retained at runtime, requiring the @Retention(RetentionPolicy.RUNTIME) meta-annotation.
  * The annotation should target Classes (and potentially Fields/Methods, depending on the serialization strategy),
    requiring the @Target(ElementType.TYPE) meta-annotation.

3. Annotation Parameter (Element):
  * The annotation must define an element (method) to receive the output file location.

4. Implementation Logic (The Serialization Process):
  * Create a separate class responsible for handling the serialization.
  * This processor class must contain a method that takes a Java object as input.
  * 
5. Demonstration:
  * Create a simple model class 
  * Annotate this model class with your custom annotation
  * Instantiate an object of the model class, and pass it to your JsonSerializer to demonstrate that the
     JSON file is created in the specified location.

## 💻Technologies Used
* Java JDK 21.0.6.

## 📋Requirements
* IntelliJ

## 🛠️Installation
Clone this repository : -> [git clone]https://github.com/FedEx8525/1.7-Annotations

## ▶️Execution 
* Run the program in IntelliJ

## 🤝Contributions
* Review the exercises
