package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.RvwRqstVo;

@Repository("rvwRqstDao")
public class RvwRqstDao extends EgovAbstractMapper {
	private final String namespace = "rvwRqst.";

	public RvwRqstVo findById(Integer rvwRqstSn, Integer dmndPlanSn, Integer dmndRqstSn, Integer rvwCycl) {
		RvwRqstVo param = RvwRqstVo.builder()
			.rvwRqstSn(rvwRqstSn)
			.dmndPlanSn(dmndPlanSn)
			.dmndRqstSn(dmndRqstSn)
			.rvwCycl(rvwCycl)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(RvwRqstVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwRqstVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(RvwRqstVo vo) {
		return delete(namespace + "delete", vo);
	}
}
