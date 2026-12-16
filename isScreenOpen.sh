#!/bin/bash

SCRNAME=`basename $(pwd)`

screen -wipe $SCRNAME > /dev/null 2>&1

SCR=`ps -u $USER -o command | grep "\-Dserver=$SCRNAME\s"`;

if [ "$SCR" != "" ];
then
	echo true
else
	echo false
fi
