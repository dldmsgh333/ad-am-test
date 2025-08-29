package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.QitemChckSetVo;

@Repository("qitemChckSetDao")
public class QitemChckSetDao extends EgovAbstractMapper {
	private final String namespace = "qitemChckSet.";

	public QitemChckSetVo findById(Integer qitemRvwHstrySn) {
		return selectOne(namespace + "selectById", qitemRvwHstrySn);
	}

	public int insert(QitemChckSetVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(QitemChckSetVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer qitemRvwHstrySn) {
		return delete(namespace + "delete", qitemRvwHstrySn);
	}
}
