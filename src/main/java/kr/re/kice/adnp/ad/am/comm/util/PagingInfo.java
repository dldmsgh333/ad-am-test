package kr.re.kice.adnp.ad.am.comm.util;

import com.google.common.base.CaseFormat;

import kr.re.kice.adnp.ad.am.comm.CHashMap;

/**
 * 페이징 관련 정보를 담고 있다.
 *
 */
public class PagingInfo {
	protected static String totalRecordCountColumnName = "pgTotalCnt";

	protected boolean autoPaging = true;
	protected boolean paging = true;

	protected String sidx = "";
	protected String sort = "DESC";

	protected String jsonDataRootName = "data";
	protected String totalRecordCountName = "records";
	protected String totalPageCountName = "total";
	protected String pageIndexName = "page";
	protected String pageUnitName = "rows";

	protected int totalRecordCount = 0;
	protected int totalPageCount = 0;
	protected int pageIndex = 0;
	protected int pageUnit = 0;

	public PagingInfo(CHashMap param) {
		if (param.containsKey("jsonDataRootName") == true) {
			jsonDataRootName = param.getString("jsonDataRootName");
		}

		if (param.containsKey("totalRecordCountName") == true) {
			totalRecordCountName = param.getString("totalRecordCountName");
		}

		if (param.containsKey("totalPageCountName") == true) {
			totalPageCountName = param.getString("totalPageCountName");
		}

		if (param.containsKey("pageIndexName") == true) {
			pageIndexName = param.getString("pageIndexName");
		}

		if (param.containsKey("pageUnitName") == true) {
			pageUnitName = param.getString("pageUnitName");
		}

		this.paging = param.containsKey("paging") == true ? param.getBoolean("paging") : true;
		this.autoPaging = param.containsKey("autoPaging") == true ? param.getBoolean("autoPaging") : true;

		this.sidx = CaseFormat.LOWER_CAMEL.to(CaseFormat.UPPER_UNDERSCORE, param.getString("sidx"));
		this.sort = param.containsKey("sord") == true ? param.get("sord").toString().toUpperCase() : "DESC";

		this.totalRecordCount = param.getInt(this.totalRecordCountName);
		this.pageIndex = param.getInt(this.pageIndexName, 1);
		this.pageUnit = param.getInt(this.pageUnitName, 10);
	}

	/**
	 * 페이징시 전체 row의 개수를 반환 하는 컬럼 이름
	 *
	 * @param name
	 */
	public static void setTotalRecordCountColumnName(String name) {
		totalRecordCountColumnName = name;
	}

	/**
	 * 쿼리 구문을 자동으로 페이징 쿼리로 변환 할지 여부
	 *
	 * @return
	 */
	public boolean isAutoPaging() {
		return autoPaging;
	}

	public void setAutoPaging(boolean autoPaging) {
		this.autoPaging = autoPaging;
	}

	/**
	 * 페이징 여부<br>
	 * false시 totalPageCount를 계산하지 않으며, 자동 페이지 쿼리도 변환 하지 않는다.
	 *
	 * @return
	 */
	public boolean isPaging() {
		return paging;
	}

	public void setPaging(boolean paging) {
		this.paging = paging;
	}

	/**
	 * 페이징시 정렬 컬럼 이름
	 *
	 * @return
	 */
	public String getSidx() {
		return sidx;
	}

	public void setSidx(String sidx) {
		this.sidx = sidx;
	}

	/**
	 * 페이징시 정렬 방법(기본 desc)
	 *
	 * @return
	 */
	public String getSort() {
		return sort;
	}

	public void setSort(String sort) {
		this.sort = sort;
	}

	/**
	 * 클라이언트에서 jsonDataRootName을 보내왔다면 서버 결과가 한 건 이상인 ArrayList일 경우<br>
	 * BindingAwareModelMapEx에서 jsonData이름을 jsonDataRootName으로 설정하여 보낸다.
	 *
	 * @return
	 */
	public String getJsonDataRootName() {
		return this.jsonDataRootName;
	}

	public int setTotalRecordCount(int totalRecordCount) {
		this.totalRecordCount = totalRecordCount;

		if (this.isPaging() == true) {
			this.totalPageCount = this.totalRecordCount / this.pageUnit;

			if (this.totalPageCount < 1) {
				this.totalPageCount = 1;
			} else {
				this.totalPageCount += (this.totalRecordCount % this.pageUnit == 0 ? 0 : 1);
			}
		}

		return this.totalRecordCount;
	}

	/**
	 * ROW 전체 개수
	 *
	 * @return
	 */
	public int getTotalRecordCount() {
		return this.totalRecordCount;
	}

	/**
	 * 페이지 개수
	 *
	 * @return
	 */
	public int getTotalPageCount() {
		return this.totalPageCount;
	}

	/**
	 * 현재 페이지 No
	 *
	 * @return
	 */
	public int getPageIndex() {
		return this.pageIndex;
	}

	/**
	 * 한번에 출력 되는 ROW 개수
	 *
	 * @return
	 */
	public int getPageUnit() {
		return this.pageUnit;
	}

	/**
	 * ROW 전체 개수를 클라이언트에 보내줄때 지정 되는 이름
	 *
	 * @return
	 */
	public String getTotalRecordCountName() {
		return this.totalRecordCountName;
	}

	/**
	 * 페이지 개수를 클라이언트에 보내줄때 지정 되는 이름
	 *
	 * @return
	 */
	public String getTotalPageCountName() {
		return this.totalPageCountName;
	}

	/**
	 * 현재 페이지 No 값의 이름
	 *
	 * @return
	 */
	public String getPageIndexName() {
		return this.pageIndexName;
	}

	/**
	 * 한번에 출력 되는 개수 값의 이름
	 */
	public String getPageUnitName() {
		return this.pageUnitName;
	}
}
