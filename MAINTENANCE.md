# LMS Project - Maintenance Guide

## Requirements
JDK 17 or later, Maven

## Build
mvn clean install

## Test
mvn test

## Run
java -cp target/classes com.hitms.lms.App

## API Docs
mvn javadoc:javadoc

## Notes for contributors
- LibraryService keeps members in memory; data is lost when the program exits.
- addMember replaces an existing member with the same ID.
- findMemberById returns null if the ID is not found.
- Update Javadoc whenever the code changes.