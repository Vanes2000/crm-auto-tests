package crm.preset.api.account.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestBodySchedule{

	@JsonProperty("datetime_end")
	private String datetimeEnd;

	private String period;

	@JsonProperty("status_id")
	private int statusId;

	@JsonProperty("account_id")
	private int accountId;

	@JsonProperty("date_taget")
	private LocalDate dateTarget;
	private int hour;

	@JsonProperty("time_start")
	private String timeStart;

	private int shift;

	@JsonProperty("time_end")
	private String timeEnd;

	private String type;

	@JsonProperty("permission_name")
	private String permissionName;

}
