# opal-common-lib

Shared Opal components for authentication, authorisation, and other cross-cutting concerns.
This module builds a reusable Java library—there is no runnable Spring Boot application here. 

## CI/CD

To support development if code is merged into master with a new version, the CI/CD pipeline will automatically publish the new version to Azure Artifacts. The library is then available for consumption by other services via Maven coordinates `uk.gov.hmcts:opal-common-lib:<version>`.

To ensure that PR's that require a new version are correctly deployed, if the label 'new-version' is applied to a PR, the pipeline will automatically bump the version in `build.gradle` (if it is different to master).

## Build & Test

Use the bundled Gradle wrapper:

```bash
./gradlew clean build
```

The task runs the JUnit 5 test suite and produces `build/libs/opal-common-lib-<version>.jar`.
During day-to-day work the library is usually brought into `opal-fines-service` via Gradle composite build (`includeBuild('../opal-common-lib')` in settings.gradle), which gives instant feedback in IntelliJ.

## Local Development Tips

- Library source lives under `src/main/java/uk/gov/hmcts/opal/common/...`; unit tests live in `src/test/java/uk/gov/hmcts/opal/common/...`.
- Additional source sets (`functionalTest`, `integrationTest`, `smokeTest`) are configured and available if extra coverage is helpful.
- Dependency versions are managed through the Spring Boot and Spring Cloud BOMs declared in `build.gradle`.
- If you prefer testing the published coordinates instead of `includeBuild`, install the jar to your local Maven cache:
  ```bash
  ./gradlew publishToMavenLocal
  ```
  Then depend on `uk.gov.hmcts:opal-common-lib:<version>` from the consuming project.

## Permission Model

The shared authentication models expose permissions via the `PermissionDescriptor`
contract. Each consuming service supplies its own implementation (an `enum` is the
recommended approach) that returns the numeric id issued by the user service. For example:

```java
@Getter
@RequiredArgsConstructor
public enum FinesPermission implements PermissionDescriptor {
    ACCOUNT_ENQUIRY(3L, "Account Enquiry");

    private final long id;
    private final String description;
}
```

Those enums can then be passed straight into `UserState` and `BusinessUnitUser`
helpers (`hasPermission`, `anyBusinessUnitUserHasPermission`, etc.).

## Publishing

Azure Artifacts publishing is handled by the CI pipeline once pull requests merge; no local publish step is required when developing.

## License

This project is licensed under the MIT License – see [LICENSE](LICENSE) for details.

# Migration Guide

v0.3.43
Updated the `OpalGlobalExceptionHandler` to return `HttpStatus.BAD_REQUEST` instead of `HttpStatus.NOT_ACCEPTABLE` for `HttpMediaTypeNotAcceptableException` and `MethodArgumentTypeMismatchException`. 
This change ensures that the API returns a more appropriate status code for these types of errors, improving the clarity of error responses for clients.
When upgrading to v0.3.20, please review any custom exception handling logic in your application that may rely on the previous status codes and update it accordingly to handle `HttpStatus.BAD_REQUEST` for these exceptions this may include updating existing test cases.
v0.3.45
Reverted the `OpalGlobalExceptionHandler` to return `HttpStatus.NOT_ACCEPTABLE` instead of `HttpStatus.BAD_REQUEST` for `HttpMediaTypeNotAcceptableException` 
This change ensures that the API returns a more appropriate status code for these types of errors, improving the clarity of error responses for clients.
When upgrading to v0.3.44, please review any custom exception handling logic in your application that may rely on the previous status codes and update it accordingly to handle `HttpStatus.BAD_REQUEST` for these exceptions this may include updating existing test cases.