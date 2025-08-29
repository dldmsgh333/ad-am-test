package kr.re.kice.adnp.ad.am.api.examplan.service;

import com.github.pagehelper.PageInfo;

import kr.re.kice.adnp.ad.am.comm.CHashMap;

public interface ExamPlanService {

	/**
	 * 출제계획 목록
	 * @param param
	 * @return
	 */
	public PageInfo<CHashMap> list(CHashMap param);

	/**
	 * 출제계획 조회
	 * @param param
	 * @return
	 */
	public CHashMap get(CHashMap param);

	/**
	 * 출제계획 등록
	 * @param param
	 * @return
	 */
	public CHashMap create(CHashMap param);

	/**
	 * 출제계획 수정
	 * @param param
	 * @return
	 */
	public CHashMap mod(CHashMap param);

	/**
	 * 출제계획 삭제
	 * @param param
	 * @return
	 */
	public CHashMap remove(CHashMap param);

}
