# Getting Started with Mutation Testing

This guide will walk you through your first mutation testing experience with this Calculator project.

## 🎯 Learning Objectives

By the end of this tutorial, you will:
- Understand what mutation testing is and why it matters
- Know how to run mutation tests with Pitest
- Be able to interpret mutation testing reports
- Learn how to improve your test suite based on mutation results

## 📋 Prerequisites

- Java 21+ installed
- Basic understanding of unit testing with JUnit
- Familiarity with Gradle (basic level)

## 🚀 Step-by-Step Tutorial

### Step 1: Verify Setup
First, let's make sure everything works:

```bash
# Build the project
./gradlew build

# Run the tests
./gradlew test
```

You should see all tests passing. If not, check your Java version and setup.

### Step 2: Run Your First Mutation Test

```bash
./gradlew pitest
```

This will:
1. Compile your code and tests
2. Generate mutations of your source code
3. Run your test suite against each mutation
4. Generate a comprehensive report

**Expected output**: You should see Pitest analyzing your code and generating mutations. The process typically takes 30-60 seconds for this small project.

### Step 3: Explore the Report

Navigate to `build/reports/pitest/` and open `index.html` in your browser.

#### What You'll See:
- **Package Summary**: Overview of all tested packages
- **Class Details**: Click on `Calculator` to see detailed results
- **Line-by-Line Analysis**: Green/red highlighting showing mutation results

#### Key Questions to Ask:
1. What's your overall mutation score?
2. Which lines have surviving mutants?
3. Which types of mutations are surviving?

### Step 4: Analyze Surviving Mutants

Look for red-highlighted lines in the report. These represent mutations that your tests didn't catch. Common examples you might see:

#### Example 1: Boundary Condition
```java
// Original code
return number > 0;

// Possible surviving mutant
return number >= 0;  // Changed > to >=
```

**Why it survives**: Your tests might not check the boundary case where `number = 0`.

#### Example 2: Math Operator
```java
// Original code
return a + b;

// Possible surviving mutant
return a - b;  // Changed + to -
```

**Why it survives**: Insufficient test cases covering different input combinations.

### Step 5: Improve Your Tests

Based on surviving mutants, enhance your test suite:

```java
@Test
void testIsPositiveEdgeCases() {
    assertTrue(calculator.isPositive(1));     // Positive case
    assertFalse(calculator.isPositive(0));    // Boundary case
    assertFalse(calculator.isPositive(-1));   // Negative case
}
```

### Step 6: Re-run and Compare

```bash
./gradlew pitest
```

Compare your new mutation score with the previous run. You should see improvement!

## 🧪 Hands-On Exercises

### Exercise 1: Intentionally Break Tests
1. Comment out an assertion in `CalculatorTest.java`
2. Run `./gradlew pitest`
3. Observe how the mutation score changes
4. Restore the assertion and verify the score improves

### Exercise 2: Add Edge Cases
1. Look at the mutation report for surviving mutants
2. Add specific test cases to kill those mutants
3. Re-run Pitest to confirm improvement

### Exercise 3: Experiment with Mutators
1. In `build.gradle`, change the mutators configuration:
   ```gradle
   mutators = ['STRONGER']  // More aggressive mutations
   ```
2. Run Pitest and see how results change
3. Try `['ALL']` for maximum mutations

### Exercise 4: Add a New Method
1. Add a new method to `Calculator.java`:
   ```java
   public boolean isEven(int number) {
       return number % 2 == 0;
   }
   ```
2. Write tests for this method
3. Run Pitest and aim for high mutation coverage

## 🎓 Understanding Common Mutation Types

### Arithmetic Mutators
- `+` → `-`, `*` → `/`, `%` → `*`
- **Learning**: Helps verify mathematical logic

### Conditional Mutators  
- `>` → `>=`, `==` → `!=`, `&&` → `||`
- **Learning**: Catches boundary condition errors

### Return Value Mutators
- `return true` → `return false`
- **Learning**: Ensures return values are properly tested

### Method Call Mutators
- Remove void method calls
- **Learning**: Verifies side effects are tested

## 📊 Interpreting Your Results

### Excellent Score (90%+)
🎉 **Congratulations!** Your tests are comprehensive and catch most potential bugs.

**Next steps**: 
- Review surviving mutants for edge cases
- Consider if 100% coverage is worth the effort
- Focus on maintaining this quality in new code

### Good Score (75-89%)
👍 **Well done!** Your test suite is solid with room for improvement.

**Next steps**:
- Target the most critical surviving mutants
- Add boundary condition tests
- Review complex logic paths

### Needs Work (<75%)
📚 **Learning opportunity!** Your tests need strengthening.

**Next steps**:
- Focus on basic test assertions first
- Ensure all public methods are tested
- Add error condition testing
- Review testing fundamentals

## 🔧 Troubleshooting Common Issues

### "No mutations found"
- Check that your `targetClasses` configuration matches your package structure
- Verify tests are actually running with `./gradlew test`

### "OutOfMemoryError"
- Increase JVM memory in `gradle.properties`:
  ```properties
  org.gradle.jvmargs=-Xmx4g
  ```

### Very long execution time
- Reduce thread count if you have limited CPU cores
- Consider excluding non-critical classes

### Tests failing during mutation testing
- Ensure tests are deterministic (no random values, timing dependencies)
- Check for proper test isolation

## 🎯 Next Steps

After completing this tutorial:

1. **Apply to Real Projects**: Try mutation testing on your actual codebase
2. **Learn Advanced Features**: Explore incremental mutation testing, custom mutators
3. **Integrate with CI/CD**: Set up automated mutation testing in your build pipeline
4. **Share Knowledge**: Teach others about mutation testing benefits

## 📚 Additional Resources

- 📖 [Official Pitest Documentation](https://pitest.org/)
- 🎥 [Mutation Testing Video Tutorials](https://www.youtube.com/results?search_query=mutation+testing+java)
- 📝 [Academic Papers on Mutation Testing](https://scholar.google.com/scholar?q=mutation+testing+software)
- 🛠️ [Pitest Maven Plugin](https://pitest.org/quickstart/maven/) (if you prefer Maven)

---

**Remember**: Mutation testing is about improving test quality, not just achieving high scores. Focus on writing tests that would actually catch real bugs in your code! 🐛➡️✅