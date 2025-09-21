# Mutation Testing Demo with Java Calculator

A comprehensive demonstration project showcasing **mutation testing** concepts using [Pitest](https://pitest.org/) with a simple Calculator class. This project is designed to help developers understand how mutation testing works and how to implement it effectively in Java projects.

## 🎯 What is Mutation Testing?

Mutation testing is a powerful technique for evaluating the quality of your test suite by introducing small changes (mutations) into your source code and checking whether your tests can detect these changes.

### How it works:
1. **Mutants are created**: The mutation testing tool automatically modifies your source code (e.g., changing `+` to `-`, `>` to `>=`)
2. **Tests are executed**: Your test suite runs against each mutant
3. **Results are analyzed**: 
   - If tests fail → Mutation is "killed" ✅ (good!)
   - If tests pass → Mutation "survived" ❌ (indicates weak tests)

### Key Benefits:
- **Identifies weak test cases** that don't adequately verify your code
- **Improves test quality** by revealing untested edge cases
- **Provides better confidence** in your test suite than traditional code coverage
- **Finds logic errors** that might be missed by conventional testing

## 🚀 Quick Start

### Prerequisites
- Java 21 or higher
- No additional installation required (uses Gradle Wrapper)

### Running the Project

1. **Clone this repository**
   ```bash
   git clone <your-repo-url>
   cd mutation-test
   ```

2. **Run the tests**
   ```bash
   ./gradlew test
   ```

3. **Execute mutation testing**
   ```bash
   ./gradlew pitest
   ```

4. **View the mutation test report**
   
   After running Pitest, open the HTML report in your browser:
   ```bash
   # Windows
   start build/reports/pitest/index.html
   
   # macOS
   open build/reports/pitest/index.html
   
   # Linux
   xdg-open build/reports/pitest/index.html
   ```

## 📊 Understanding the Report

The Pitest report provides several key metrics:

### Mutation Score
- **Line Coverage**: Percentage of lines executed by tests
- **Mutation Coverage**: Percentage of mutations killed by tests
- **Mutation Score**: The most important metric - percentage of mutations killed

### Types of Mutations
Pitest introduces various types of mutations:

- **Conditional Boundary Mutator**: Changes `<` to `<=`, `>` to `>=`
- **Math Mutator**: Changes `+` to `-`, `*` to `/`, etc.
- **Negate Conditionals**: Changes `==` to `!=`, `&&` to `||`
- **Return Values Mutator**: Changes return values (e.g., `true` to `false`)
- **Void Method Calls**: Removes calls to void methods

### Interpreting Results
- **🟢 Green (Killed)**: Your tests successfully detected the mutation
- **🔴 Red (Survived)**: The mutation wasn't caught - indicates a testing gap
- **🟡 Yellow (No Coverage)**: Code wasn't executed by any test

## 🧮 Calculator Features

This demo includes a `Calculator` class with the following operations:

- ➕ **Addition** - `add(int a, int b)`
- ➖ **Subtraction** - `subtract(int a, int b)`
- ✖️ **Multiplication** - `multiply(int a, int b)`
- ➗ **Division** - `divide(int a, int b)` (with zero-division protection)
- 📐 **Modulus** - `modulus(int a, int b)`
- 🔢 **Power** - `power(double base, double exponent)`
- 📊 **Min/Max** - `min(int a, int b)` / `max(int a, int b)`
- ✅ **Utility Methods** - `isPositive(int number)`, `absoluteValue(int number)`

Each method is thoroughly tested with edge cases to demonstrate effective mutation testing practices.

## 🎓 Learning Exercises

Try these exercises to better understand mutation testing:

### Exercise 1: Analyze Surviving Mutants
1. Run `./gradlew pitest`
2. Identify any surviving mutants in the report
3. Add tests to kill the surviving mutants
4. Re-run Pitest to verify improvement

### Exercise 2: Experiment with Mutators
1. Uncomment different mutator configurations in `build.gradle`
2. Compare how different mutators affect your mutation score
3. Try: `['STRONGER']`, `['ALL']`, `['DEFAULTS']`

### Exercise 3: Intentionally Weak Tests
1. Comment out some assertions in `CalculatorTest.java`
2. Run Pitest and observe how the mutation score decreases
3. Restore the tests and see the improvement

### Exercise 4: Add New Features
1. Add a new method to `Calculator.java` (e.g., `factorial`, `isPrime`)
2. Write tests for the new method
3. Run Pitest to ensure good mutation coverage

## ⚙️ Configuration

### Pitest Configuration
The project is configured in `build.gradle` with comprehensive settings:

```gradle
pitest {
    targetClasses = ['com.example.calculator.*']
    targetTests = ['com.example.calculator.*']
    outputFormats = ['XML', 'HTML']
    mutators = ['DEFAULTS']  // Customize as needed
    threads = 4
    verbose = true
}
```

### Customization Options
- **Mutation Threshold**: Set minimum mutation score requirements
- **Mutator Selection**: Choose specific types of mutations
- **Exclusions**: Skip certain classes or methods
- **Output Formats**: XML, HTML, CSV reports

## 📚 Additional Resources

- 📖 [Pitest Official Documentation](https://pitest.org/)
- 🎥 [Mutation Testing Explained](https://pitest.org/quickstart/)
- 📋 [Available Mutators](https://pitest.org/quickstart/mutators/)
- 🔧 [Gradle Plugin Documentation](https://gradle-pitest-plugin.solidsoft.info/)

## 🤝 Contributing

This is an educational project! Feel free to:
- Add more calculator methods
- Improve test coverage
- Experiment with different Pitest configurations
- Share your mutation testing insights

## 📄 License

This project is provided as-is for educational purposes. Feel free to use, modify, and share!

---

**Happy Mutation Testing!** 🧬✨

Remember: A high mutation score indicates robust tests that thoroughly verify your code's behavior. Aim for 80%+ mutation coverage for critical code paths.