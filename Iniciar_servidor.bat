@echo off
title MongoDB Servidor
set "BASE_DIR=%~dp0"
set "DATA_DIR=%BASE_DIR%data"
set "BIN_DIR=%BASE_DIR%mongodb-servidor\bin"

if not exist "%DATA_DIR%" mkdir "%DATA_DIR%"

echo Iniciando MongoDB Server en %DATA_DIR%...
"%BIN_DIR%\mongod.exe" --dbpath "%DATA_DIR%"
pause