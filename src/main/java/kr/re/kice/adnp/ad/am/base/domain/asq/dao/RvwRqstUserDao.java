package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.RvwRqstUserVo;

@Repository("rvwRqstUserDao")
public class RvwRqstUserDao extends EgovAbstractMapper {
	private final String namespace = "rvwRqstUser.";

	public RvwRqstUserVo findById(Integer rvwRqstSn, Integer userSn) {
		RvwRqstUserVo param = RvwRqstUserVo.builder()
			.rvwRqstSn(rvwRqstSn)
			.userSn(userSn)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(RvwRqstUserVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwRqstUserVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(RvwRqstUserVo vo) {
		return delete(namespace + "delete", vo);
	}
}
