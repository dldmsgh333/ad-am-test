package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.RvwPlanRvwrVo;

@Repository("rvwPlanRvwrDao")
public class RvwPlanRvwrDao extends EgovAbstractMapper {
	private final String namespace = "rvwPlanRvwr.";

	public RvwPlanRvwrVo findById(Integer dmndPlanSn, Integer userSn, String schlSeCd, Integer sbjctSn,
		Integer dmndPlanUserSn) {
		RvwPlanRvwrVo param = RvwPlanRvwrVo.builder()
			.dmndPlanSn(dmndPlanSn)
			.userSn(userSn)
			.schlSeCd(schlSeCd)
			.sbjctSn(sbjctSn)
			.dmndPlanUserSn(dmndPlanUserSn)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(RvwPlanRvwrVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwPlanRvwrVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(RvwPlanRvwrVo vo) {
		return delete(namespace + "delete", vo);
	}
}
