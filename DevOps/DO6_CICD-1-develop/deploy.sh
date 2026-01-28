#!/bin/bash

# Переменные
REMOTE_USER="vm2"               # Имя пользователя на VM2
REMOTE_HOST="192.168.0.100"     # IP-адрес VM2
REMOTE_DIR="/usr/local/bin"     # Директория на VM2 для деплоя

# Копирование файлов на VM2 через SCP
echo "Копирование файлов на удалённую машину..."
scp -o StrictHostKeyChecking=no -o UserKnownHostsFile=/dev/null src/cat/s21_cat $REMOTE_USER@$REMOTE_HOST:$REMOTE_DIR
scp -o StrictHostKeyChecking=no -o UserKnownHostsFile=/dev/null src/grep/s21_grep $REMOTE_USER@$REMOTE_HOST:$REMOTE_DIR

# Настройка прав на VM2
ssh -o StrictHostKeyChecking=no -o UserKnownHostsFile=/dev/null $REMOTE_USER@$REMOTE_HOST << EOF
  chmod +x $REMOTE_DIR/s21_cat
  chmod +x $REMOTE_DIR/s21_grep
EOF

echo "Деплой завершен успешно."
