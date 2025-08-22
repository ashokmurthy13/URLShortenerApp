#!/bin/bash

export MYSQL_PWD=s7
mysql --protocol tcp -u s7 < build.sql
