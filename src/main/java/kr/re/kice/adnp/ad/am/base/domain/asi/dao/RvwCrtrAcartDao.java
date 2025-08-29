// RvwCrtrAcartDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.RvwCrtrAcartVo;

@Repository("rvwCrtrAcartDao")
public class RvwCrtrAcartDao extends EgovAbstractMapper {
	private final String namespace = "rvwCrtrAcart.";

	public RvwCrtrAcartVo findById(Integer rvwCrtrAcartSn) {
		return selectOne(namespace + "selectById", rvwCrtrAcartSn);
	}

	public int insert(RvwCrtrAcartVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwCrtrAcartVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer rvwCrtrAcartSn) {
		return delete(namespace + "delete", rvwCrtrAcartSn);
	}
}
