package kr.re.kice.adnp.ad.am.base.domain.ase.bbs.dao;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.base.domain.ase.bbs.vo.AseBbsBVo;

@Repository("aseBbsBDao")
public class AseBbsBDao extends EgovAbstractMapper {
	String nameSpace = "aseBbsB.";

	public AseBbsBVo findById(Integer bbsSn) {
		return selectOne(nameSpace + "selectById", bbsSn);
	}

	public int insert(AseBbsBVo vo) {
		return insert(nameSpace + "insert", vo);
	}

	public int update(AseBbsBVo vo) {
		return update(nameSpace + "update", vo);
	}

	public int delete(Integer bbsSn) {
		return delete(nameSpace + "delete", bbsSn);
	}
}
