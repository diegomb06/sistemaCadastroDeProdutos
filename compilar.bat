@echo off
echo Compilando...
javac -cp ".;lib\sqlite-jdbc-3.42.0.0.jar" *.java
if %errorlevel%==0 (
    echo Compilacao bem-sucedida!
) else (
    echo Erro na compilacao!
    pause
)

