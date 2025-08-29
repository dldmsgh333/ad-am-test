package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.UserTeamMberVo;

@Repository("userTeamMberDao")
public class UserTeamMberDao extends EgovAbstractMapper {
	private final String namespace = "userTeamMber.";

	public UserTeamMberVo findById(Integer userTeamSn, Integer userSn) {
		UserTeamMberVo param = UserTeamMberVo.builder()
			.userTeamSn(userTeamSn)
			.userSn(userSn)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(UserTeamMberVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(UserTeamMberVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(UserTeamMberVo vo) {
		return delete(namespace + "delete", vo);
	}
}
