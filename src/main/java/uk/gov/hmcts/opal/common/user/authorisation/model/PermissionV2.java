package uk.gov.hmcts.opal.common.user.authorisation.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.launchdarkly.shaded.org.checkerframework.checker.nullness.qual.NonNull;
import java.util.Objects;
import java.util.stream.Stream;
import lombok.Getter;

@Getter
public enum PermissionV2 implements PermissionDescriptorV2 {

    //  Enumerations:
    ACCOUNT_ENQUIRY("ACCOUNT_ENQUIRY", "Account Enquiry"),
    ACCOUNT_ENQUIRY_NOTES("ACCOUNT_ENQUIRY_NOTES", "Account Enquiry - Account Notes"),
    ACCOUNT_MAINTENANCE("ACCOUNT_MAINTENANCE", "Account Maintenance"),
    ADD_ACCOUNT_ACTIVITY_NOTES("ADD_ACCOUNT_ACTIVITY_NOTES", "Add Account Activity Notes"),
    ADD_AND_REMOVE_PAYMENT_HOLD("ADD_AND_REMOVE_PAYMENT_HOLD", "Add and Remove payment hold"),
    AMEND_PAYMENT_TERMS("AMEND_PAYMENT_TERMS", "Amend Payment Terms"),
    CHECK_VALIDATE_DRAFT_ACCOUNTS("CHECK_VALIDATE_DRAFT_ACCOUNTS", "Check and Validate Draft Accounts"),
    COLLECTION_ORDER("COLLECTION_ORDER", "Collection Order"),
    CONSOLIDATE("CONSOLIDATE", "Consolidate"),
    CREATE_MANAGE_DRAFT_ACCOUNTS("CREATE_MANAGE_DRAFT_ACCOUNTS", "Create Manage Draft Accounts"),
    ENTER_ENFORCEMENT("ENTER_ENFORCEMENT", "Enter Enforcement"),
    OPERATIONAL_REPORT_BY_ENFORCEMENT("OPERATIONAL_REPORT_BY_ENFORCEMENT", "Operational Report by Enforcement"),
    OPERATIONAL_REPORT_BY_PAYMENTS("OPERATIONAL_REPORT_BY_PAYMENTS", "Operational report by payments"),
    SEARCH_AND_VIEW_ACCOUNTS("SEARCH_AND_VIEW_ACCOUNTS", "Search and view accounts"),
    VIEW_CREDITOR_BACS("VIEW_CREDITOR_BACS", "View creditor BACS"),
    AUTO_ENFORCEMENT("AUTO_ENFORCEMENT", "Auto Enforcement"),
    PROCESS_PAYMENTS("PROCESS_PAYMENTS", "Process Payments"),
    VIEW_REPORTS("VIEW_REPORTS", "View Reports"),
    VIEW_INTERFACE_FILES("VIEW_INTERFACE_FILES", "View Interface Files"),
    CREATE_INTERFACE_FILES("CREATE_INTERFACE_FILES", "Create Interface Files"),
    PROCESS_AND_ALLOCATE_PAYMENTS("PROCESS_AND_ALLOCATE_PAYMENTS", "Process and Allocate Payments"),
    ACCOUNT_MAINTENANCE_MINOR_CREDITOR("ACCOUNT_MAINTENANCE_MINOR_CREDITOR", "Account Maintenance Minor Creditor"),
    MANAGE_ALTERNATE_PAYMENT_REFERENCES("MANAGE_ALTERNATE_PAYMENT_REFERENCES", "Manage Alternate Payment References"),
    VIEW_SUSPENSE_ITEMS("VIEW_SUSPENSE_ITEMS", "View Suspense Items"),
    MANAGE_SUSPENSE_ITEMS("MANAGE_SUSPENSE_ITEMS", "Manage Suspense Items"),
    UPLOAD_VARIANT_BANKING_FILES("UPLOAD_VARIANT_BANKING_FILES", "Upload Variant Banking Files"),
    CREATE_MANAGE_DRAFT_CASEFILES("CREATE_MANAGE_DRAFT_CASEFILES", "Create and Manage Draft Casefiles"),
    CHECK_VALIDATE_DRAFT_CASEFILES("CHECK_VALIDATE_DRAFT_CASEFILES", "Check and validate draft Casefiles"),
    PUBLISH_FIXED_PENALTIES("PUBLISH_FIXED_PENALTIES", "Publish Fixed Penalties");


    /**
     * Convenience aggregate used by parts of the service that require both draft account permissions.
     */
    public static final PermissionV2[] DRAFT_ACCOUNT_PERMISSIONS = {
        CREATE_MANAGE_DRAFT_ACCOUNTS, CHECK_VALIDATE_DRAFT_ACCOUNTS
    };

    //  Properties:
    @JsonProperty("permission_code")
    @NonNull
    private final String permissionCode;

    @JsonProperty("permission_name")
    @NonNull
    private final String permissionName;

    /**
     * Enumeration constructor.
     *
     * @param permissionCode The enumeration code
     * @param permissionName The enumeration name
     */
    PermissionV2(String permissionCode, String permissionName) {
        this.permissionCode = permissionCode;
        this.permissionName = permissionName;
    }

    boolean matchesPermissions(PermissionDescriptorV2 candidate) {
        return Objects.equals(candidate.getPermissionCode(), permissionCode);
    }

    public static PermissionV2 fromPermissionCode(String permissionCode) {
        return Stream.of(PermissionV2.values())
            .filter(permission -> permission.permissionCode.equals(permissionCode))
            .findFirst()
            .orElse(null);
    }

    public static PermissionV2 fromPermissionName(String permissionName) {
        return Stream.of(PermissionV2.values())
            .filter(permission -> matchPermissionName(permission.permissionName, permissionName))
            .findFirst()
            .orElse(null);
    }

    private static boolean matchPermissionName(String permissionName, String permissionCandidate) {
        boolean result = permissionName.equals(permissionCandidate);

        if (!result) {
            result = permissionName.toUpperCase().replace(" ", "_").equals(permissionCandidate);
        }

        return result;
    }

    public PermissionDescriptorV2 getDescriptor() {
        return new PermissionDescriptorV2() {
            @Override
            public String getPermissionCode() {
                return permissionCode;
            }

            @Override
            public String getPermissionName() {
                return permissionName;
            }
        };
    }

}
