package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.TsppRvwSttsVo;

@Repository("tsppRvwSttsDao")
public class TsppRvwSttsDao extends EgovAbstractMapper {
	private final String namespace = "tsppRvwStts";

	public TsppRvwSttsVo findById(Integer id) {
		return selectOne(namespace + ".selectById", id);
	}

	public int insert(TsppRvwSttsVo vo) {
		return insert(namespace + ".insert", vo);
	}

	public int update(TsppRvwSttsVo vo) {
		return update(namespace + ".update", vo);
	}

	public int delete(Integer id) {
		return delete(namespace + ".delete", id);
	}
}
