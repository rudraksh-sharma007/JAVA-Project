@echo off
if not exist out mkdir out
if not exist lib\*.jar (
    echo MySQL Connector JAR is missing from the lib folder.
    echo Download MySQL Connector/J and copy its JAR file into lib.
    pause
    exit /b 1
)
echo Compiling UQuest...
javac -cp "lib/*" -d out src\config\DBConnection.java src\Main.java src\model\*.java src\dao\*.java src\service\*.java
if errorlevel 1 (
    echo Compilation failed. Check the errors above.
    pause
    exit /b 1
)
echo Starting UQuest...
java -cp "out;lib/*" Main
pause
