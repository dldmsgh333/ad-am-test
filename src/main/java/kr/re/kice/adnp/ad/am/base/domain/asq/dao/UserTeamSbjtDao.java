package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.UserTeamSbjtVo;

@Repository("userTeamSbjtDao")
public class UserTeamSbjtDao extends EgovAbstractMapper {
	private final String namespace = "userTeamSbjt.";

	public UserTeamSbjtVo findById(Integer userTeamSn, Integer sbjctCd) {
		UserTeamSbjtVo param = UserTeamSbjtVo.builder()
			.userTeamSn(userTeamSn)
			.sbjctCd(sbjctCd)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(UserTeamSbjtVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(UserTeamSbjtVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(UserTeamSbjtVo vo) {
		return delete(namespace + "delete", vo);
	}
}
