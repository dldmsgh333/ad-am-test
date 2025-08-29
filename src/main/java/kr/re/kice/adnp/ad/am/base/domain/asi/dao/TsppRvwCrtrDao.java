// TsppRvwCrtrDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.TsppRvwCrtrVo;

@Repository("tsppRvwCrtrDao")
public class TsppRvwCrtrDao extends EgovAbstractMapper {
	private final String namespace = "tsppRvwCrtr.";

	public TsppRvwCrtrVo findById(Integer rvwCrtrSn) {
		return selectOne(namespace + "selectById", rvwCrtrSn);
	}

	public int insert(TsppRvwCrtrVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(TsppRvwCrtrVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer rvwCrtrSn) {
		return delete(namespace + "delete", rvwCrtrSn);
	}
}
