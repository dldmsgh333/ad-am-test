package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanUserVo;

@Repository("dmndPlanUserDao")
public class DmndPlanUserDao extends EgovAbstractMapper {
	private final String namespace = "dmndPlanUser.";

	public DmndPlanUserVo findById(Integer dmndPlanUserSn) {
		return selectOne(namespace + "selectById", dmndPlanUserSn);
	}

	public int insert(DmndPlanUserVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(DmndPlanUserVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer dmndPlanUserSn) {
		return delete(namespace + "delete", dmndPlanUserSn);
	}
}
