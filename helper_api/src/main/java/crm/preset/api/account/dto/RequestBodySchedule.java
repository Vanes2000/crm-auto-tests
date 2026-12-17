package crm.preset.api.account.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RequestBodySchedule{
	private String datetimeEnd;
	private String period;
	private int statusId;
	private int accountId;
	private String dateTarget;
	private int hour;
	private String timeStart;
	private int shift;
	private String timeEnd;
	private String type;
	private String permissionName;

}
