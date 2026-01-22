@echo off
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

setlocal

set "WRAPPER_JAR=.mvn\wrapper\maven-wrapper.jar"
set "WRAPPER_PROPERTIES=.mvn\wrapper\maven-wrapper.properties"

if not exist "%WRAPPER_JAR%" (
  for /f "usebackq tokens=2 delims==" %%A in ("%WRAPPER_PROPERTIES%") do (
    if "%%A" NEQ "" (
      set "WRAPPER_URL=%%A"
      goto download
    )
  )
  set "WRAPPER_URL=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"

  :download
  echo Downloading Maven Wrapper...
  where powershell >nul 2>nul
  if %ERRORLEVEL% EQU 0 (
    powershell -Command "Invoke-WebRequest -Uri '%WRAPPER_URL%' -OutFile '%WRAPPER_JAR%'"
  ) else (
    where curl >nul 2>nul
    if %ERRORLEVEL% EQU 0 (
      curl -o "%WRAPPER_JAR%" "%WRAPPER_URL%"
    ) else (
      echo Error: curl or powershell is required to download Maven Wrapper. 1>&2
      exit /b 1
    )
  )
)

set "MAVEN_PROJECTBASEDIR=%CD%"

if "%JAVA_HOME%"=="" (
  echo Warning: JAVA_HOME environment variable is not set.
)

set "MAVEN_CMD_LINE_ARGS=%*"

set "WRAPPER_LAUNCHER=org.apache.maven.wrapper.MavenWrapperMain"

"%JAVA_HOME%\bin\java" %MAVEN_OPTS% ^
  "-Dmaven.multiModuleProjectDirectory=%MAVEN_PROJECTBASEDIR%" ^
  -classpath "%WRAPPER_JAR%" ^
  %WRAPPER_LAUNCHER% %MAVEN_CMD_LINE_ARGS%

endlocal
