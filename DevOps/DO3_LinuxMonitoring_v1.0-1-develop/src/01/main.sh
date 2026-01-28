#!/bin/bash

if [[ $1 =~ ^[0-9]+$ ]]; then
    echo "Ошибка: параметр не должен быть числом"
else
    echo "$1"
fi