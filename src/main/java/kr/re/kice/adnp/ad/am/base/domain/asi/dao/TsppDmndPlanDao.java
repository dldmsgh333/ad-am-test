// TsppDmndPlanDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.TsppDmndPlanVo;

@Repository("tsppDmndPlanDao")
public class TsppDmndPlanDao extends EgovAbstractMapper {
	private final String namespace = "tsppDmndPlan.";

	public TsppDmndPlanVo findById(Integer tsppDmndPlanSn) {
		return selectOne(namespace + "selectById", tsppDmndPlanSn);
	}

	public int insert(TsppDmndPlanVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(TsppDmndPlanVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer tsppDmndPlanSn) {
		return delete(namespace + "delete", tsppDmndPlanSn);
	}
}
