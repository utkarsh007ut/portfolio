#!/bin/sh
# ----------------------------------------------------------------------------
# Apache Maven Wrapper startup batch script, version 3.3.2
# ----------------------------------------------------------------------------
set -euf
[ "${MVNW_VERBOSE-}" != debug ] || set -x

# OS specific support.
native_path() { printf %s\\n "$1"; }
case "$(uname)" in
CYGWIN* | MINGW*) [ -z "${JAVA_HOME-}" ] || JAVA_HOME="$(cygpath --unix "$JAVA_HOME")" ; native_path() { cygpath --path --windows "$1"; } ;;
esac

# set JAVACMD and JAVACCMD
set_java_home() {
  if [ -n "${JAVA_HOME-}" ]; then
    if [ -x "$JAVA_HOME/jre/sh/java" ]; then
      JAVACMD="$JAVA_HOME/jre/sh/java"
      JAVACCMD="$JAVA_HOME/jre/sh/javac"
    else
      JAVACMD="$JAVA_HOME/bin/java"
      JAVACCMD="$JAVA_HOME/bin/javac"
    fi
    if [ ! -x "$JAVACMD" ]; then
      die "ERROR: JAVA_HOME is set to an invalid directory: $JAVA_HOME"
    fi
  else
    JAVACMD="`\\unset -f command; \\command -v java`" || JAVACMD="`\\unset -f command; \\command -v java`" || die "ERROR: JAVA_HOME is not set and no 'java' command could be found in your PATH."
    JAVACCMD="`\\unset -f command; \\command -v javac`" || JAVACCMD=""
  fi
}

die() { printf '%s\n' "$1" >&2; exit 1; }

# traverses directory structure from process work directory to filesystem root
# first directory with .mvn subdirectory is considered project base directory
find_maven_basedir() {
  if [ -z "${MAVEN_PROJECTBASEDIR-}" ]; then
    basedir=$(pwd)
    while [ "$basedir" != '/' ] && [ "$basedir" != '' ]; do
      if [ -d "$basedir/.mvn" ]; then
        MAVEN_PROJECTBASEDIR="$basedir"
        break
      fi
      basedir=$(dirname "$basedir")
    done
  fi
  printf '%s' "${MAVEN_PROJECTBASEDIR:-$(pwd)}"
}

# read wrapper properties
wrapper_properties() {
  while IFS="=" read -r key value; do
    case "$key" in
      distributionUrl) distributionUrl=$(printf '%s' "$value" | tr -d '\r') ;;
      wrapperUrl) wrapperUrl=$(printf '%s' "$value" | tr -d '\r') ;;
    esac
  done < "$1"
}

MAVEN_PROJECTBASEDIR=$(find_maven_basedir)
export MAVEN_PROJECTBASEDIR
WRAPPER_DIR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper"
WRAPPER_JAR="$WRAPPER_DIR/maven-wrapper.jar"
WRAPPER_PROPS="$WRAPPER_DIR/maven-wrapper.properties"

[ -r "$WRAPPER_PROPS" ] || die "Could not find $WRAPPER_PROPS"
wrapper_properties "$WRAPPER_PROPS"

set_java_home

# For Cygwin/MinGW, switch paths to Windows format before running java
if [ "${cygwin-}" = true ] || [ "${mingw-}" = true ]; then
  [ -n "${JAVA_HOME-}" ] && JAVA_HOME=$(cygpath --path --windows "$JAVA_HOME")
  [ -n "${MAVEN_PROJECTBASEDIR-}" ] && MAVEN_PROJECTBASEDIR=$(cygpath --path --windows "$MAVEN_PROJECTBASEDIR")
fi

exec "$JAVACMD" \
  $MAVEN_OPTS \
  $MAVEN_DEBUG_OPTS \
  -classpath "$(native_path "$WRAPPER_JAR")" \
  "-Dmaven.multiModuleProjectDirectory=$(native_path "$MAVEN_PROJECTBASEDIR")" \
  org.apache.maven.wrapper.MavenWrapperMain \
  "$@"