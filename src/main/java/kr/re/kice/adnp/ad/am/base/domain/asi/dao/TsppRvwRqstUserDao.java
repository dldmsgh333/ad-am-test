// src/main/java/kr/re/kice/adnp/base/domain/asi/tsppRvwRqstUser/dao/TsppRvwRqstUserDao.java
package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.TsppRvwRqstUserVo;

@Repository("tsppRvwRqstUserDao")
public class TsppRvwRqstUserDao extends EgovAbstractMapper {
	private final String namespace = "tsppRvwRqstUser";

	public TsppRvwRqstUserVo findById(Integer id) {
		return selectOne(namespace + ".selectById", id);
	}

	public int insert(TsppRvwRqstUserVo vo) {
		return insert(namespace + ".insert", vo);
	}

	public int update(TsppRvwRqstUserVo vo) {
		return update(namespace + ".update", vo);
	}

	public int delete(Integer id) {
		return delete(namespace + ".delete", id);
	}
}
