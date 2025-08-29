// RvwCrtrLwrComDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.RvwCrtrLwrComVo;

@Repository("rvwCrtrLwrComDao")
public class RvwCrtrLwrComDao extends EgovAbstractMapper {
	private final String namespace = "rvwCrtrLwrCom.";

	public RvwCrtrLwrComVo findById(Integer rvwCrtrLwrComSn) {
		return selectOne(namespace + "selectById", rvwCrtrLwrComSn);
	}

	public int insert(RvwCrtrLwrComVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwCrtrLwrComVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer rvwCrtrLwrComSn) {
		return delete(namespace + "delete", rvwCrtrLwrComSn);
	}
}
