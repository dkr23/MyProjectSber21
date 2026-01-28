FROM nginx:latest

# Устанавливаем необходимые пакеты
RUN apt-get update \
    && apt-get install -y gcc spawn-fcgi libfcgi-dev \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

# Устанавливаем рабочую директорию
WORKDIR /home

# Копируем исходные файлы сервера
COPY mini_server1.c ./  

# Компилируем сервер
RUN gcc -o mini_server mini_server1.c -lfcgi

# Копируем конфигурацию Nginx
COPY nginx1.conf /etc/nginx/nginx.conf 

# Указываем открытые порты
EXPOSE 8080 81

# Добавляем команду для проверки состояния сервера
HEALTHCHECK CMD curl --fail http://localhost || exit 1

# Сначала запускаем FastCGI сервер, затем Nginx
CMD spawn-fcgi -p 81 ./mini_server && nginx -g "daemon off;"
