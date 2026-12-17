package crm.preset.role;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum Role {

	DBA("[1,2,4,6,7]","[1,2,3,4,5,6,7,8,9,10,11,12,13]",4,"","#000000",true),

	MANAGER_RETAIL("[2]","[1,2,3,4,5]",1,"","#000000",false),

	OBD("[1,2,4,6,7]", "[1,2,3,4,5,6,7,8,9,10,11,12,13]", 7, "", "#000000", false),;

	private final String directionJson;

	private final String objectType;

	private final int permissionId;

	private final String officeId;

	private final String color;

	private final boolean isChief;

}