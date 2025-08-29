// TsppDmndRqstDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.TsppDmndRqstVo;

@Repository("tsppDmndRqstDao")
public class TsppDmndRqstDao extends EgovAbstractMapper {
	private final String namespace = "tsppDmndRqst.";

	public TsppDmndRqstVo findById(Integer tsppDmndRqstSn) {
		return selectOne(namespace + "selectById", tsppDmndRqstSn);
	}

	public int insert(TsppDmndRqstVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(TsppDmndRqstVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer tsppDmndRqstSn) {
		return delete(namespace + "delete", tsppDmndRqstSn);
	}
}
