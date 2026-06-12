# Java Map Implementations Demo

## Overview

This project demonstrates the usage of Java's Map implementations:

* HashMap
* LinkedHashMap
* TreeMap

It covers common Map operations such as insertion, retrieval, iteration, searching, deletion, and checking map properties.

## Features

### HashMap Operations

* Add key-value pairs using `put()`
* Retrieve a value using `get()`
* Display all keys using `keySet()`
* Display all values using `values()`
* Filter values based on custom conditions
* Check map size using `size()`
* Verify key existence using `containsKey()`
* Verify value existence using `containsValue()`
* Check if map is empty using `isEmpty()`
* Remove entries using `remove()`

### LinkedHashMap

Demonstrates insertion-order preservation.

### TreeMap

Demonstrates automatic sorting of keys in ascending order.

---

## Technologies Used

* Java
* Collections Framework
* HashMap
* LinkedHashMap
* TreeMap

---

## Project Structure

```text
MapDemo.java
README.md
```

---

## Sample Data

```java
1 -> Arun
2 -> Ankith
3 -> Karna
4 -> kir
5 -> anjali
```

---

## Sample Output

```text
Full Map : {1=Arun, 2=Ankith, 3=Karna, 4=kir, 5=anjali}

Get the specific key: Karna

All the key values:
1
2
3
4
5

All the values:
Arun
Ankith
Karna
kir
anjali

Names with length 3:
kir

Size of the map: 5

Contains key: true

Contains value: true

Is empty: false

After removing id 2:
{1=Arun, 3=Karna, 4=kir, 5=anjali}

LinkedHashMap:
{1=Arun, 2=Ankith, 3=Karna, 4=kir, 5=anjali}

TreeMap:
{1=Arun, 2=Ankith, 3=Karna, 4=kir, 5=anjali}
```

---

## Map Comparison

| Feature     | HashMap      | LinkedHashMap   | TreeMap      |
| ----------- | ------------ | --------------- | ------------ |
| Ordering    | No Guarantee | Insertion Order | Sorted Order |
| Performance | Fastest      | Slightly Slower | Slower       |
| Null Keys   | One Allowed  | One Allowed     | Not Allowed  |
| Sorting     | No           | No              | Yes          |

---

## Learning Outcomes

Through this project, you will learn:

* Java Collections Framework
* Map Interface
* HashMap Operations
* LinkedHashMap Behavior
* TreeMap Sorting
* Key-Value Data Storage
* Iterating Through Maps
* Collection Views (`keySet()`, `values()`)

---

## How to Run

### Compile

```bash
javac MapDemo.java
```

### Execute

```bash
java MapDemo
```

---

## Author

Supraja Shetty

---

## License

This project is open-source and available for educational and learning purposes.
