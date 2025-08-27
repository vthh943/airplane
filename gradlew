#!/bin/sh
# Gradle startup script

DIR="$( cd "$( dirname "$0" )" && pwd )"
exec java -Xmx64m -cp "$DIR/gradle/wrapper/gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain "$@"
