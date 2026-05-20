@rem Gradle startup script for Windows
@if "%DEBUG%"=="" @echo off
@rem Set local scope for the variables
setlocal enabledelayedexpansion

set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.
@rem Resolve any "." and ".." in DIRNAME
for %%i in ("%DIRNAME%") do set DIRNAME=%%~fi

set APP_BASE_NAME=%~n0
set APP_HOME=%DIRNAME%

@rem Resolve application jar
set CLASSPATH=%APP_HOME%\gradle\wrapper\gradle-wrapper.jar

@rem Execute Gradle
"%JAVA_HOME%/bin/java.exe" -classpath "%CLASSPATH%" org.gradle.wrapper.GradleWrapperMain %*

:end
@endlocal & set EXIT_CODE=%ERRORLEVEL%
if not "%EXIT_CODE%"=="0" exit %EXIT_CODE%
exit /b %EXIT_CODE%
