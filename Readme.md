# Spring initializer
https://start.spring.io/

# Run app
./mvnw spring-boot:run


## Demo Class
    package com.example.demo;

    import org.springframework.boot.SpringApplication;
    import org.springframework.boot.autoconfigure.SpringBootApplication;
    import org.springframework.context.ApplicationContext;

    @SpringBootApplication
    public class DemoApplication {
        public static void main(String[] args) {
            ApplicationContext context =  SpringApplication.run(DemoApplication.class, args);
            Laptop lp = context.getBean(Laptop.class);
            lp.run();
        }
    }


# Spring Core Concepts Notes

# 1. What is Spring?

Spring is a Java framework used to build:

* REST APIs
* Backend applications
* Enterprise applications
* Microservices

Spring mainly helps with:

* Object creation
* Dependency management
* Configuration
* Web APIs
* Database integration
* Security

---

# 2. What is IoC (Inversion of Control)?

## Normal Java Approach

In normal Java, we create objects manually.

```java
class Dev {
    Laptop laptop = new Laptop();
}
```

Here:

```text
Dev controls object creation
```

The class itself decides:

* when to create object
* how to create object

This creates:

* tight coupling
* hard testing
* difficult scaling

---

# Inversion of Control

In Spring:

```text
Object creation responsibility is transferred to Spring
```

Meaning:

```text
Programmer no longer controls object creation directly.
Spring container controls it.
```

This is called:

```text
Inversion of Control (IoC)
```

---

# IoC Example

Instead of:

```java
Laptop laptop = new Laptop();
```

Spring creates object automatically.

You only ask Spring:

```java
Laptop laptop = context.getBean(Laptop.class);
```

---

# Real Meaning of IoC

```text
Before Spring:
    Your code controls objects

After Spring:
    Spring controls objects
```

---

# 3. What is Dependency?

Dependency means:

```text
One object needs another object to work
```

Example:

```java
class Dev {
    Laptop laptop;
}
```

Here:

```text
Dev depends on Laptop
```

Laptop is dependency of Dev.

---

# Real World Example

```text
Developer → needs Laptop
Car → needs Engine
OrderService → needs PaymentService
```

---

# 4. What is Dependency Injection (DI)?

Dependency Injection means:

```text
Dependencies are provided from outside instead of creating them manually.
```

---

# Without DI

```java
class Dev {
    Laptop laptop = new Laptop();
}
```

Problems:

* tightly coupled
* hard to replace Laptop
* difficult testing

---

# With DI

```java
class Dev {

    Laptop laptop;

    Dev(Laptop laptop){
        this.laptop = laptop;
    }
}
```

Now dependency comes from outside.

This is Dependency Injection.

---

# Spring DI

Spring automatically injects dependency.

Example:

```java
@Component
class Laptop {
    public void compile(){
        System.out.println("Compiling...");
    }
}

@Component
class Dev {

    @Autowired
    Laptop laptop;

    public void build(){
        laptop.compile();
    }
}
```

Spring automatically:

* creates Laptop object
* creates Dev object
* injects Laptop into Dev

---

# 5. Types of Dependency Injection

## 1. Constructor Injection (Recommended)

```java
@Component
class Dev {

    private Laptop laptop;

    public Dev(Laptop laptop){
        this.laptop = laptop;
    }
}
```

Best because:

* immutable
* safer
* easier testing

---

## 2. Field Injection

```java
@Autowired
Laptop laptop;
```

Easy but not recommended in large projects.

---

## 3. Setter Injection

```java
@Autowired
public void setLaptop(Laptop laptop){
    this.laptop = laptop;
}
```

Used when dependency may change.

---

# 6. What is Bean?

Bean means:

```text
An object managed by Spring container
```

Not every object is Bean.

Example:

```java
Laptop laptop = new Laptop();
```

This is NOT Spring Bean.

But:

```java
@Component
class Laptop {}
```

Now Spring creates and manages it.

This becomes a Bean.

---

# Bean Lifecycle

Spring:

1. Creates bean
2. Stores bean in container
3. Injects dependencies
4. Manages lifecycle
5. Destroys bean when app stops

---

# 7. What is ApplicationContext?

ApplicationContext is Spring's IoC Container.

It:

* creates objects
* stores beans
* injects dependencies
* manages lifecycle
* handles configurations

---

# ApplicationContext Flow

```text
Application Starts
        ↓
Spring scans classes
        ↓
Creates Beans
        ↓
Stores in Container
        ↓
Injects Dependencies
        ↓
Application Runs
```

---

# Example

```java
ApplicationContext context =
    SpringApplication.run(DemoApplication.class, args);
```

This creates Spring container.

---

# 8. What is getBean()?

getBean() retrieves object from Spring container.

Example:

```java
Laptop laptop = context.getBean(Laptop.class);
```

Spring returns managed object.

---

# Example

```java
@Component
class Laptop {
    public void run(){
        System.out.println("Running");
    }
}
```

Main:

```java
ApplicationContext context =
    SpringApplication.run(DemoApplication.class, args);

Laptop laptop = context.getBean(Laptop.class);

laptop.run();
```

---

# Why use getBean()?

Because Spring:

* manages lifecycle
* injects dependencies
* creates singleton objects
* handles configurations

---

# 9. What is @Component?

@Component tells Spring:

```text
"Create object of this class automatically"
```

Example:

```java
@Component
class Laptop {}
```

Now Laptop becomes Bean.

---

# 10. What is Component Scanning?

Spring automatically scans package for:

* @Component
* @Service
* @Repository
* @Controller

