// TsppRvwCrtrIndivQitemInfoDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.TsppRvwCrtrIndivQitemInfoVo;

@Repository("tsppRvwCrtrIndivQitemInfoDao")
public class TsppRvwCrtrIndivQitemInfoDao extends EgovAbstractMapper {
	private final String namespace = "tsppRvwCrtrIndivQitemInfo.";

	public TsppRvwCrtrIndivQitemInfoVo findById(
		Integer tsppDmndRqstSn,
		Integer rvwCrtrSn,
		Integer tsppSn,
		Integer sbjctCd,
		Integer qitemNo) {
		TsppRvwCrtrIndivQitemInfoVo param = TsppRvwCrtrIndivQitemInfoVo.builder()
			.tsppDmndRqstSn(tsppDmndRqstSn)
			.rvwCrtrSn(rvwCrtrSn)
			.tsppSn(tsppSn)
			.sbjctCd(sbjctCd)
			.qitemNo(qitemNo)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(TsppRvwCrtrIndivQitemInfoVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(TsppRvwCrtrIndivQitemInfoVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(TsppRvwCrtrIndivQitemInfoVo vo) {
		return delete(namespace + "delete", vo);
	}
}
