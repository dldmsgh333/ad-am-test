package kr.re.kice.adnp.ad.am.base.domain.asi.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asi.vo.TsppRvwRqstVo;

@Repository("tsppRvwRqstDao")
public class TsppRvwRqstDao extends EgovAbstractMapper {
	private final String namespace = "tsppRvwRqst";

	public TsppRvwRqstVo findById(Integer id) {
		return selectOne(namespace + ".selectById", id);
	}

	public int insert(TsppRvwRqstVo vo) {
		return insert(namespace + ".insert", vo);
	}

	public int update(TsppRvwRqstVo vo) {
		return update(namespace + ".update", vo);
	}

	public int delete(Integer id) {
		return delete(namespace + ".delete", id);
	}
}
