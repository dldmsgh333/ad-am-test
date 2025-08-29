// TsppRvwCrtrScyrDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.TsppRvwCrtrScyrVo;

@Repository("tsppRvwCrtrScyrDao")
public class TsppRvwCrtrScyrDao extends EgovAbstractMapper {
	private final String namespace = "tsppRvwCrtrScyr.";

	public TsppRvwCrtrScyrVo findById(Integer rvwCrtrScyrSn, Integer rvwCrtrSn, Integer scyrSeCd) {
		TsppRvwCrtrScyrVo param = TsppRvwCrtrScyrVo.builder()
			.rvwCrtrScyrSn(rvwCrtrScyrSn)
			.rvwCrtrSn(rvwCrtrSn)
			.scyrSeCd(scyrSeCd)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(TsppRvwCrtrScyrVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(TsppRvwCrtrScyrVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(TsppRvwCrtrScyrVo vo) {
		return delete(namespace + "delete", vo);
	}
}
