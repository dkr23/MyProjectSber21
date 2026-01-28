FROM nginx:latest


RUN groupadd -r appuser && useradd -r -g appuser appuser


RUN apt-get update \
    && apt-get install -y gcc spawn-fcgi libfcgi-dev \
    && apt-get clean \
    && rm -rf /var/lib/apt/lists/*

RUN find / -path /proc -prune -o -path /sys -prune -o -path /dev -prune -o -perm /6000 -type f -exec chmod a-s {} \;

WORKDIR /home/gilesbur/DO5_SimpleDocker-1/src

COPY server/mini_server.c ./
RUN gcc -o mini_server mini_server.c -lfcgi

COPY server/nginx/nginx.conf /etc/nginx/nginx.conf
RUN chown -R appuser:appuser /home/gilesbur/DO5_SimpleDocker-1/src

USER appuser

EXPOSE 8080 81

HEALTHCHECK CMD curl --fail http://localhost:81/status || exit 1


CMD spawn-fcgi -p 8080 ./mini_server && nginx -g "daemon off;"
