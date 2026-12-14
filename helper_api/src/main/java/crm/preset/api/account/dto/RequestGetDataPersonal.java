package crm.preset.api.account.dto;

import java.util.List;

public class RequestGetDataPersonal{
	private String searchGlobal;
	private List<Object> searchColumns;
	private int countRows;
	private List<Object> filters;
	private int currentPage;
	private List<Object> sorts;

	public String getSearchGlobal(){
		return searchGlobal;
	}

	public List<Object> getSearchColumns(){
		return searchColumns;
	}

	public int getCountRows(){
		return countRows;
	}

	public List<Object> getFilters(){
		return filters;
	}

	public int getCurrentPage(){
		return currentPage;
	}

	public List<Object> getSorts(){
		return sorts;
	}
}