and creates beans automatically.

---

# 11. Common Spring Stereotype Annotations

## @Component

Generic Spring Bean.

## @Service

Used for business logic.

```java
@Service
class UserService {}
```

## @Repository

Used for database layer.

```java
@Repository
class UserRepository {}
```

## @Controller / @RestController

Used for APIs.

```java
@RestController
class UserController {}
```

---

# 12. Singleton Bean

By default Spring creates only ONE object of each Bean.

Example:

```java
Laptop l1 = context.getBean(Laptop.class);
Laptop l2 = context.getBean(Laptop.class);
```

Both reference same object.

---

# 13. Tight Coupling vs Loose Coupling

## Tight Coupling

```java
class Dev {
    Laptop laptop = new Laptop();
}
```

Dev directly depends on Laptop.

Hard to change.

---

# Loose Coupling

```java
class Dev {
    private Computer computer;
}
```

Now:

* Laptop
* Desktop
* MacBook

can all work.

Flexible system.

Spring promotes Loose Coupling.

---

# 14. MERN Comparison

| Spring               | MERN                       |
| -------------------- | -------------------------- |
| Bean                 | Service/Object             |
| ApplicationContext   | Express app container idea |
| Dependency Injection | Passing services/modules   |
| IoC Container        | Framework-managed system   |
| @Component           | Exported reusable service  |
| getBean()            | Import/use module          |

---

# 15. Full Flow Example

```java
@Component
class Laptop {

    public void compile(){
        System.out.println("Compiling...");
    }
}

@Component
class Dev {

    @Autowired
    Laptop laptop;

    public void build(){
        laptop.compile();
    }
}
```

Main:

```java
ApplicationContext context =
    SpringApplication.run(DemoApplication.class, args);

Dev dev = context.getBean(Dev.class);

dev.build();
```

---

# What Happens Internally?

```text
Spring starts
    ↓
Scans @Component classes
    ↓
Creates Laptop Bean
    ↓
Creates Dev Bean
    ↓
Injects Laptop into Dev
    ↓
Stores both in container
    ↓
Returns Dev object using getBean()
```

---

# Important Interview Definitions

## IoC

```text
Transfer of object creation/control from programmer to Spring container.
```

## Dependency Injection

```text
Providing dependencies from external source instead of creating manually.
```

## Bean

```text
Object managed by Spring container.
```

## ApplicationContext

```text
Spring IoC container that manages Beans and dependencies.
```

## getBean()

```text
Method used to retrieve Bean from Spring container.
```



# `@Primary` and `@Qualifier` Notes

## Why They Are Needed

When multiple classes implement the same interface, Spring gets confused about which object to inject.

Example:

```java
interface KeyInterface
```

Implementations:

```java
Keyboard
MechanicalKeyboard
```

Now:

```java
@Autowired
KeyInterface keys;
```

Spring sees 2 possible beans.

This causes:

```text
NoUniqueBeanDefinitionException
```

---

# 1. `@Primary`

## Purpose

Marks one bean as the default bean.

Spring automatically injects this bean if no specific bean is mentioned.

---

## Example

```java
@Component
@Primary
public class MechanicalKeyboard implements KeyInterface {

    @Override
    public void keypress() {
        System.out.println("Mechanical keyboard");
    }
}
```

Injection:

```java
@Autowired
KeyInterface keys;
```

Spring injects:

```text
MechanicalKeyboard
```

because it is marked `@Primary`.

---

## Use Case

Use when:

* one implementation should be default
* most injections use same bean

---

## Important Point

Only one bean should normally be marked `@Primary`.

---

# 2. `@Qualifier`

## Purpose

Used to specify exactly which bean should be injected.

---

## Example

```java
@Component
public class Keyboard implements KeyInterface {

    @Override
    public void keypress() {
        System.out.println("Keyboard typing");
    }
}
```

Injection:

```java
@Autowired
@Qualifier("keyboard")
KeyInterface keys;
```

Spring injects:

```text
Keyboard
```

---

# Bean Name Rule

Default bean name:

```text
Class name with first letter lowercase
```

Example:

| Class              | Bean Name          |
| ------------------ | ------------------ |
| Keyboard           | keyboard           |
| MechanicalKeyboard | mechanicalKeyboard |

---

# Custom Bean Name

```java
@Component("gamingKeyboard")
public class Keyboard implements KeyInterface
```

Then:

```java
@Qualifier("gamingKeyboard")
```

---

# Difference Between `@Primary` and `@Qualifier`

| Feature   | `@Primary`                | `@Qualifier`                    |
| --------- | ------------------------- | ------------------------------- |
| Purpose   | Default bean              | Specific bean                   |
| Selection | Automatic                 | Manual                          |
| Used When | One common implementation | Multiple implementations needed |
| Priority  | Lower                     | Higher                          |

---

# Priority Rule

If both exist:

```java
@Primary
```

AND

```java
@Qualifier
```

then:

```text
@Qualifier wins
```

because it explicitly specifies bean.

---

# Example Flow

```text
Interface
   ↓
Multiple Implementations
   ↓
Spring Confusion
   ↓
Use @Primary OR @Qualifier
```

---

# MERN Analogy

```js
const keyboard = new Keyboard();
const mech = new MechanicalKeyboard();
```

Now:

```js
new Laptop(?)
```

Which object should pass?

* `@Primary` → default choice
* `@Qualifier` → explicit choice

---

# Best Practice

* Use interfaces
* Prefer constructor injection
* Use `@Qualifier` when multiple implementations exist
* Use `@Primary` for default/common implementation
