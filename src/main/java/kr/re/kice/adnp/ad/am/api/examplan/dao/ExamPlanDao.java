package kr.re.kice.adnp.ad.am.api.examplan.dao;

import java.util.List;

import org.egovframe.rte.psl.dataaccess.EgovAbstractMapper;
import org.springframework.stereotype.Repository;

import kr.re.kice.adnp.ad.am.comm.CHashMap;

@Repository("examPlanDao")
public class ExamPlanDao extends EgovAbstractMapper {

	private final String nameSpace = "api.examPlan.";

	public List<CHashMap> list(CHashMap param) {
		return selectList(nameSpace + "list", param);
	}
}
