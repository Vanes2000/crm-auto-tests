package crm.preset.api.account.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateAccountRequest  {

	private String birthday;

	private String color;

	@JsonProperty("object_type")
	private String objectType;

	@JsonProperty("permission_id")
	private int permissionId;

	private String fio;

	@JsonProperty("office_id")
	private String officeId;

	@JsonProperty("landline_phone")
	private String landlinePhone;

	private String password;

	private String telefon;

	private String name;

	@JsonProperty("direction_json")
	private String directionJson;

	@JsonProperty("is_chief")
	private boolean isChief;

	@JsonProperty("chief_id")
	private int chiefId;

	private String email;

	private String username;

}
