.PHONY: help clean build test lint format

help:
	@echo "make build | test | lint | format | clean"

clean:
	./gradlew clean

build:
	./gradlew :app:assembleDebug

test:
	./gradlew test

lint:
	./gradlew detekt ktlintCheck

format:
	./gradlew ktlintFormat

