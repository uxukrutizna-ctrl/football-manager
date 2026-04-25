@echo off
REM Build and run the app locally with Maven (Windows)
setlocal
if not defined MAVEN_HOME (
  echo Please ensure Maven is installed and MAVEN_HOME is set.
)
mvn -DskipTests clean package
if ERRORLEVEL 1 (
  echo Build failed
  exit /b 1
)

REM Create data and uploads directories if missing
if not exist "./data" mkdir data
if not exist "./uploads" mkdir uploads

java -jar target\*.jar %*

