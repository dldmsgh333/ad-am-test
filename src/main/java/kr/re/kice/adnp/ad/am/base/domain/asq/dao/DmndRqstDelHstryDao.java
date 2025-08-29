package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndRqstDelHstryVo;
import lombok.RequiredArgsConstructor;

@Repository("dmndRqstDelHstryDao")
@RequiredArgsConstructor
public class DmndRqstDelHstryDao extends EgovAbstractMapper {
	private final String nameSpace = "dmndRqstDelHstry.";

	public DmndRqstDelHstryVo findById(Integer id) {
		return selectOne(nameSpace + "selectById", id);
	}

	public int insert(DmndRqstDelHstryVo vo) {
		return insert(nameSpace + "insert", vo);
	}

	public int update(DmndRqstDelHstryVo vo) {
		return update(nameSpace + "update", vo);
	}

	public int delete(Integer id) {
		return delete(nameSpace + "delete", id);
	}
}
