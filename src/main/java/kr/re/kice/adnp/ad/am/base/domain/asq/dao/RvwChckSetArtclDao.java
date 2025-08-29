package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.RvwChckSetArtclVo;

@Repository("rvwChckSetArtclDao")
public class RvwChckSetArtclDao extends EgovAbstractMapper {
	private final String namespace = "rvwChckSetArtcl.";

	public RvwChckSetArtclVo findById(String rvwChckSetId, Integer seq) {
		RvwChckSetArtclVo param = RvwChckSetArtclVo.builder()
			.rvwChckSetId(rvwChckSetId)
			.seq(seq)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(RvwChckSetArtclVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwChckSetArtclVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(RvwChckSetArtclVo vo) {
		return delete(namespace + "delete", vo);
	}
}
