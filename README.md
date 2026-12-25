# 🔄 Reverse Each Word in a String – Java

## 📌 Project Overview

This Java program reverses each individual word in a given sentence without changing the original order of the words.

It uses the `split()` method to separate the sentence into individual words and `StringBuilder`'s `reverse()` method to reverse each word.

## 🚀 Features

- Takes a predefined string as input.
- Splits the sentence into individual words.
- Reverses each word independently.
- Maintains the original order of words.
- Displays the modified sentence.

## 🛠️ Technologies Used

- **Programming Language:** Java
- **Concepts:** Strings, Arrays, For-Each Loop, StringBuilder
- **Methods:** `split()`, `reverse()`

## 💻 Source Code

```java
class Main {
    public static void main(String[] args) {
        String s = "Java is easy";
        String[] words = s.split(" ");

        for(String word : words) {
            System.out.print(new StringBuilder(word).reverse() + " ");
        }
    }
}
```

## ▶️ How to Run

**Step 1:** Make sure Java JDK is installed.

**Step 2:** Save the code in a file named `Main.java`.

**Step 3:** Compile the program:

```bash
javac Main.java
```

**Step 4:** Execute the program:

```bash
java Main
```

## 🧪 Sample Input

```text
Java is easy
```

## 📤 Output

```text
avaJ si ysae
```

## 🔍 How It Works

1. Declare a string containing `"Java is easy"`.
2. Use `split(" ")` to divide the sentence into an array of words.
3. Iterate through each word using an enhanced for loop.
4. Create a `StringBuilder` object for each word.
5. Use `reverse()` to reverse the individual word.
6. Print the reversed words while preserving their original order.

## 📚 What I Learned

- How to split strings using the `split()` method.
- How to work with string arrays.
- How to use the enhanced for loop.
- How to reverse strings using `StringBuilder`.
- Understanding the difference between reversing individual words and reversing an entire sentence.

## 🔮 Future Improvements

- Accept sentences dynamically from the user.
- Handle multiple spaces between words.
- Preserve punctuation marks.
- Improve output formatting by avoiding trailing spaces.

## 👨‍💻 Author

Created as part of my Java programming practice to improve my string manipulation skills and problem-solving abilities.

⭐ If you find this project helpful, don't forget to star the repository!
