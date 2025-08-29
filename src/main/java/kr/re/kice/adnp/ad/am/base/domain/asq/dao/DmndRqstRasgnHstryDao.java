package kr.re.kice.adnp.ad.am.base.domain.asq.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndRqstRasgnHstryVo;

@Repository("dmndRqstRasgnHstryDao")
public class DmndRqstRasgnHstryDao extends EgovAbstractMapper {
	private final String namespace = "dmndRqstRasgnHstry.";

	// 단일 조회
	public DmndRqstRasgnHstryVo findById(Integer dmndRqstRasgnHstry) {
		return selectOne(namespace + "selectById", dmndRqstRasgnHstry);
	}

	// 등록
	public int insert(DmndRqstRasgnHstryVo vo) {
		return insert(namespace + "insert", vo);
	}

	// 수정
	public int update(DmndRqstRasgnHstryVo vo) {
		return update(namespace + "update", vo);
	}

	// 삭제
	public int delete(Integer dmndRqstRasgnHstry) {
		return delete(namespace + "delete", dmndRqstRasgnHstry);
	}
}
