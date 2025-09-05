@echo off
echo Compiling and running AI Expense Tracker Frontend...
cd C:\AI-Expense-Tracker\frontend

REM Set your JavaFX SDK path here
set JAVAFX_SDK_PATH=C:\path\to\javafx-sdk-17.0.6

mvn clean compile

REM Run with JavaFX modules
java --module-path "%JAVAFX_SDK_PATH%\lib" --add-modules javafx.controls,javafx.fxml -cp "target/classes;target/dependency/*" com.yourapp.MainApp

pause