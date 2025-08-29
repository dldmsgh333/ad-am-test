package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.DmndPlanUserIgiTsppVo;

@Repository("dmndPlanUserIgiTsppDao")
public class DmndPlanUserIgiTsppDao extends EgovAbstractMapper {
	private final String namespace = "dmndPlanUserIgiTspp.";

	public DmndPlanUserIgiTsppVo findById(Integer tsppDmndRqstSn, Integer tsppSn, Integer rvwCycl) {
		DmndPlanUserIgiTsppVo param = DmndPlanUserIgiTsppVo.builder()
			.tsppDmndRqstSn(tsppDmndRqstSn)
			.tsppSn(tsppSn)
			.rvwCycl(rvwCycl)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(DmndPlanUserIgiTsppVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(DmndPlanUserIgiTsppVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(DmndPlanUserIgiTsppVo vo) {
		return delete(namespace + "delete", vo);
	}
}
