# Android Mobile Test Automation

_Mobile App Test Automation on Android with Sauce Labs. This project was written in **Spanish**._

_**Project Name:**_ mobile-pom-testing

---

## Description

>This is a base mobile automation project for Android using the Page Object Model (POM) design pattern, Java, Appium, Serenity, Selenium and Swag Labs Demo apk.

---

## Run

Use a phone or run an AVD in the Android Studio terminal.

**Option 1**

```sh
    C:\Users\<UserName>\AppData\Local\Android\Sdk\emulator\emulator.exe -avd <Device_Name>
```

**Option 2**

```sh
    C:\Users\<UserName>\AppData\Local\Android\Sdk\emulator> .\emulator -avd <Device_Name>
```

Open Command Prompt to start the Appium Server.


```sh
    appium
```

Use the IDE terminal to execute automation.


```sh
    mvn clean verify serenity:aggregate
```

Serenity reports are located at the following path:

>  mobile-pom-testing/target/site/serenity/index.html


---


## Development

### Installation

Open a **Command Prompt**

Install the appium server.

```sh
    npm install –g appium
```

Install the UIAutomator2 framework for Android automation tests.

```sh
    appium driver install uiautomator2
```

Install the Appium Doctor.

```sh
    npm i –g appium-doctor
```

### Steps

> 1. Install Node.js
> 2. Create and run an AVD in Android Studio.
> 3. Install APKs on the device.
> 4. Open the IntelliJ IDEA IDE.
> 5. Install plugins in the IDE.
> 6. Check for any changes in the serenity.conf file.
> 7. Run the AVD or use a phone.
> 8. Start the Appium server.
> 9. Run the automation tests.

---


## Plugins

- Cucumber for Java
- Gherkin

---

## Software

- [Node.js](https://nodejs.org/)
- [Sauce Labs APP](https://github.com/saucelabs/sample-app-mobile/releases)
- Java JDK 17
- Install Plugins
- IntelliJ IDEA
- Android Studio
- Appium Server
- Appium Doctor
- [Appium Inspector](https://github.com/appium/appium-inspector/releases)
- AVD or Physical Phone


## Project Structure

```
root
├── src
│ ├── main
│ └── test
│   └── java
│     ├── runners
│     ├── ui
│     ├── stepDefs
│     ├── steps
│   └── resources
│     └── apk
│     └── features
├── README.md

```

---

## License

    MIT

---


## Author

**Mauro García**

_Software Engineer_

GitHub: [mauxhux](https://github.com/mauhux)

Linkedin: [Mauro Garcia](https://www.linkedin.com/in/mauhux)

---

