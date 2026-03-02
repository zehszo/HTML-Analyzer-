# HTML Analyzer - Technical Challenge from Scratch

### 👤 Author
* **Name:** Jose Pedro Rodrigues de Freitas
* **Education:** Control and Automation Engineering Student at **Unicamp**

---

### 💡 Background
* **Learning from Scratch:** This was my first practical contact with HTML structure! My experience with Java up to now has only been related to undergraduate projects, I proposed myself to developing this project for an internship position I applied for. I accepted the challenge as an opportunity to learn a new technology, applying logic and data structure concepts from my engineering background, and it was a very grateful experience with rewarding results!
---

### 🚀 The Challenge
The objective was to identify the deepest text element within a given HTML URL while strictly adhering to the following constraints:

* **No External Libraries:** Forbidden use of JSoup, Apache Commons, or any third-party frameworks.
* **No Native XML/DOM Parsers:** Forbidden use of `javax.xml` or any JDK-native DOM manipulation packages.
* **Command-Line Native:** Must be compiled and executed via standard javac and java commands.

### 🛠️ Key Features
* **Custom Tag Parser:** Implemented a manual parsing logic using substring and indexOf to identify tags and content.
* **Structural Validation (Stack-based):** Utilized a java.util.Stack to track nesting levels and detect malformed HTML.
* **Error Handling:** Robust management of network failures with specific "URL connection error" reporting.
* **Performance:** Optimized for `O(n)` time complexity, ensuring efficient processing of large HTML files.

---

### 📦 Features & Requirements Met
* **JDK:** Java 17.
* **Encoding:** UTF-8.

* **URL Argument:** Accepts the target URL as a command-line argument.
* **Connection Error Handling:** Displays "URL connection error" if the URL is unreachable or invalid.
* **Malformed HTML Detection:** Identifies structural errors in the document.
* **Deepest Text Identification:** Correcty identifies and prints the most nested text.

---

### 🖥️ How to Run
1. **Compile the source code:**
   ```bash
   javac HtmlAnalyzer.java
2. **Execute with a URL:**
    ```bash
    java HtmlAnalyzer http://example.com

### 🧠 Lessons Learned 

* **Manual Parsing:** Gained deep insights into how high-level parsers work by building a custom engine from scratch.

* **Environment Resilience:** Overcame cross-platform deployment issues (PowerShell vs. CMD) when integrating with cloud-based upload systems (AWS S3 via cURL).

* **Algorithm Design:** Balanced the use of recursion and iterative stack approaches to handle deeply nested structures safely.

---