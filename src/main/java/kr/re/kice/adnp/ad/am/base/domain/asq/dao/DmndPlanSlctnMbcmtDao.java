package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanSlctnMbcmtVo;

@Repository("dmndPlanSlctnMbcmtDao")
public class DmndPlanSlctnMbcmtDao extends EgovAbstractMapper {
	private final String namespace = "dmndPlanSlctnMbcmt.";

	public DmndPlanSlctnMbcmtVo findById(Integer dmndPlanSlctnMbcmtId) {
		return selectOne(namespace + "selectById", dmndPlanSlctnMbcmtId);
	}

	public int insert(DmndPlanSlctnMbcmtVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(DmndPlanSlctnMbcmtVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer dmndPlanSlctnMbcmtId) {
		return delete(namespace + "delete", dmndPlanSlctnMbcmtId);
	}
}
