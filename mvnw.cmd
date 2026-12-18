@ECHO OFF
SETLOCAL
SET MAVEN_PROJECTBASEDIR=%~dp0
IF NOT DEFINED MAVEN_CONFIG SET MAVEN_CONFIG=%USERPROFILE%\.m2
where mvn >NUL 2>NUL
IF NOT ERRORLEVEL 1 (
  mvn %*
  EXIT /B %ERRORLEVEL%
)

IF EXIST "%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.9\977a63e90f436cd6ade95b4c0e10c20c\bin\mvn.cmd" (
  CALL "%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.9.9\977a63e90f436cd6ade95b4c0e10c20c\bin\mvn.cmd" %*
  EXIT /B %ERRORLEVEL%
)

IF EXIST "%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.8.4-bin\52ccbt68d252mdldqsfsn03jlf\apache-maven-3.8.4\bin\mvn.cmd" (
  CALL "%USERPROFILE%\.m2\wrapper\dists\apache-maven-3.8.4-bin\52ccbt68d252mdldqsfsn03jlf\apache-maven-3.8.4\bin\mvn.cmd" %*
  EXIT /B %ERRORLEVEL%
)

ECHO Maven executable was not found in PATH or in the local Maven wrapper cache.
EXIT /B 1
