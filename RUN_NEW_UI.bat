@echo off
cd /d d:\Inventoryyy-new
echo Compiling Inventory Management System...
echo.
powershell -Command "Get-ChildItem -Path src -Filter *.java -Recurse | Select-Object -ExpandProperty FullName | Out-File -FilePath sources.txt -Encoding ASCII"
javac -d build/classes -cp "lib/*" "@sources.txt"
echo.
echo Starting Inventory Management System with NEW UI...
echo.
java -cp "build/classes;lib/*" com.inventory.UI.LoginPage
pause
