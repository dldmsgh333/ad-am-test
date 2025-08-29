package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.RvwChckArtclVo;

@Repository("rvwChckArtclDao")
public class RvwChckArtclDao extends EgovAbstractMapper {
	private final String namespace = "rvwChckArtcl.";

	public RvwChckArtclVo findById(String rvwChckArtclId) {
		return selectOne(namespace + "selectById", rvwChckArtclId);
	}

	public int insert(RvwChckArtclVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwChckArtclVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(String rvwChckArtclId) {
		return delete(namespace + "delete", rvwChckArtclId);
	}
}
