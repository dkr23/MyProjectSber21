#!/bin/bash

# Массив цветов в формате для ANSI терминалов
# Индексы: 1 - белый, 2 - красный, 3 - зеленый, 4 - синий, 5 - пурпурный, 6 - черный
COLORS=(7 1 2 4 5 0)  # 7 - #E5E5E5 (светло-серый), 1 - #CD0000 (красный), 2 - #00CD00 (зеленый), 4 - #0000EE (синий), 5 - #CD00CD (пурпурный), 0 - #000000 (черный)

# Проверка на количество параметров
if [ $# -ne 4 ]; then
    echo "Ошибка: скрипт должен быть запущен с 4 параметрами"
    exit 1
fi

# Проверка корректности параметров (числа от 1 до 6)
for param in "$@"; do
    if [ $param -lt 1 ] || [ $param -gt 6 ]; then
        echo "Ошибка: параметры должны быть числами от 1 до 6"
        exit 1
    fi
done

# Проверка на совпадение цветов фона и текста в одном столбце
if [ ${COLORS[$1-1]} == ${COLORS[$2-1]} ] || [ ${COLORS[$3-1]} == ${COLORS[$4-1]} ]; then
    echo "Ошибка: цвета фона и текста не могут совпадать в одном столбце."
    echo "Пожалуйста, запустите скрипт заново с другими параметрами."
    exit 1
fi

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

# Функция для вывода информации с цветами
print_colored() {
    local bg_color_label=$1
    local fg_color_label=$2
    local bg_color_value=$3
    local fg_color_value=$4
    local label=$5
    local value=$6

    # Выводим с помощью ANSI escape последовательностей
    echo -e "\033[48;5;${bg_color_label}m\033[38;5;${fg_color_label}m${label} = \033[48;5;${bg_color_value}m\033[38;5;${fg_color_value}m${value}\033[0m"
}

# Выводим все значения с цветами
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "HOSTNAME" "$HOSTNAME"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "TIMEZONE" "$TIMEZONE $UTC_OFFSET_FORMATTED"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "USER" "$USER"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "OS" "$OS"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "DATE" "$DATE"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "UPTIME" "$UPTIME"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "UPTIME_SEC" "$UPTIME_SEC"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "IP" "$IP"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "MASK" "$MASK"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "GATEWAY" "$GATEWAY"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "RAM_TOTAL" "${RAM_TOTAL} GB"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "RAM_USED" "${RAM_USED} GB"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "RAM_FREE" "${RAM_FREE} GB"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "SPACE_ROOT" "${SPACE_ROOT} MB"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "SPACE_ROOT_USED" "${SPACE_ROOT_USED} MB"
print_colored ${COLORS[$1-1]} ${COLORS[$2-1]} ${COLORS[$3-1]} ${COLORS[$4-1]} "SPACE_ROOT_FREE" "${SPACE_ROOT_FREE} MB"
