package uk.gov.hmcts.opal.common.user.authorisation.model;

import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.Locale;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PermissionV2Test {

    @ParameterizedTest
    @CsvSource({
        "CREATE_MANAGE_DRAFT_CASEFILES, Create and Manage Draft Casefiles",
        "CHECK_VALIDATE_DRAFT_CASEFILES, Check and validate draft Casefiles",
        "PUBLISH_FIXED_PENALTIES, Publish Fixed Penalties"
    })
    void lookupsResolveUserServicePermissions(String code, String name) {
        PermissionV2 expected = PermissionV2.valueOf(code);

        assertSame(expected, PermissionV2.fromPermissionCode(code));
        assertSame(expected, PermissionV2.fromPermissionName(name));
        assertSame(expected, PermissionV2.fromPermissionName(name.toUpperCase(Locale.ROOT).replace(" ", "_")));
    }
}
