package crm.preset.api.account.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RequestGetDataPersonal{
	private String searchGlobal;
	private List<Object> searchColumns;
	private int countRows;
	private List<Object> filters;
	private int currentPage;
	private List<Object> sorts;

}