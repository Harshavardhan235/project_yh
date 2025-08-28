@echo off
setlocal

set MVNW_REPOURL=https://repo.maven.apache.org/maven2
set WRAPPER_JAR=.mvn\wrapper\maven-wrapper.jar
set WRAPPER_URL=%MVNW_REPOURL%/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar

if exist "%WRAPPER_JAR%" (
  rem exists
) else (
  if not exist .mvn\wrapper mkdir .mvn\wrapper
  powershell -Command "[Net.ServicePointManager]::SecurityProtocol = 'Tls12'; Invoke-WebRequest -UseBasicParsing '%WRAPPER_URL%' -OutFile '%WRAPPER_JAR%'" || (
    echo Failed to download Maven Wrapper jar
    exit /b 1
  )
)

set JAVA_EXE=java.exe
where %JAVA_EXE% >nul 2>nul || (
  echo JAVA not found in PATH
  exit /b 1
)

set DOWNLOAD_URL=%MVNW_REPOURL%/org/apache/maven/apache-maven/3.9.7/apache-maven-3.9.7-bin.zip
set DISTRIBUTION=.mvn\wrapper\apache-maven-3.9.7-bin.zip
set MVN_HOME=.mvn\wrapper\apache-maven-3.9.7

if exist "%MVN_HOME%" (
  rem ok
) else (
  if not exist .mvn\wrapper mkdir .mvn\wrapper
  powershell -Command "[Net.ServicePointManager]::SecurityProtocol = 'Tls12'; Invoke-WebRequest -UseBasicParsing '%DOWNLOAD_URL%' -OutFile '%DISTRIBUTION%'" || (
    echo Failed to download Maven distribution
    exit /b 1
  )
  powershell -Command "Expand-Archive -Path '%DISTRIBUTION%' -DestinationPath '.mvn/wrapper' -Force" || (
    echo Failed to extract Maven distribution
    exit /b 1
  )
)

set MAVEN_CMD="%MVN_HOME%\bin\mvn.cmd"

%MAVEN_CMD% %*

endlocal

