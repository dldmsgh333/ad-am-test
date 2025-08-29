package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.RvwIgiUserVo;

@Repository("rvwIgiUserDao")
public class RvwIgiUserDao extends EgovAbstractMapper {
	private final String namespace = "rvwIgiUser.";

	public RvwIgiUserVo findById(Integer dmndPlanSn, Integer rvwRqstSn, Integer rvwCycl, Integer dataSn,
		Integer sbjctSn) {
		RvwIgiUserVo param = RvwIgiUserVo.builder()
			.dmndPlanSn(dmndPlanSn)
			.rvwRqstSn(rvwRqstSn)
			.rvwCycl(rvwCycl)
			.dataSn(dataSn)
			.sbjctSn(sbjctSn)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(RvwIgiUserVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwIgiUserVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(RvwIgiUserVo vo) {
		return delete(namespace + "delete", vo);
	}
}
