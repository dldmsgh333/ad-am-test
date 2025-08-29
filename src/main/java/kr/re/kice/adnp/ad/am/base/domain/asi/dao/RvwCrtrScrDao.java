package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.RvwCrtrScrVo;

@Repository("rvwCrtrScrDao")
public class RvwCrtrScrDao extends EgovAbstractMapper {
	private final String namespace = "rvwCrtrScr.";

	public RvwCrtrScrVo findById(Integer rvwCrtrScrSn) {
		return selectOne(namespace + "selectById", rvwCrtrScrSn);
	}

	public int insert(RvwCrtrScrVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(RvwCrtrScrVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer rvwCrtrScrSn) {
		return delete(namespace + "delete", rvwCrtrScrSn);
	}
}
