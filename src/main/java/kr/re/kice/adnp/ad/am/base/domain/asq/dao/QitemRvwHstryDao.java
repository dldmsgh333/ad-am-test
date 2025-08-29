package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.QitemRvwHstryVo;

@Repository("qitemRvwHstryDao")
public class QitemRvwHstryDao extends EgovAbstractMapper {
	private final String namespace = "qitemRvwHstry.";

	public QitemRvwHstryVo findById(Integer qitemRvwHstrySn) {
		return selectOne(namespace + "selectById", qitemRvwHstrySn);
	}

	public int insert(QitemRvwHstryVo vo) {
		return insert(namespace + "insert", vo);
	}

	public int update(QitemRvwHstryVo vo) {
		return update(namespace + "update", vo);
	}

	public int delete(Integer qitemRvwHstrySn) {
		return delete(namespace + "delete", qitemRvwHstrySn);
	}
}
