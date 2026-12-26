# Clinic Management System

A Java console application that follows a clinic appointment from booking to billing. It demonstrates how inheritance and method overriding let different types of visits share scheduling logic while calculating fees differently.

## Project structure

| Class | Responsibility |
| --- | --- |
| `Main` | Sets up and runs the sample scenario. |
| `ClinicSystem` | Registers patients and doctors, handles bookings, cancellations and rescheduling, and displays schedules and patient histories. |
| `Patient` and `Doctor` | Store personal details, including the doctor's specialty and consultation rate. |
| `Appointment` | Links a patient and doctor to a date, time and booking status. |
| `VisitRecord` | Connects a completed appointment to its clinical notes and billing details. |
| `BillingBreakdown` | Tracks the base fee, additional fee, discount and total. |
