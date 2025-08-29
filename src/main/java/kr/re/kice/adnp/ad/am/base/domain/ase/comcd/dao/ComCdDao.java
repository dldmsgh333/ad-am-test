package kr.re.kice.adnp.ad.am.base.domain.ase.comcd.dao;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.ase.comcd.vo.ComCdVo;

@Repository("comCdDao")
public class ComCdDao extends EgovAbstractMapper {
	private final String nameSpace = "comCd.";

	/**
	 * 코드 목록 조회
	 * @param param
	 * @return
	 */
	public List<ComCdVo> list(String mainCd) {
		return selectList(nameSpace + "list", mainCd);
	}

	/**
	 * 코드 그룹 조회
	 * @param param
	 * @return
	 */
	public List<String> groupList() {
		return selectList(nameSpace + "groupList");
	}

	/**
	 * 코드 트리: treeList
	 */
	//	public List<CHashMap> selectCodeTreeList(CHashMap param) {
	//	    return selectList(nameSpace + "selectCodeTreeList", param);
	//	}
}
