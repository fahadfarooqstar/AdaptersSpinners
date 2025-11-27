# Adapters & Spinners Demo

This Android application demonstrates the implementation of **Spinners** and **ArrayAdapters** to create a dropdown selection menu.

## Project Overview

The app displays a simple user interface with a Spinner component. It is populated with a list of countries using an `ArrayAdapter`. This project serves as a fundamental example of data binding in Android views.

## Features

- **Spinner Component**: Utilizes the `Spinner` widget for dropdown functionality.
- **ArrayAdapter**: Implements `ArrayAdapter` to bind a String array to the Spinner.
- **Default Layouts**: Uses Android's built-in `simple_spinner_item` and `simple_spinner_dropdown_item` layouts.
- **Data Source**: Displays a hardcoded list of countries:
  - Pakistan
  - India
  - China
  - Japan
  - Germany
  - USA

## Getting Started

### Prerequisites

- Android Studio
- Java Development Kit (JDK)

### Installation

1. Clone or download this repository.
2. Open the project in **Android Studio**.
3. Sync the project with Gradle files.
4. Run the application on an emulator or a physical Android device.

## Code Structure

- **MainActivity.java**: Contains the logic for initializing the Spinner, creating the data array, and setting up the Adapter.
- **activity_main.xml**: Defines the layout containing the Spinner widget.

## Technologies Used

- Java
- Android SDK
- XML Layouts
