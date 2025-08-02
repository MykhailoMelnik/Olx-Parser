#!/bin/bash

# Отримуємо шлях до директорії скрипта
SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"

echo "🚀 Запуск OLX Parser Web App..."
echo "=================================="
echo "📁 Директорія проекту: $SCRIPT_DIR"

# Переходимо в директорію проекту
cd "$SCRIPT_DIR"

# Перевіряємо чи встановлений Maven
if ! command -v mvn &> /dev/null; then
    echo "❌ Помилка: Maven не встановлений"
    echo "Встановіть Maven: https://maven.apache.org/install.html"
    read -p "Натисніть Enter для виходу..."
    exit 1
fi

# Перевіряємо чи встановлена Java
if ! command -v java &> /dev/null; then
    echo "❌ Помилка: Java не встановлена"
    echo "Встановіть Java 17 або новіше"
    read -p "Натисніть Enter для виходу..."
    exit 1
fi

echo "✅ Maven та Java знайдені"

# Перевіряємо чи порт 8080 зайнятий і звільняємо його
echo "🔍 Перевірка порту 8080..."
if lsof -ti:8080 > /dev/null 2>&1; then
    echo "⚠️  Порт 8080 зайнятий. Звільняємо..."
    lsof -ti:8080 | xargs kill -9
    sleep 2
    echo "✅ Порт 8080 звільнено"
else
    echo "✅ Порт 8080 вільний"
fi

echo "📦 Компіляція проекту..."

# Компілюємо проект
mvn clean compile

if [ $? -eq 0 ]; then
    echo "✅ Компіляція успішна"
    echo "🌐 Запуск веб-додатку..."
    echo "=================================="
    echo "🔗 Відкриваємо браузер: http://localhost:8080"
    echo "⏹️  Для зупинки натисніть Ctrl+C"
    echo "=================================="
    
    # Відкриваємо браузер через 3 секунди
    (sleep 3 && open http://localhost:8080) &
    
    # Запускаємо веб-додаток
    mvn spring-boot:run
else
    echo "❌ Помилка компіляції"
    read -p "Натисніть Enter для виходу..."
    exit 1
fi 