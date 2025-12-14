#!/bin/sh
set -e

echo "Starting H2 Database..."

# Start H2 server (NO -ifNotExists, NO -init)
java -jar /opt/h2/h2.jar \
    -tcp \
    -tcpAllowOthers \
    -tcpPort 9092 \
    -web \
    -webAllowOthers \
    -webPort 9999 &

# Wait for server to be ready
sleep 3

# echo "Running schema.sql..."

# java -cp /opt/h2/h2.jar org.h2.tools.RunScript \
#     -url jdbc:h2:tcp://localhost:9092//opt/h2/db/test \
#     -user sa \
#     -password "" \
#     -script /opt/h2/schema.sql \
#     -showResults

wait
