# Clinic Management System

A Java console application that follows a clinic appointment from booking to billing. It demonstrates how inheritance and method overriding let different types of visits share scheduling logic while calculating fees differently.

## Run the demo

Install a JDK (Java 8 or later). From the repository root, run these commands in a terminal.

```sh
mkdir out
javac -d out src/ClincSystem/*.java
java -cp out ClincSystem.Main
```

The package is spelled `ClincSystem` in the code. Keep that spelling and capitalization when running the commands.

You can also open `src` as a source folder in a Java IDE and run `Main.java`.

## What the demo does

1. Registers a doctor and a patient.
2. Books an urgent care visit and prints the clinic schedule.
3. Completes the visit with clinical notes.
4. Prints the patient's visit history, including a breakdown of the final fee.

The demo uses sample data defined in `Main.java`. To try a different scenario, edit the sample appointments and run the program again. The application stores data in memory using Java's `ArrayList`, so each run starts fresh.

## How fees work

Each visit type extends `Appointment` and implements its own `calculateFee()` method.

| Visit type | Fee calculation |
| --- | --- |
| `GeneralConsultation` | Doctor's consultation rate |
| `UrgentCareVisit` | Consultation rate plus an additional fee |
| `FollowUpVisit` | Consultation rate minus a discount |

For example, if the consultation rate is 20, an urgent visit with an extra fee of 10 costs 30. A follow-up with a discount of 5 costs 15.

## Project structure

| Class | Responsibility |
| --- | --- |
| `Main` | Sets up and runs the sample scenario. |
| `ClinicSystem` | Registers patients and doctors, handles bookings, cancellations and rescheduling, and displays schedules and patient histories. |
| `Patient` and `Doctor` | Store personal details, including the doctor's specialty and consultation rate. |
| `Appointment` | Links a patient and doctor to a date, time and booking status. |
| `VisitRecord` | Connects a completed appointment to its clinical notes and billing details. |
| `BillingBreakdown` | Tracks the base fee, additional fee, discount and total. |
