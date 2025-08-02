@echo off
chcp 65001 >nul

REM Отримуємо шлях до директорії скрипта
set SCRIPT_DIR=%~dp0

echo 🚀 Запуск OLX Parser Web App...
echo ==================================
echo 📁 Директорія проекту: %SCRIPT_DIR%

REM Переходимо в директорію проекту
cd /d "%SCRIPT_DIR%"

REM Перевіряємо чи встановлений Maven
where mvn >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Помилка: Maven не встановлений
    echo Встановіть Maven: https://maven.apache.org/install.html
    pause
    exit /b 1
)

REM Перевіряємо чи встановлена Java
where java >nul 2>&1
if %errorlevel% neq 0 (
    echo ❌ Помилка: Java не встановлена
    echo Встановіть Java 17 або новіше
    pause
    exit /b 1
)

echo ✅ Maven та Java знайдені

REM Перевіряємо чи порт 8080 зайнятий і звільняємо його
echo 🔍 Перевірка порту 8080...
netstat -ano | findstr :8080 >nul
if %errorlevel% equ 0 (
    echo ⚠️  Порт 8080 зайнятий. Звільняємо...
    for /f "tokens=5" %%a in ('netstat -ano ^| findstr :8080') do (
        taskkill /f /pid %%a >nul 2>&1
    )
    timeout /t 2 /nobreak >nul
    echo ✅ Порт 8080 звільнено
) else (
    echo ✅ Порт 8080 вільний
)

echo 📦 Компіляція проекту...

REM Компілюємо проект
call mvn clean compile

if %errorlevel% equ 0 (
    echo ✅ Компіляція успішна
    echo 🌐 Запуск веб-додатку...
    echo ==================================
    echo 🔗 Відкриваємо браузер: http://localhost:8080
    echo ⏹️  Для зупинки натисніть Ctrl+C
    echo ==================================
    
    REM Відкриваємо браузер через 3 секунди
    start /b timeout /t 3 /nobreak >nul && start http://localhost:8080
    
    REM Запускаємо веб-додаток
    call mvn spring-boot:run
) else (
    echo ❌ Помилка компіляції
    pause
    exit /b 1
) 