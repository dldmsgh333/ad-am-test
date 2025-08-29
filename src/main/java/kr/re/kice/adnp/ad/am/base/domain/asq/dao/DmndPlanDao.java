package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanVo;

@Repository("dmndPlanDao")
public class DmndPlanDao extends EgovAbstractMapper {

	private final String nameSpace = "dmndPlan.";

	public DmndPlanVo findById(String dmndPlanId) {
		return selectOne(nameSpace + "selectById", dmndPlanId);
	}

	public int insert(DmndPlanVo vo) {
		return insert(nameSpace + "insert", vo);
	}

	public int update(DmndPlanVo vo) {
		return update(nameSpace + "update", vo);
	}

	public int delete(Integer dmndPlanId) {
		return delete(nameSpace + "delete", dmndPlanId);
	}
}
