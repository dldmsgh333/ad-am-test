// RvwCrtrChcAcartDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.RvwCrtrChcAcartVo;

@Repository("rvwCrtrChcAcartDao")
public class RvwCrtrChcAcartDao extends EgovAbstractMapper {
	private final String namespace = "rvwCrtrChcAcart.";

	public RvwCrtrChcAcartVo findById(Integer chcAcartSn) {
		return selectOne(namespace + "selectById", chcAcartSn);
	}

	public int insert(RvwCrtrChcAcartVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwCrtrChcAcartVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer chcAcartSn) {
		return delete(namespace + "delete", chcAcartSn);
	}
}
