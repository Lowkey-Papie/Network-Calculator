# Network Calculator

A Java console application for IPv4 subnet calculations based on CCNA networking concepts.

## Features
- Validate IPv4 addresses
- Convert CIDR notation to subnet masks
- Calculate network and broadcast addresses
- Determine usable host ranges (/0 to /30)
- Calculate the number of usable hosts

## Requirements
- Java 15 or newer

## How to Run
```bash
javac -d . NetworkCalculator.java
java network.calculator.NetworkCalculator
```

## Example

**Input:** `192.168.1.130` with CIDR `/26`

- Network: `192.168.1.128`
- Broadcast: `192.168.1.191`
- Host range: `192.168.1.129` to `192.168.1.190`
- Usable hosts: `62`

## What I Learned

This project helped me improve my Java programming skills, especially string manipulation, methods, loops, arrays, input validation, and bitwise operators. It also strengthened my understanding of IPv4 addressing, subnetting, and fundamental networking concepts.
