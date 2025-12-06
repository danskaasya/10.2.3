@echo off
echo Compiling Java files...
javac -encoding UTF-8 -d out\production\laba3 -sourcepath src src\*.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Compilation successful!

echo Copying resource files...
if not exist "out\production\laba3\resources\location" mkdir "out\production\laba3\resources\location"
if not exist "out\production\laba3\location" mkdir "out\production\laba3\location"
copy /Y "resources\location\*.properties" "out\production\laba3\resources\location\" >nul 2>&1
copy /Y "resources\location\*.properties" "out\production\laba3\location\" >nul 2>&1

echo Running the application...
cd out\production\laba3
java Main
cd ..\..\..
pause

