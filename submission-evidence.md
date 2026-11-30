# Submission Evidence

- GitHub repository: [SmartBin Backend](https://github.com/Jorie404/smartbin-backend)

## 1. Static code analysis

I use Checkstyle to check the Java source code.

- Configuration: [pom.xml](https://github.com/Jorie404/smartbin-backend/blob/main/pom.xml) and [config/checkstyle.xml](https://github.com/Jorie404/smartbin-backend/blob/main/config/checkstyle.xml)
- Run the analysis from the project root: `mvn checkstyle:check`
- Result: The analysis passed with 0 violations.

## 2. Automatic analysis with pre-commit

I use pre-commit to run Checkstyle before each Git commit.

- Configuration: [.pre-commit-config.yaml](https://github.com/Jorie404/smartbin-backend/blob/main/.pre-commit-config.yaml)
- Install pre-commit: `pipx install pre-commit`
- Install the Git hook in the project: `pre-commit install`
- Run it on all files: `pre-commit run --all-files`
- Result: The hook passed and Checkstyle reported 0 violations.

## 3. Relevant logging

I added logs for smart bin operations and checked them while running the application.

- Service logs: [SmartBinService.java](https://github.com/Jorie404/smartbin-backend/blob/main/src/main/java/fr/mines/smartbin/SmartBinService.java)
- Log level setting: [application.properties](https://github.com/Jorie404/smartbin-backend/blob/main/src/main/resources/application.properties)
- I checked the TRACE, DEBUG, INFO, WARN, and ERROR levels in the application console.

## 4. Unit tests

I added service tests for creating, finding, updating, and rejecting smart bins.

- Tests: [SmartBinTest.java](https://github.com/Jorie404/smartbin-backend/blob/main/src/test/java/fr/mines/smartbin/SmartBinTest.java) and [SmartBinServiceTest.java](https://github.com/Jorie404/smartbin-backend/blob/main/src/test/java/fr/mines/smartbin/SmartBinServiceTest.java)
- Run the tests: `mvn test`
- Result: 10 tests passed with no failures or errors.

## 5. Debugging video

- Video: see Debugging video mp4 File in zip from ecampus, duration under 3 minutes.
- The video shows a conditional breakpoint, the call stack, a watch expression, and changing a value while paused.
- Since my previous version, I learned to use a conditional breakpoint, check the call stack and a watch expression, and change a value while the program is paused.

## 6. License

I chose the MIT License for this project.

- License file: [LICENSE](https://github.com/Jorie404/smartbin-backend/blob/main/LICENSE)

## 7. README

The README explains the project, requirements, build, tests, code checks, and API examples.

- File: [README.md](https://github.com/Jorie404/smartbin-backend/blob/main/README.md)

## 8. Code documentation and reference

I added short Javadocs to the main smart bin classes and service methods.

- Code documentation: [SmartBin.java](https://github.com/Jorie404/smartbin-backend/blob/main/src/main/java/fr/mines/smartbin/SmartBin.java) and [SmartBinService.java](https://github.com/Jorie404/smartbin-backend/blob/main/src/main/java/fr/mines/smartbin/SmartBinService.java)
- Maven plugin: [pom.xml](https://github.com/Jorie404/smartbin-backend/blob/main/pom.xml)
- Generate the reference documentation: `mvn javadoc:javadoc`
- Generated home page: `target/reports/apidocs/index.html`

## 9. Tutorial

I wrote a short tutorial to show how to create, check, and update a smart bin.

- Tutorial: [tutorial.md](https://github.com/Jorie404/smartbin-backend/blob/main/docs/tutorials/tutorial.md)

## 10. GitHub Release

I created a release for my SmartBin Backend project.

- Release: [SmartBin Backend 1.0.0](https://github.com/Jorie404/smartbin-backend/releases/tag/v1.0.0)
