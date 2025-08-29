package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanCoursVo;

@Repository("dmndPlanCoursDao")
public class DmndPlanCoursDao extends EgovAbstractMapper {

	private static final String namespace = "dmndPlanCours.";

	/**
	 * PK 조회
	 * PK(요청계획아이디, 학교급코드, 학년구분코드, 교과목구분코드)
	 */
	public DmndPlanCoursVo selectByPk(DmndPlanCoursVo key) {
		return selectOne(namespace + "selectByPk", key);
	}

	/**
	 * 요청계획 아이디로 목록 조회
	 */
	public List<DmndPlanCoursVo> selectListByPlanId(String dmndPlanId) {
		return selectList(namespace + "selectListByPlanId", dmndPlanId);
	}

	/**
	 * 전체 목록 조회
	 */
	public List<DmndPlanCoursVo> selectList(DmndPlanCoursVo cond) {
		return selectList(namespace + "selectList", cond);
	}

	/**
	 * 등록
	 */
	public int insert(DmndPlanCoursVo vo) {
		return insert(namespace + "insert", vo);
	}

	/**
	 * 수정
	 */
	public int update(DmndPlanCoursVo vo) {
		return update(namespace + "update", vo);
	}

	/**
	 * PK 삭제
	 */
	public int deleteByPk(DmndPlanCoursVo key) {
		return delete(namespace + "deleteByPk", key);
	}

	/**
	 * 특정 계획 하위 전부 삭제
	 */
	public int deleteByPlanId(String dmndPlanId) {
		return delete(namespace + "deleteByPlanId", dmndPlanId);
	}
}
