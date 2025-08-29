package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanUserDataVo;

@Repository("dmndPlanUserDataDao")
public class DmndPlanUserDataDao extends EgovAbstractMapper {
	private final String namespace = "dmndPlanUserData.";

	public DmndPlanUserDataVo findById(Integer dmndRgstSn, Integer dataSn) {
		DmndPlanUserDataVo param = DmndPlanUserDataVo.builder()
			.dmndRgstSn(dmndRgstSn)
			.dataSn(dataSn)
			.build();
		return selectOne(namespace + "selectById", param);

	}

	public int insert(DmndPlanUserDataVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(DmndPlanUserDataVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(DmndPlanUserDataVo vo) {
		return delete(namespace + "delete", vo);
	}
}
