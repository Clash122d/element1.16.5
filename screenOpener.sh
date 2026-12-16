#!/bin/bash

SCRNAME=`basename $(pwd)`

screen -wipe $SCRNAME > /dev/null 2>&1

while (true)
do
  echo "Пытаемся запустить скрин $SCRNAME"
  screen -r -x $SCRNAME
  sleep 10
done
