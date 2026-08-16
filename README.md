<div align="center">

# 💰 Loan Installment Calculator

### Calculate Monthly Loan Installments with Java

<p>
  <img src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Console-Application-222222?style=for-the-badge" alt="Console Application">
</p>

</div>

---

## 📌 About

**Loan Installment Calculator** is a simple Java console program that calculates the periodic installment of a loan based on:

* 💰 Loan amount
* 📈 Annual interest rate
* 📅 Repayment period in years

The program then calculates the monthly installment using the loan repayment formula.

---

## ⚙️ How It Works

The program asks the user for three values:

```text
Enter the loan amount(in millions): 100
Anunual profit percentage? 12
How many years is the repayment? 5
```

The repayment period is converted from years to months, and the annual interest rate is converted into a monthly rate.

The program then calculates:

```text
Monthly Interest Rate
Number of Installments
Monthly Payment
Loan Interest
```

---

## 🧮 Calculation

The monthly installment is calculated using the standard amortization formula:

```text
                 P × r × (1 + r)ⁿ
Payment =        ─────────────────
                   (1 + r)ⁿ - 1
```

Where:

```text
P = Loan amount
r = Monthly interest rate
n = Number of installments
```

---

## 🛠️ Concepts

* ☕ Java
* `Scanner`
* `Math.pow()`
* `double`
* `int`
* Constants
* Arithmetic operations
* Financial calculations
* Console input/output

---

## 📂 Project Structure

```text
Loan-Installment-Calculator-Java
│
├── src/
│   └── Main.java
│
├── .idea/
├── .gitignore
└── Loan_interest.iml
```

---

## ▶️ Run

Compile:

```bash
javac src/Main.java
```

Run:

```bash
java -cp src Main
```

---

<div align="center">

### 💰 Calculate. Plan. Repay.

</div>
