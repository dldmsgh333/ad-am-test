// RvwCrtrCpstAcartDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.RvwCrtrCpstAcartVo;

@Repository("rvwCrtrCpstAcartDao")
public class RvwCrtrCpstAcartDao extends EgovAbstractMapper {
	private final String namespace = "rvwCrtrCpstAcart.";

	public RvwCrtrCpstAcartVo findById(Integer cpstAcartSn) {
		return selectOne(namespace + "selectById", cpstAcartSn);
	}

	public int insert(RvwCrtrCpstAcartVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwCrtrCpstAcartVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer cpstAcartSn) {
		return delete(namespace + "delete", cpstAcartSn);
	}
}
