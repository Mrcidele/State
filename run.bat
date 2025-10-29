@echo off
echo ========================================
echo Compilando arquivos Java...
echo ========================================
javac *.java

if %ERRORLEVEL% NEQ 0 (
    echo ERRO na compilacao!
    pause
    exit /b 1
)

echo.
echo ========================================
echo Executando Main...
echo ========================================
java Main

echo.
echo ========================================
echo Preparando commit e push para GitHub...
echo ========================================

git init
git remote remove origin 2>nul
git remote add origin https://github.com/Mrcidele/State.git
git add .
git commit -m "Implementacao do padrao State para sistema de gestao de pedidos"
git branch -M main
git push -u origin main --force

echo.
echo ========================================
echo Processo concluido!
echo ========================================
pause
