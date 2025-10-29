@echo off
chcp 65001 >nul
echo ========================================
echo Preparando Git...
echo ========================================

:: Inicializar repositório se necessário
if not exist .git (
    git init
    echo Repositório Git inicializado.
)

:: Configurar remote
git remote remove origin 2>nul
git remote add origin https://github.com/Mrcidele/State.git
echo Remote configurado: https://github.com/Mrcidele/State.git

echo.
echo ========================================
echo Adicionando arquivos...
echo ========================================
git add .
git status

echo.
echo ========================================
echo Fazendo commit...
echo ========================================
git commit -m "Implementação do padrão State para sistema de gestão de pedidos online"

if %ERRORLEVEL% NEQ 0 (
    echo Nenhuma alteração para commit ou erro no commit.
    pause
    exit /b 1
)

echo.
echo ========================================
echo Fazendo push para GitHub...
echo ========================================
git branch -M main
git push -u origin main --force

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo ERRO ao fazer push!
    echo Verifique suas credenciais do GitHub.
    echo.
    echo Dica: Configure um Personal Access Token em:
    echo https://github.com/settings/tokens
    pause
    exit /b 1
)

echo.
echo ========================================
echo ✓ Push realizado com sucesso!
echo ========================================
echo.
echo Repositório: https://github.com/Mrcidele/State
echo.
pause
