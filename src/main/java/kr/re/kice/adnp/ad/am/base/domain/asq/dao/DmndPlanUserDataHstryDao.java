package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import java.util.HashMap;
import java.util.Map;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanUserDataHstryVo;

@Repository("dmndPlanUserDataHstryDao")
public class DmndPlanUserDataHstryDao extends EgovAbstractMapper {
	private final String namespace = "dmndPlanUserDataHstry.";

	public DmndPlanUserDataHstryVo findById(Integer dmndRgstSn, Integer dataSn) {
		Map<String, Object> params = new HashMap<>();
		params.put("dmndRgstSn", dmndRgstSn);
		params.put("dataSn", dataSn);
		return selectOne(namespace + "selectById", params);
	}

	public int insert(DmndPlanUserDataHstryVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(DmndPlanUserDataHstryVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer dmndRgstSn, Integer dataSn) {
		Map<String, Object> params = new HashMap<>();
		params.put("dmndRgstSn", dmndRgstSn);
		params.put("dataSn", dataSn);
		return delete(namespace + "delete", params);
	}
}
