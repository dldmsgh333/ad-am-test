package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanFwkStngVo;

@Repository("dmndPlanFwkStngDao")
public class DmndPlanFwkStngDao extends EgovAbstractMapper {

	private static final String namespace = "dmndPlanFwkStng.";

	/** 복합키 조회 */
	public DmndPlanFwkStngVo selectByPk(DmndPlanFwkStngVo key) {
		return selectOne(namespace + "selectByPk", key);
	}

	/** 계획아이디 기준 목록 */
	public List<DmndPlanFwkStngVo> selectListByPlanId(String dmndPlanId) {
		return selectList(namespace + "selectListByPlanId", dmndPlanId);
	}

	/** 등록 */
	public int insert(DmndPlanFwkStngVo vo) {
		return insert(namespace + "insert", vo);
	}

	/** 배치등록 */
	public int batchInsert(List<DmndPlanFwkStngVo> list) {
		return insert(namespace + "batchInsert", list);
	}

	/** 수정 */
	public int update(DmndPlanFwkStngVo vo) {
		return update(namespace + "update", vo);
	}

	/** 복합키 삭제 */
	public int deleteByPk(DmndPlanFwkStngVo key) {
		return delete(namespace + "deleteByPk", key);
	}

	/** 계획아이디 기준 일괄 삭제 */
	public int deleteByPlanId(String dmndPlanId) {
		return delete(namespace + "deleteByPlanId", dmndPlanId);
	}
}
