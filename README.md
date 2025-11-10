# Digital Signal Line Encoding Simulator

A Java-based command-line application that simulates the process of digital data transmission, including analog-to-digital conversion, various line encoding schemes, and signal visualization.

## Features

- **Flexible Input**: Supports both direct binary stream input and simulated analog signal input.
- **Analog-to-Digital Conversion**:
  - Pulse Code Modulation (PCM)
  - Delta Modulation (DM)
- **Multiple Line Encoding Schemes**:
  - NRZ-L (Non-Return-to-Zero Level)
  - NRZ-I (Non-Return-to-Zero Inverted)
  - Manchester
  - Differential Manchester
  - AMI (Alternate Mark Inversion)
- **AMI Scrambling**:
  - B8ZS (Bipolar with 8-Zero Substitution)
- **Signal Visualization**: Generates and displays graphical waveform plots for both encoded and decoded signals using Java Swing.
- **Verification through Decoding**: Includes a full decoding module to reverse the encoding process and verify data integrity.

## How to Run

1.  **Navigate to the source directory**:
    ```bash
    cd path/to/your/project/src
    ```

2.  **Compile all Java files**:
    ```bash
    javac Main.java encoder/*.java utils/*.java utils/Decoder/*.java
    ```

3.  **Run the main application**:
    ```bash
    java Main
    ```

4.  Follow the on-screen prompts to select your input type, encoding scheme, and other options.

## Project Structure

The project is organized into a clean, modular structure within the `src` directory.

```
src/
├── Main.java
├── encoder/
│   ├── LineEncoder.java
│   └── PCM.java
└── utils/
    ├── Decoder/
    │   └── Decoder.java
    ├── SignalIO.java
    ├── Utils.java
    └── WaveformPlotter.java
```

---

## Component Functions

Each component has a specific and well-defined responsibility, making the project easy to understand and maintain.

### `Main.java`

This is the **central controller** and entry point of the application.
- **Orchestration**: It manages the entire application flow, from user input to final output.
- **User Interaction**: Presents menus to the user and reads their choices for input type, encoding scheme, and other options.
- **Delegation**: Calls the appropriate methods from the `encoder` and `utils` packages to perform tasks like data input, encoding, plotting, and decoding.

### `encoder/LineEncoder.java`

This class contains the core logic for all **line encoding schemes**.
- **Encoding Methods**: Provides static methods for each scheme (`nrzl`, `nrzi`, `manchester`, `diffManchester`, `ami`).
- **Scrambling Integration**: The `ami` method is designed to handle scrambling internally. It accepts a parameter for the scrambling type (e.g., "B8ZS") and applies the appropriate substitution rules during the AMI encoding process.

### `encoder/PCM.java`

This class handles the simulation of **analog-to-digital conversion**.
- **`performPCM()`**: Implements Pulse Code Modulation. It takes user-provided analog samples, quantizes them into discrete levels, and encodes each level into a 3-bit binary representation.
- **`performDeltaModulation()`**: Implements Delta Modulation. It creates a 1-bit digital approximation of the analog signal by comparing each sample to the previous step's value.

### `utils/SignalIO.java`

A robust utility for handling **direct binary input**.
- **`getDigitalInput()`**: Prompts the user to enter a binary stream.
- **Input Validation**: It contains a loop that repeatedly asks for input until a valid string containing only '0's and '1's is provided, preventing errors in later stages.

### `utils/Decoder/Decoder.java`

This class is responsible for **reversing the encoding process**.
- **`decode()`**: Acts as a dispatcher. Based on the chosen encoding scheme, it calls the appropriate private decoding method.
- **Decoding Logic**: Contains individual methods (`decodeNRZL`, `decodeManchester`, etc.) that implement the specific rules to convert an encoded signal back into its original binary data.

### `utils/WaveformPlotter.java`

A self-contained utility for **visualizing signals**.
- **`displayWaveform()`**: The main public method that creates a window to display the signal.
- **`WaveformPanel`**: An inner class that uses Java Swing's 2D graphics API to draw the waveform. It correctly handles scaling and draws the signal levels, transitions, and a baseline for clarity. It is designed to run on the correct GUI thread (`Event Dispatch Thread`) for stability.

### `utils/Utils.java`

A general-purpose utility class for miscellaneous helper functions.
- **`longestPalindrome()`**: Currently contains an efficient algorithm to find the longest palindromic substring within a given string. In this project, it's used as a fun demonstration on the input data stream.


**`command to compile `**



cd C:\Users\Kritika\OneDrive\Desktop\DC-assignment\src

 javac Main.java encoder/*.java utils/*.java utils/Decoder/*.java ; java Main