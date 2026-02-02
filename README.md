# 📱 Mobile Application Testing (Beginner Friendly)

This project is a **simple mobile test automation framework** for testing an **Android application** using **Appium**, **TestNG**, and **Java**.

It is designed for **beginners** who are learning mobile automation testing.

---

## 🌟 What This Project Does

* Runs automated tests on an Android app
* Uses **Appium** to interact with the mobile app
* Uses **TestNG** to run test cases
* Organizes tests in a clear `testCases` package

---

## 📂 Project Structure (Simple View)

```
MobileApplicationTesting/
├── src/main/java/
│   └── testCases/        ← All test cases are here
├── testng.xml            ← Tells TestNG which tests to run
├── pom.xml               ← Project dependencies
├── screenshots/          ← Screenshots from test runs
├── test-output/          ← Test results
└── README.md
```

---

## 🧰 Tools Used

* **Java**
* **Appium**
* **TestNG**
* **Maven**
* **Android Studio**
* **Android Emulator or Android phone**

---

## ⚙️ What You Need Before Running Tests

1. Install **Java (JDK 8 or higher)**
2. Install **Android Studio**
3. Install **Appium**

   ```bash
   npm install -g appium
   ```
4. Start **Appium Server**

   ```bash
   appium
   ```
5. Start an **Android emulator** or connect a real device

---

## 🧪 Test Cases (`testCases` Package)

All test cases are inside:

```
src/main/java/testCases
```

Each file tests one part of the app.

### Example Test Case

```java
package testCases;

import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void validLoginTest() {
        // Steps to test valid login
    }
}
```

✔ Each test uses `@Test`
✔ Each class contains related tests
✔ Appium performs the actions on the app

---

## 📘 TestNG File (`testng.xml`)

The `testng.xml` file tells TestNG **which test cases to run**.

### Simple Example:

```xml
<suite name="Mobile Test Suite">
    <test name="Mobile Tests">
        <classes>
            <class name="testCases.LoginTest"/>
        </classes>
    </test>
</suite>
```

👉 If you add a new test class, just add it here.

---

## ▶️ How to Run the Tests

1. Open a terminal in the project folder
2. Run:

```bash
mvn test -DsuiteXmlFile=testng.xml
```

TestNG will:

* Open the app
* Run the test cases
* Save results and screenshots

---

## 📸 Test Results

After the tests finish, check:

* `test-output/` → Test results
* `screenshots/` → Screenshots for failed tests

---

## 💡 Good for Beginners Because

✅ Easy folder structure
✅ Clear test case organization
✅ One command to run tests
✅ Simple TestNG setup
✅ Beginner-friendly code

---

## 🚀 Next Steps to Learn More

* Add more test cases in `testCases`
* Learn Page Object Model (POM)
* Add better reports (Extent Reports)
* Run tests automatically using CI/CD

---

## 📄 License

*Add license info here if needed.*

---

If you want, I can make this **even simpler**, add **step-by-step screenshots**, or rewrite it like **class notes** for learning mobile automation 📘✨
