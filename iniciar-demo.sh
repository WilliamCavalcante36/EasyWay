#!/bin/sh
cd "$(dirname "$0")"
exec java -jar easyway.jar --spring.profiles.active=demo
