#!/bin/bash

# Получаем все необходимые значения
HOSTNAME=$(hostname)
TIMEZONE=$(cat /etc/timezone)
USER=$(whoami)
OS=$(cat /etc/os-release | grep VERSION= | cut -d "=" -f2-)
DATE=$(date +"%d %B %Y %H:%M:%S")
UPTIME=$(cat /proc/uptime | cut -d " " -f1)
UPTIME_SEC=$(echo "$UPTIME" | cut -d "." -f1)
IP=$(ip route get 8.8.8.8 | awk 'NR==1 {print $NF}')
MASK=$(ip route get 8.8.8.8 | awk '{for(i=1;i<=NF;i++)if($i~/src/)$0=$(i+1)}NR==1' | cut -d " " -f4)
GATEWAY=$(ip route show default | awk '{print $3}')
RAM_TOTAL=$(free -g | awk 'NR==2{printf "%.3f", $2}')
RAM_USED=$(free -g | awk 'NR==2{printf "%.3f", $3}')
RAM_FREE=$(free -g | awk 'NR==2{printf "%.3f", $7}')
SPACE_ROOT=$(df -m / | awk 'NR==2{printf "%.2f", $2}')
SPACE_ROOT_USED=$(df -m / | awk 'NR==2{printf "%.2f", $3}')
SPACE_ROOT_FREE=$(df -m / | awk 'NR==2{printf "%.2f", $4}')

# Форматируем timezone в нужный формат
UTC_OFFSET=$(date +"%z")
UTC_OFFSET_FORMATTED=$(printf "%s:%s" "${UTC_OFFSET:0:3}" "${UTC_OFFSET:3:2}")

# Выводим все значения
echo "HOSTNAME = $HOSTNAME"
echo "TIMEZONE = $TIMEZONE $UTC_OFFSET_FORMATTED"
echo "USER = $USER"
echo "OS = $OS"
echo "DATE = $DATE"
echo "UPTIME = $UPTIME"
echo "UPTIME_SEC = $UPTIME_SEC"
echo "IP = $IP"
echo "MASK = $MASK"
echo "GATEWAY = $GATEWAY"
echo "RAM_TOTAL = ${RAM_TOTAL} GB"
echo "RAM_USED = ${RAM_USED} GB"
echo "RAM_FREE = ${RAM_FREE} GB"
echo "SPACE_ROOT = ${SPACE_ROOT} MB"
echo "SPACE_ROOT_USED = ${SPACE_ROOT_USED} MB"
echo "SPACE_ROOT_FREE = ${SPACE_ROOT_FREE} MB"

# Предлагаем сохранить данные в файл
read -p "Сохранить данные в файл? (Y/N): " -n 1 -r
echo
if [[ $REPLY =~ ^[Yy]$ ]]; then
    TIMESTAMP=$(date +"%d_%m_%y_%H_%M_%S")
    FILENAME="${TIMESTAMP}.status"
    
    echo "HOSTNAME = $HOSTNAME" > "$FILENAME"
    echo "TIMEZONE = $TIMEZONE $UTC_OFFSET_FORMATTED" >> "$FILENAME"
    echo "USER = $USER" >> "$FILENAME"
    echo "OS = $OS" >> "$FILENAME"
    echo "DATE = $DATE" >> "$FILENAME"
    echo "UPTIME = $UPTIME" >> "$FILENAME"
    echo "UPTIME_SEC = $UPTIME_SEC" >> "$FILENAME"
    echo "IP = $IP" >> "$FILENAME"
    echo "MASK = $MASK" >> "$FILENAME"
    echo "GATEWAY = $GATEWAY" >> "$FILENAME"
    echo "RAM_TOTAL = ${RAM_TOTAL} GB" >> "$FILENAME"
    echo "RAM_USED = ${RAM_USED} GB" >> "$FILENAME"
    echo "RAM_FREE = ${RAM_FREE} GB" >> "$FILENAME"
    echo "SPACE_ROOT = ${SPACE_ROOT} MB" >> "$FILENAME"
    echo "SPACE_ROOT_USED = ${SPACE_ROOT_USED} MB" >> "$FILENAME"
    echo "SPACE_ROOT_FREE = ${SPACE_ROOT_FREE} MB" >> "$FILENAME"
    
    echo "Данные сохранены в файл: $FILENAME"
fi