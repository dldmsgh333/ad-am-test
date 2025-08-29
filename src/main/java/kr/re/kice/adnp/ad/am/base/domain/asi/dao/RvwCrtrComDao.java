// RvwCrtrComDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.RvwCrtrComVo;

@Repository("rvwCrtrComDao")
public class RvwCrtrComDao extends EgovAbstractMapper {
	private final String namespace = "rvwCrtrCom.";

	public RvwCrtrComVo findById(Integer rvwCrtrComSn) {
		return selectOne(namespace + "selectById", rvwCrtrComSn);
	}

	public int insert(RvwCrtrComVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwCrtrComVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer rvwCrtrComSn) {
		return delete(namespace + "delete", rvwCrtrComSn);
	}
}
