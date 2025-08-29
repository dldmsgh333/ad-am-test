// TsppRvwEvlIDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.TsppRvwEvlVo;

@Repository("tsppRvwEvIDao")
public class TsppRvwEvlDao extends EgovAbstractMapper {
	private final String namespace = "tsppRvwEvl.";

	public TsppRvwEvlVo findById(Integer tsppRvwSttsSn) {
		return selectOne(namespace + "selectById", tsppRvwSttsSn);
	}

	public int insert(TsppRvwEvlVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(TsppRvwEvlVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(TsppRvwEvlVo vo) {
		return delete(namespace + "delete", vo);
	}
}
