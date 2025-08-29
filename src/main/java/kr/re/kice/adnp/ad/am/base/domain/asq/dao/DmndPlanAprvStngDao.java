package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanAprvStngVo;

@Repository("dmndPlanAprvStngDao")
public class DmndPlanAprvStngDao extends EgovAbstractMapper {

	private static final String namespace = "dmndPlanAprvStng.";

	/** 복합키 조회 */
	public DmndPlanAprvStngVo selectByPk(DmndPlanAprvStngVo key) {
		return selectOne(namespace + "selectByPk", key);
	}

	/** 계획아이디 기준 목록 */
	public List<DmndPlanAprvStngVo> selectListByPlanId(String dmndPlanId) {
		return selectList(namespace + "selectListByPlanId", dmndPlanId);
	}

	/** 등록 */
	public int insert(DmndPlanAprvStngVo vo) {
		return insert(namespace + "insert", vo);
	}

	/** 배치등록 */
	public int batchInsert(List<DmndPlanAprvStngVo> list) {
		return insert(namespace + "batchInsert", list);
	}

	/** 수정 */
	public int update(DmndPlanAprvStngVo vo) {
		return update(namespace + "update", vo);
	}

	/** 복합키 삭제 */
	public int deleteByPk(DmndPlanAprvStngVo key) {
		return delete(namespace + "deleteByPk", key);
	}

	/** 계획아이디 기준 일괄 삭제 */
	public int deleteByPlanId(String dmndPlanId) {
		return delete(namespace + "deleteByPlanId", dmndPlanId);
	}
}
