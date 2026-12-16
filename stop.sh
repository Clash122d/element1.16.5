#!/bin/bash

SCRNAME=`basename $(pwd)`

screen -wipe $SCRNAME > /dev/null 2>&1

SCR=`screen -ls | grep "^\s" | grep "\.\$SCRNAME\s"`;

if [ "$SCR" != "" ]; then
        screen -S $SCRNAME -p 0 -X eval 'stuff "ar now 61\r"';
        echo "Остановка через /ar now...";
fi

echo "Сервер $SCRNAME остановлен";
