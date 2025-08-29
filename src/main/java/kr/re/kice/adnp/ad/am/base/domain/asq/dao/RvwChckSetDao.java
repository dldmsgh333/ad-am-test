package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.RvwChckSetVo;

@Repository("rvwChckSetDao")
public class RvwChckSetDao extends EgovAbstractMapper {
	private final String namespace = "rvwChckSet.";

	public RvwChckSetVo findById(String rvwChckSetId) {
		return selectOne(namespace + "selectById", rvwChckSetId);
	}

	public int insert(RvwChckSetVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwChckSetVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(String rvwChckSetId) {
		return delete(namespace + "delete", rvwChckSetId);
	}
}
