package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndRqstVo;
import lombok.RequiredArgsConstructor;

@Repository("dmndRqstDao")
@RequiredArgsConstructor
public class DmndRqstDao extends EgovAbstractMapper {
	private final String nameSpace = "dmndRqst.";

	public DmndRqstVo findById(Integer dmndRqstSn) {
		return selectOne(nameSpace + "selectById", dmndRqstSn);
	}

	public int insert(DmndRqstVo vo) {
		return insert(nameSpace + "insert", vo);
	}

	public int update(DmndRqstVo vo) {
		return update(nameSpace + "update", vo);
	}

	public int delete(Integer dmndRqstSn) {
		return delete(nameSpace + "delete", dmndRqstSn);
	}
}
