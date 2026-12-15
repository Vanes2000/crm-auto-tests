package crm.preset.api.account.dto;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class RequestGetDataPersonal{
	private String searchGlobal = "";
	private int[] searchColumns = new int[0];
	private int countRows = 20;
	private int[] filters = new int[0];
	private int currentPage = 1;
	private int[] sorts = new int[0];

}