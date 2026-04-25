@echo off
REM Simple backup script for H2 database file (Windows)
set TIMESTAMP=%DATE:~10,4%%DATE:~4,2%%DATE:~7,2%_%TIME:~0,2%%TIME:~3,2%%TIME:~6,2%
set SRC_DIR=%~dp0data
set DST_DIR=%~dp0backups
if not exist "%DST_DIR%" mkdir "%DST_DIR%"
copy "%SRC_DIR%\football_db.mv.db" "%DST_DIR%\football_db_%TIMESTAMP%.mv.db"
echo Backup created at %DST_DIR%\football_db_%TIMESTAMP%.mv.db

