@REM ----------------------------------------------------------------------------
@REM Licensed to the Apache Software Foundation (ASF) under one
@REM or more contributor license agreements.  See the NOTICE file
@REM distributed with this work for additional information
@REM regarding copyright ownership.  The ASF licenses this file
@REM to you under the Apache License, Version 2.0 (the
@REM "License"); you may not use this file except in compliance
@REM with the License.  You may obtain a copy of the License at
@REM
@REM    https://www.apache.org/licenses/LICENSE-2.0
@REM
@REM Unless required by applicable law or agreed to in writing,
@REM software distributed under the License is distributed on an
@REM "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
@REM KIND, either express or implied.  See the License for the
@REM specific language governing permissions and limitations
@REM under the License.
@REM ----------------------------------------------------------------------------

@REM ----------------------------------------------------------------------------
@REM Apache Maven Wrapper startup batch script, version 3.2.0
@REM
@REM Optional ENV vars
@REM   MVNW_REPOURL - repo url base for downloading maven distribution
@REM   MVNW_USERNAME/MVNW_PASSWORD - user and password for downloading maven
@REM   MVNW_VERBOSE - true: enable verbose log; others: silence the output
@REM ----------------------------------------------------------------------------

@IF "%HOME%"=="" (set "HOME=%HOMEDRIVE%%HOMEPATH%")
@setlocal

set ERROR_CODE=0

set MAVEN_CMD_LINE_ARGS=
:parse_args
if "%~1"=="" goto endparse_args
set "MAVEN_CMD_LINE_ARGS=%MAVEN_CMD_LINE_ARGS% %~1"
shift
goto parse_args
:endparse_args

if not "%JAVA_HOME%"=="" goto OkJHome
echo.
echo Error: JAVA_HOME is not set.
exit /b 1

:OkJHome
if exist "%JAVA_HOME%\bin\java.exe" goto init
echo.
echo Error: JAVA_HOME is set to an invalid directory.
echo JAVA_HOME = "%JAVA_HOME%"
exit /b 1

:init
set MAVEN_CMD_LINE_ARGS=%MAVEN_CMD_LINE_ARGS:~1%

for %%i in (java.exe) do set JAVA_EXE=%%~$PATH:i
if defined JAVA_EXE goto foundJavaExe
set JAVA_EXE="%JAVA_HOME%\bin\java.exe"

:foundJavaExe
if "%MAVEN_VERBOSE%"=="true" echo Found java executable at %JAVA_EXE%

set WRAPPER_JAR="%~dp0\.mvn\wrapper\maven-wrapper.jar"
set WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain

set MAVEN_PROJECTBASEDIR=%MAVEN_PROJECTBASEDIR%
if not "%MAVEN_PROJECTBASEDIR%"=="" goto endInit
set MAVEN_PROJECTBASEDIR=%~dp0
if "%MAVEN_PROJECTBASEDIR%"=="" set MAVEN_PROJECTBASEDIR=.
:endInit
set MAVEN_PROJECTBASEDIR=%MAVEN_PROJECTBASEDIR:~0,-1%

if exist %WRAPPER_JAR% goto execWrapper
if "%MVNW_VERBOSE%"=="true" echo Couldn't find %WRAPPER_JAR%, downloading it ...

set DOWNLOAD_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"
if not "%MVNW_REPOURL%"=="" set DOWNLOAD_URL="%MVNW_REPOURL%/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"

if "%MVNW_VERBOSE%"=="true" echo Downloading from: %DOWNLOAD_URL%

set WRAPPER_DST=%WRAPPER_JAR:"=%

@REM create .mvn/wrapper directory if it doesn't exist
if not exist "%~dp0\.mvn" mkdir "%~dp0\.mvn"
if not exist "%~dp0\.mvn\wrapper" mkdir "%~dp0\.mvn\wrapper"

set DOWNLOAD_CMD=
if exist C:\Windows\System32\curl.exe set DOWNLOAD_CMD=curl -o "%WRAPPER_DST%" %DOWNLOAD_URL%
if exist C:\Windows\System32\powershell.exe set DOWNLOAD_CMD=powershell -Command "Invoke-WebRequest %DOWNLOAD_URL% -OutFile '%WRAPPER_DST%'"
if exist C:\Windows\System32\wget.exe set DOWNLOAD_CMD=wget -O "%WRAPPER_DST%" %DOWNLOAD_URL%

if "%DOWNLOAD_CMD%"=="" (
  echo Error: Couldn't find a command-line tool to download the Maven Wrapper jar.
  exit /b 1
)

if "%MVNW_VERBOSE%"=="true" echo Executing: %DOWNLOAD_CMD%
call %DOWNLOAD_CMD%

if not exist %WRAPPER_JAR% (
  echo.
  echo Error: Failed to download Maven Wrapper from %DOWNLOAD_URL%
  exit /b 1
)

:execWrapper
if "%MVNW_VERBOSE%"=="true" echo Running Maven Wrapper main class.
"%JAVA_EXE%" %MAVEN_OPTS% %MAVEN_CLI_OPTS% -classpath %WRAPPER_JAR% "-Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR%" %WRAPPER_LAUNCHER% %MAVEN_CMD_LINE_ARGS%
if ERRORLEVEL 1 goto error
goto end

:error
set ERROR_CODE=1

:end
if "%MAVEN_BATCH_PAUSE%"=="on" pause
exit /b %ERROR_CODE%