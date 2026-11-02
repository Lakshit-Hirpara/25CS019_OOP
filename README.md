<h1 align="center">Object-Oriented Programming</h1>
<p align="center">Practical Programs &amp; MiniBank Semester Project</p>
<p align="center"><strong>Lakshit Hirpara · 25CS019</strong></p>
<p align="center">CEUE203 · Semester 3 · Academic Year 2026–27</p>

<p align="center">
  <img alt="Java 17+" src="https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white">
  <img alt="14 practicals" src="https://img.shields.io/badge/Practicals-14-2F6F73?style=flat-square">
  <img alt="Console application" src="https://img.shields.io/badge/Project-MiniBank-34495E?style=flat-square">
</p>

---

## Contents

This repository contains the first two required Java programs for every practical, followed by the MiniBank semester project.

| Folder | Programs |
| --- | --- |
| `Practical 01` | Vending machine · Toll booth |
| `Practical 02` | Smart thermostat · Cinema show |
| `Practical 03` | Distinct points · Duplicate card check |
| `Practical 04` | Password strength · Chat-log filter |
| `Practical 05` | Shape areas · Payroll |
| `Practical 06` | Remote control · Notification senders |
| `Practical 07` | Form validator · Mini test runner |
| `Practical 08` | Guarded calculator · Stock issue |
| `Practical 09` | Counter race · Seat booking race |
| `Practical 10` | Thread-pool runner · Producer-consumer |
| `Practical 11` | Object save/load · Log analyser |
| `Practical 12` | Word frequency · Unique visitors |
| `Practical 13` | Generic containers · Bounded statistics |
| `Practical 14` | Layered app and tests · Package, persistence, runnable JAR |
| `MiniBank` | Console banking application and persistence/reporting classes |

Each practical folder contains exactly two `.java` files. Build output is kept outside the source folders.

## Build

Requirements: JDK 17 or newer. From the repository root, compile every practical and the MiniBank project:

```sh
mkdir -p out
for practical in "Practical 01" "Practical 02" "Practical 03" "Practical 04" \
  "Practical 05" "Practical 06" "Practical 07" "Practical 08" \
  "Practical 09" "Practical 10" "Practical 11" "Practical 12" \
  "Practical 13" "Practical 14"; do
  output="out/${practical// /-}"
  mkdir -p "$output"
  javac -d "$output" "$practical/"*.java || exit 1
done
mkdir -p out/MiniBank
javac -d out/MiniBank MiniBank/*.java
```

## Run

For example, after building:

```sh
java -cp out/Practical-01 VendingMachine
java -cp out/Practical-01 TollBooth
java -cp out/Practical-02 Thermostat
java -cp out/Practical-02 CinemaShow
java -cp out/MiniBank MiniBank
```

The practical programs that request input read from the terminal. Practical 14's packaged program can be run with `java -cp out/Practical-14 practical14.PackageJarDemo`.

## MiniBank

MiniBank supports customer and account creation, deposits, withdrawals, transfers, balance checks, account listings, and transaction history. Account state is serialized between runs; transaction logs are appended and can be summarized into an end-of-day report using NIO. Runtime data is stored under `~/.oop-minibank`, outside this repository.
