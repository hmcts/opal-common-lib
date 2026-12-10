package uk.gov.hmcts.opal.common.user.authorisation.client.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import uk.gov.hmcts.opal.common.user.authorisation.model.BusinessUnitType;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BusinessUnitUserDto {

    @JsonProperty("business_unit_user_id")
    private String businessUnitUserId;

    @JsonProperty("business_unit_id")
    private Short businessUnitId;

    @JsonProperty("permissions")
    private List<PermissionDto> permissions;

    @JsonProperty("business_unit_type")
    private BusinessUnitType businessUnitType;
}
