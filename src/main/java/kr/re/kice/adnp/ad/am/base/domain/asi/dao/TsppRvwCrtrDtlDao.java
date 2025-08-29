package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.TsppRvwCrtrDtlVo;

@Repository("tsppRvwCrtrDtlDao")
public class TsppRvwCrtrDtlDao extends EgovAbstractMapper {
	private final String namespace = "tsppRvwCrtrDtl.";

	public TsppRvwCrtrDtlVo findById(Integer rvwCrtrSn, Integer tsppDmndRqstSn, Integer tsppSn) {
		TsppRvwCrtrDtlVo param = TsppRvwCrtrDtlVo.builder()
			.rvwCrtrSn(rvwCrtrSn)
			.tsppDmndRqstSn(tsppDmndRqstSn)
			.tsppSn(tsppSn)
			.build();
		return selectOne(namespace + "selectById", param);
	}

	public int insert(TsppRvwCrtrDtlVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(TsppRvwCrtrDtlVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(TsppRvwCrtrDtlVo vo) {
		return delete(namespace + "delete", vo);
	}
}
