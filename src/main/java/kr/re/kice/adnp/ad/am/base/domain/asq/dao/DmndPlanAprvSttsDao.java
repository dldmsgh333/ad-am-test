package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanAprvSttsVo;

@Repository("dmndPlanAprvSttsDao")
public class DmndPlanAprvSttsDao extends EgovAbstractMapper {

	private static final String namespace = "dmndPlanAprvStts.";

	/**
	 * 출제계획승인현황 상세
	 * @param aprvGroupNo
	 * @return
	 */
	public DmndPlanAprvSttsVo selectById(int aprvGroupNo) {
		return selectOne(namespace + "selectById", aprvGroupNo);
	}

	/**
	 * 출제계획승인현황 목록
	 * @param dmndPlanSn
	 * @return
	 */
	public List<DmndPlanAprvSttsVo> selectListByDmndPlanSn(int dmndPlanSn) {
		return selectList(namespace + "selectListByDmndPlanSn", dmndPlanSn);
	}

	public int insert(DmndPlanAprvSttsVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(DmndPlanAprvSttsVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(int aprvGroupNo) {
		return delete(namespace + "delete", aprvGroupNo);
	}

}
