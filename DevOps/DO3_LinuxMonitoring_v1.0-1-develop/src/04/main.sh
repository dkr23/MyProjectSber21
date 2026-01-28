#!/bin/bash

# Массив цветов в формате для ANSI терминалов
# Индексы: 1 - белый, 2 - красный, 3 - зеленый, 4 - синий, 5 - розовый, 6 - черный
COLORS=(7 1 2 4 5 0)  # 7 - #E5E5E5 (светло-серый), 1 - #CD0000 (красный), 2 - #00CD00 (зеленый), 4 - #0000EE (синий), 5 - #CD00CD (розовый), 0 - #000000 (черный)

# Ассоциативный массив для названий цветов
declare -A COLOR_NAMES
COLOR_NAMES[0]="white"
COLOR_NAMES[1]="red"
COLOR_NAMES[2]="green"
COLOR_NAMES[3]="blue"
COLOR_NAMES[4]="purple"
COLOR_NAMES[5]="black"

# Устанавливаем значения по умолчанию
DEFAULT_COLUMN1_BG=5    # Черный
DEFAULT_COLUMN1_FG=0    # Белый
DEFAULT_COLUMN2_BG=0    # Белый
DEFAULT_COLUMN2_FG=5    # Черный

# Функция для загрузки конфигурации из файла
load_config() {
    if [ -f config.txt ]; then
        # Загрузка конфигурации из файла
        while IFS='=' read -r key value; do
            case "$key" in
                column1_background) column1_background=$value ;;
                column1_font_color) column1_font_color=$value ;;
                column2_background) column2_background=$value ;;
                column2_font_color) column2_font_color=$value ;;
            esac
        done < config.txt
    fi
}

# Проверка на количество параметров
if [ $# -ne 0 ]; then
    echo "Ошибка: скрипт не должен принимать параметры"
    exit 1
fi

# Загрузка конфигурации
load_config

# Если параметр не был задан в конфигурации, используем значение по умолчанию
column1_background=${column1_background:-$DEFAULT_COLUMN1_BG}
column1_font_color=${column1_font_color:-$DEFAULT_COLUMN1_FG}
column2_background=${column2_background:-$DEFAULT_COLUMN2_BG}
column2_font_color=${column2_font_color:-$DEFAULT_COLUMN2_FG}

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
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "HOSTNAME" "$HOSTNAME"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "TIMEZONE" "$TIMEZONE $UTC_OFFSET_FORMATTED"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "USER" "$USER"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "OS" "$OS"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "DATE" "$DATE"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "UPTIME" "$UPTIME"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "UPTIME_SEC" "$UPTIME_SEC"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "IP" "$IP"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "MASK" "$MASK"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "GATEWAY" "$GATEWAY"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "RAM_TOTAL" "${RAM_TOTAL} GB"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "RAM_USED" "${RAM_USED} GB"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "RAM_FREE" "${RAM_FREE} GB"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "SPACE_ROOT" "${SPACE_ROOT} MB"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "SPACE_ROOT_USED" "${SPACE_ROOT_USED} MB"
print_colored ${COLORS[$column1_background]} ${COLORS[$column1_font_color]} ${COLORS[$column2_background]} ${COLORS[$column2_font_color]} "SPACE_ROOT_FREE" "${SPACE_ROOT_FREE} MB"

# Выводим цветовую схему
echo -e "\nColor scheme:"
echo "Column 1 background = ${column1_background:-default} (${COLOR_NAMES[${column1_background}]})"
echo "Column 1 font color = ${column1_font_color:-default} (${COLOR_NAMES[${column1_font_color}]})"
echo "Column 2 background = ${column2_background:-default} (${COLOR_NAMES[${column2_background}]})"
echo "Column 2 font color = ${column2_font_color:-default} (${COLOR_NAMES[${column2_font_color}]})"
