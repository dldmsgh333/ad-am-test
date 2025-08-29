package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanSlctnMngVo;

@Repository("dmndPlanSlctnMngDao")
public class DmndPlanSlctnMngDao extends EgovAbstractMapper {
	private final String namespace = "dmndPlanSlctnMng.";

	public DmndPlanSlctnMngVo findById(Integer dmndPlanSlctnMbcmtId) {
		return selectOne(namespace + "selectById", dmndPlanSlctnMbcmtId);
	}

	public int insert(DmndPlanSlctnMngVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(DmndPlanSlctnMngVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer dmndPlanSlctnMbcmtId) {
		return delete(namespace + "delete", dmndPlanSlctnMbcmtId);
	}
}
