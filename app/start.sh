#!/bin/bash
set -e

if [ -f /app/.env ]; then
  set -a
  source <(sed 's/\r$//' /app/.env)
  set +a
fi

echo "[1/2] Starting MySQL..."
service mysql start

# MySQL 데이터베이스 및 계정 초기화 (최초 기동 시 자동 생성)
mysql -u root << 'SQL'
CREATE DATABASE IF NOT EXISTS liontech_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
CREATE USER IF NOT EXISTS 'root'@'localhost' IDENTIFIED BY '1234';
CREATE USER IF NOT EXISTS 'root'@'127.0.0.1' IDENTIFIED BY '1234';
GRANT ALL PRIVILEGES ON liontech_db.* TO 'root'@'localhost';
GRANT ALL PRIVILEGES ON liontech_db.* TO 'root'@'127.0.0.1';
FLUSH PRIVILEGES;
SQL

echo "[2/2] Starting Spring Boot Backend..."
exec java -jar /app/app.jar