@echo off
REM Dictionary Application Launcher
REM This batch file runs the Dictionary Application

echo.
echo ========================================================
echo         DICTIONARY APPLICATION - Java Demo
echo ========================================================
echo.

REM Set classpath to include the compiled classes
set CLASSPATH=src\main\java

REM Run the application
java -cp src\main\java com.dictionary.DictionaryApp

pause
