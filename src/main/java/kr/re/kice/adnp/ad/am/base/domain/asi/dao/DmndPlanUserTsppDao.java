// DmndPlanUserTsppDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.DmndPlanUserTsppVo;

@Repository("dmndPlanUserTsppDao")
public class DmndPlanUserTsppDao extends EgovAbstractMapper {
	private final String namespace = "dmndPlanUserTspp.";

	public DmndPlanUserTsppVo findById(Integer tsppDmndRqstSn, Integer tsppSn) {
		DmndPlanUserTsppVo param = DmndPlanUserTsppVo.builder()
			.tsppDmndRqstSn(tsppDmndRqstSn)
			.tsppSn(tsppSn)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(DmndPlanUserTsppVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(DmndPlanUserTsppVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(DmndPlanUserTsppVo vo) {
		return delete(namespace + "delete", vo);
	}
}
