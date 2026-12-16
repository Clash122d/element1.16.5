#!/bin/bash

SCRNAME=`basename $(pwd)`
MINMEMORY="3G"
MAXMEMORY="12G"
JAR_FILE="server.jar"
JMX_PORT="25578"

if test -f "start.sh.local"; then
    echo "Найден файл start.sh.local, выполняем его...";
    source start.sh.local;
fi

screen -wipe $SCRNAME > /dev/null 2>&1

echo "Запускаем сервер $SCRNAME";

SCR=`ps -u $USER -o command | grep "\-Dserver=$SCRNAME\s"`;

if [ "$SCR" != "" ];
then
  echo "Уже существует процесс сервера:";
  echo $SCR;
  echo "";
  exit 0;
fi

ulimit -c unlimited
screen -dmS $SCRNAME bash -c "ulimit -c unlimited; \
    java \
    -Dserver=$SCRNAME \
    -DIReallyKnowWhatIAmDoingISwear \
    -server \
    -Xms$MINMEMORY \
    -Xmx$MAXMEMORY \
    -XX:+UseZGC \
    --add-opens java.base/java.lang=ALL-UNNAMED \
    --add-opens java.base/java.lang.reflect=ALL-UNNAMED \
    --add-opens java.base/java.lang.invoke=ALL-UNNAMED \
    --add-opens java.base/java.time=ALL-UNNAMED \
    --add-opens java.base/java.util=ALL-UNNAMED \
    --add-opens java.base/java.util.concurrent=ALL-UNNAMED \
    --add-opens java.base/java.util.regex=ALL-UNNAMED \
    --add-opens java.base/java.io=ALL-UNNAMED \
    --add-opens java.base/jdk.internal.reflect=ALL-UNNAMED \
    -Dfile.encoding=UTF-8 \
    -Dcom.sun.management.jmxremote \
    -Dcom.sun.management.jmxremote.port=$JMX_PORT \
    -Dcom.sun.management.jmxremote.ssl=false \
    -Dcom.sun.management.jmxremote.local.only=false \
    -Dcom.sun.management.jmxremote.access.file=/home/$USER/jmxremote.access \
    -Dcom.sun.management.jmxremote.password.file=/home/$USER/jmxremote.password \
    -Dcom.sun.management.jmxremote.password.toHashes=false \
    -Djava.rmi.server.hostname="185.207.214.189" \
    -XX:+HeapDumpOnOutOfMemoryError -XX:HeapDumpPath=/home/$USER \
    -Dlog4j2.formatMsgNoLookups=true \
    -jar $JAR_FILE;"

