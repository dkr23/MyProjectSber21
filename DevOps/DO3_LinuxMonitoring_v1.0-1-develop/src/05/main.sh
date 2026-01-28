#!/bin/bash

# Проверка на наличие аргумента
if [ $# -ne 1 ]; then
    echo "Ошибка: укажите путь до директории."
    exit 1
fi

# Указанный путь до директории
DIRECTORY=$1

# Проверка существования директории
if [ ! -d "$DIRECTORY" ]; then
    echo "Ошибка: директория не существует."
    exit 1
fi

# Начинаем отсчет времени выполнения скрипта
START_TIME=$(date +%s)

# Функция для получения всех директорий и подсчета общего числа папок
get_folders_count() {
    find "$DIRECTORY" -type d | wc -l
}

# Функция для получения топ-5 папок по размеру
get_top_folders() {
    du -ah "$DIRECTORY" --max-depth=1 | sort -rh | head -n 5 | awk '{print $2, $1}'
}

# Функция для получения общего числа файлов
get_files_count() {
    find "$DIRECTORY" -type f | wc -l
}

# Функция для подсчета файлов по типам
get_file_types_count() {
    CONF_FILES=$(find "$DIRECTORY" -type f -name "*.conf" | wc -l)
    TXT_FILES=$(find "$DIRECTORY" -type f -name "*.txt" | wc -l)
    EXE_FILES=$(find "$DIRECTORY" -type f -executable | wc -l)
    LOG_FILES=$(find "$DIRECTORY" -type f -name "*.log" | wc -l)
    ARCHIVES=$(find "$DIRECTORY" -type f \( -name "*.tar" -o -name "*.gz" -o -name "*.zip" \) | wc -l)
    SYMLINKS=$(find "$DIRECTORY" -type l | wc -l)
}

# Функция для получения топ-10 файлов по размеру
get_top_files() {
    find "$DIRECTORY" -type f -exec ls -lh {} + | sort -rh -k5 | head -n 10 | awk '{print $9, $5, $1}'
}

# Функция для получения топ-10 исполняемых файлов по размеру
get_top_exe_files() {
    find "$DIRECTORY" -type f -executable -exec ls -lh {} + | sort -rh -k5 | head -n 10 | awk '{print $9, $5, $1}'
}

# Функция для вычисления MD5-хеша для исполняемых файлов
get_exe_file_hashes() {
    find "$DIRECTORY" -type f -executable | while read file; do
        hash=$(md5sum "$file" | cut -d ' ' -f1)
        size=$(ls -lh "$file" | awk '{print $5}')
        echo "$file, $size, $hash"
    done | sort -rh -k2 | head -n 10
}

# Собираем информацию
total_folders=$(get_folders_count)
top_folders=$(get_top_folders)
total_files=$(get_files_count)
get_file_types_count
top_files=$(get_top_files)
top_exe_files=$(get_top_exe_files)
exe_file_hashes=$(get_exe_file_hashes)

# Завершаем отсчет времени
END_TIME=$(date +%s)
EXEC_TIME=$(echo "scale=2; ($END_TIME - $START_TIME) / 1" | bc)

# Выводим результаты
echo "Total number of folders (including all nested ones) = $total_folders"
echo "TOP 5 folders of maximum size arranged in descending order (path and size):"
echo "$top_folders"
echo "Total number of files = $total_files"
echo "Number of:"
echo "Configuration files (with the .conf extension) = $CONF_FILES"
echo "Text files = $TXT_FILES"
echo "Executable files = $EXE_FILES"
echo "Log files (with the extension .log) = $LOG_FILES"
echo "Archive files = $ARCHIVES"
echo "Symbolic links = $SYMLINKS"
echo "TOP 10 files of maximum size arranged in descending order (path, size and type):"
echo "$top_files"
echo "TOP 10 executable files of the maximum size arranged in descending order (path, size and MD5 hash of file):"
echo "$exe_file_hashes"
echo "Script execution time (in seconds) = $EXEC_TIME"
