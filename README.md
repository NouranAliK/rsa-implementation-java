# RSA Algorithm Implementation (From Scratch)

A Java implementation of the RSA cryptography algorithm developed as part of my studies in Discrete Mathematics and Algorithms at Alexandria University.

## Overview
This project demonstrates the core logic of the RSA algorithm without relying on built-in security libraries. It handles the full process of key generation, message encryption, and decryption using fundamental mathematical principles.

## Features
- **Key Generation:** Calculates Public and Private keys based on two prime numbers (p and q).
- **Manual Implementation:** Uses custom logic for:
  - Greatest Common Divisor (GCD).
  - Modular Exponentiation (Modular Power).
  - Modular Multiplicative Inverse.
- **Prime Validation:** Ensures inputs are prime before processing.
- **Text Processing:** Converts messages into ASCII values for encryption and back to strings after decryption.

## Technologies
- **Language:** Java
- **Tools:** NetBeans

## 📖 How to Use
1. Open the project folder `RSAAlgorithm`.
2. Run the `SimpleRSA.java` file.
3. Enter two prime numbers ($p$) and ($q$) when prompted.
4. The system will display your Public Key $(n, e)$ and Private Key $(n, d)$.
5. Enter the text message you wish to encrypt.
6. The program will output the encrypted numerical data and then decrypt it back to the original message.

---
*Developed by Nouran Ali as a technical project exploring Cryptography and Number Theory.*
