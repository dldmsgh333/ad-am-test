package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.UserTeamVo;

@Repository("userTeamDao")
public class UserTeamDao extends EgovAbstractMapper {
	private final String namespace = "userTeam.";

	public UserTeamVo findById(Integer userTeamSn) {
		return selectOne(namespace + "selectById", userTeamSn);
	}

	public int insert(UserTeamVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(UserTeamVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer userTeamSn) {
		return delete(namespace + "delete", userTeamSn);
	}
}
