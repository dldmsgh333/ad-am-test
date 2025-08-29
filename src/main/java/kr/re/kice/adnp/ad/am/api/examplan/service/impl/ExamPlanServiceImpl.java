package kr.re.kice.adnp.ad.am.api.examplan.service.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.github.pagehelper.PageInfo;

import kr.re.kice.adnp.ad.am.api.examplan.dao.ExamPlanDao;
import kr.re.kice.adnp.ad.am.api.examplan.service.ExamPlanService;
import kr.re.kice.adnp.ad.am.base.domain.asq.dao.DmndPlanAprvStngDao;
import kr.re.kice.adnp.ad.am.base.domain.asq.dao.DmndPlanDao;
import kr.re.kice.adnp.ad.am.base.domain.asq.dao.DmndPlanFwkStngDao;
import kr.re.kice.adnp.ad.am.base.domain.asq.dao.DmndPlanOgnzDao;
import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanAprvStngVo;
import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanFwkStngVo;
import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanOgnzVo;
import kr.re.kice.adnp.ad.am.base.domain.asq.vo.DmndPlanVo;
import kr.re.kice.adnp.ad.am.comm.CHashMap;
import kr.re.kice.adnp.ad.am.comm.util.BaseUtil;
import kr.re.kice.adnp.ad.am.comm.util.MapVoConverter;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Primary
public class ExamPlanServiceImpl extends EgovAbstractServiceImpl implements ExamPlanService {

	private final ExamPlanDao examPlanDao;

	private final DmndPlanDao dmndPlanDao;

	private final DmndPlanOgnzDao dmndPlanOgnzDao;

	private final DmndPlanFwkStngDao dmndPlanFwkStngDao;

	private final DmndPlanAprvStngDao dmndPlanAprvStngDao;

	/**
	 * 출제계획 목록
	 * @param param
	 * @return
	 */
	@Override
	@Transactional(readOnly = true)
	public PageInfo<CHashMap> list(CHashMap param) {
		//pagingInfo 가져오기
		BaseUtil.setPageHelper("pageinfo", param);
		PageInfo<CHashMap> pageInfo = new PageInfo<CHashMap>(examPlanDao.list(param));

		return pageInfo;
	}

	/**
	 * 출제계획 조회
	 * @param param
	 * @return
	 */
	@Override
	@Transactional(readOnly = true)
	public CHashMap get(CHashMap param) {
		final String dmndPlanId = param.getString("dmndPlanId");
		if (dmndPlanId == null || dmndPlanId.isBlank()) {
			throw new IllegalArgumentException("dmndPlanId는 필수입니다.");
		}

		// 1) 마스터 조회
		Map<String, Object> map = MapVoConverter.convert(
			dmndPlanDao.findById(dmndPlanId));

		// 2) 조직상세 조회
		List<Map<String, Object>> dmndPlanOgnzList = dmndPlanOgnzDao.selectListByPlanId(dmndPlanId)
			.stream()
			.map(MapVoConverter::convert)
			.collect(Collectors.toList());
		map.put("dmndPlanOgnzList", dmndPlanOgnzList);

		// 3) 기능설정 조회
		List<Map<String, Object>> dmndPlanFwkStngList = dmndPlanFwkStngDao.selectListByPlanId(dmndPlanId)
			.stream()
			.map(MapVoConverter::convert)
			.collect(Collectors.toList());
		map.put("dmndPlanFwkStngList", dmndPlanFwkStngList);

		// 4) 승인설정 조회
		List<Map<String, Object>> dmndPlanAprvStngList = dmndPlanAprvStngDao.selectListByPlanId(dmndPlanId)
			.stream()
			.map(MapVoConverter::convert)
			.collect(Collectors.toList());
		map.put("dmndPlanAprvStngList", dmndPlanAprvStngList);

		// 5) 결과 반환
		return new CHashMap(map);
	}

	/**
	 * 출제계획 등록
	 * @param param
	 * @return
	 */
	@Override
	@Transactional
	public CHashMap create(CHashMap param) {
		CHashMap result = new CHashMap();

		// 1) 마스터 등록
		DmndPlanVo master = MapVoConverter.convert(param, DmndPlanVo.class);
		dmndPlanDao.insert(master);
		final String dmndPlanId = master.getDmndPlanId();
		if (dmndPlanId == null || dmndPlanId.isBlank()) {
			throw new IllegalStateException("요청계획아이디(dmndPlanId) 생성에 실패했습니다.");
		}

		// 2) 필수 리스트: 조직상세
		List<LinkedHashMap<String, Object>> dmndPlanOgnzList = param.getList("dmndPlanOgnzList");
		if (dmndPlanOgnzList == null || dmndPlanOgnzList.isEmpty()) {
			throw new IllegalArgumentException("dmndPlanOgnzList는 반드시 포함되어야 합니다.");
		}
		List<DmndPlanOgnzVo> ognzVoList = dmndPlanOgnzList.stream()
			.map(data -> {
				data.put("dmndPlanId", dmndPlanId);
				return MapVoConverter.convert(data, DmndPlanOgnzVo.class);
			})
			.collect(Collectors.toList());
		dmndPlanOgnzDao.batchInsert(ognzVoList);

		// 3) 필수 리스트: 기능설정상세
		List<LinkedHashMap<String, Object>> dmndPlanFwkStngList = param.getList("dmndPlanFwkStngList");
		if (dmndPlanFwkStngList == null || dmndPlanFwkStngList.isEmpty()) {
			throw new IllegalArgumentException("dmndPlanFwkStngList는 반드시 포함되어야 합니다.");
		}
		List<DmndPlanFwkStngVo> fwkStngVoList = dmndPlanFwkStngList.stream()
			.map(data -> {
				data.put("dmndPlanId", dmndPlanId);
				return MapVoConverter.convert(data, DmndPlanFwkStngVo.class);
			})
			.collect(Collectors.toList());
		dmndPlanFwkStngDao.batchInsert(fwkStngVoList);

		// 4) 선택 리스트: 승인설정(없거나 빈 경우 스킵)
		List<LinkedHashMap<String, Object>> dmndPlanAprvStngList = param.getList("dmndPlanAprvStngList");
		if (dmndPlanAprvStngList != null && !dmndPlanAprvStngList.isEmpty()) {
			List<DmndPlanAprvStngVo> aprvVoList = dmndPlanAprvStngList.stream()
				.map(data -> {
					data.put("dmndPlanId", dmndPlanId);
					return MapVoConverter.convert(data, DmndPlanAprvStngVo.class);
				})
				.collect(Collectors.toList());
			dmndPlanAprvStngDao.batchInsert(aprvVoList);
		}

		// 5) 결과
		result.put("dmndPlanId", dmndPlanId);
		result.put("insertedOgnzCount", ognzVoList.size());
		result.put("insertedFwkStngCount", fwkStngVoList.size());
		result.put("insertedAprvStngCount",
			dmndPlanAprvStngList == null ? 0 : dmndPlanAprvStngList.size());
		return result;
	}

	/**
	 * 출제계획 수정
	 * @param param
	 * @return
	 */
	@Override
	@Transactional
	public CHashMap mod(CHashMap param) {
		CHashMap result = new CHashMap();

		// 0) 식별자 점검
		String dmndPlanIdFromParam = param.getString("dmndPlanId");
		if (dmndPlanIdFromParam == null || dmndPlanIdFromParam.isBlank()) {
			throw new IllegalArgumentException("dmndPlanId는 수정 시 필수입니다.");
		}

		// 1) 마스터 수정
		DmndPlanVo master = MapVoConverter.convert(param, DmndPlanVo.class);
		// 방어적으로 dmndPlanId 보정
		master.setDmndPlanId(dmndPlanIdFromParam);

		int updated = dmndPlanDao.update(master);
		if (updated != 1) {
			throw new IllegalStateException("요청계획 마스터 수정에 실패했습니다. (dmndPlanId=" + dmndPlanIdFromParam + ")");
		}

		// 2) 조직상세: 필수 → 전체삭제 후 재삽입
		List<LinkedHashMap<String, Object>> dmndPlanOgnzList = param.getList("dmndPlanOgnzList");
		if (dmndPlanOgnzList == null || dmndPlanOgnzList.isEmpty()) {
			throw new IllegalArgumentException("dmndPlanOgnzList는 반드시 포함되어야 합니다.");
		}
		// 2-1) delete-all by dmndPlanId
		int deletedOgnz = dmndPlanOgnzDao.deleteByPlanId(dmndPlanIdFromParam);

		// 2-2) insert-all
		List<DmndPlanOgnzVo> ognzVoList = dmndPlanOgnzList.stream()
			.map(row -> {
				row.put("dmndPlanId", dmndPlanIdFromParam);
				return MapVoConverter.convert(row, DmndPlanOgnzVo.class);
			})
			.collect(Collectors.toList());
		dmndPlanOgnzDao.batchInsert(ognzVoList);

		// 3) 기능설정상세: 필수 → 전체삭제 후 재삽입
		List<LinkedHashMap<String, Object>> dmndPlanFwkStngList = param.getList("dmndPlanFwkStngList");
		if (dmndPlanFwkStngList == null || dmndPlanFwkStngList.isEmpty()) {
			throw new IllegalArgumentException("dmndPlanFwkStngList는 반드시 포함되어야 합니다.");
		}
		// 3-1) delete-all by dmndPlanId
		int deletedFwk = dmndPlanFwkStngDao.deleteByPlanId(dmndPlanIdFromParam);

		// 3-2) insert-all
		List<DmndPlanFwkStngVo> fwkStngVoList = dmndPlanFwkStngList.stream()
			.map(row -> {
				row.put("dmndPlanId", dmndPlanIdFromParam);
				return MapVoConverter.convert(row, DmndPlanFwkStngVo.class);
			})
			.collect(Collectors.toList());
		dmndPlanFwkStngDao.batchInsert(fwkStngVoList);

		// 4) 승인설정(선택): 목록 유무와 무관하게 전체삭제 후,
		//    목록이 있으면 재삽입, 없으면 스킵
		List<LinkedHashMap<String, Object>> dmndPlanAprvStngList = param.getList("dmndPlanAprvStngList");
		int deletedAprv = dmndPlanAprvStngDao.deleteByPlanId(dmndPlanIdFromParam);

		int insertedAprv = 0;
		if (dmndPlanAprvStngList != null && !dmndPlanAprvStngList.isEmpty()) {
			List<DmndPlanAprvStngVo> aprvVoList = dmndPlanAprvStngList.stream()
				.map(row -> {
					row.put("dmndPlanId", dmndPlanIdFromParam);
					return MapVoConverter.convert(row, DmndPlanAprvStngVo.class);
				})
				.collect(Collectors.toList());
			dmndPlanAprvStngDao.batchInsert(aprvVoList);
			insertedAprv = aprvVoList.size();
		}

		// 5) 결과 반환
		result.put("dmndPlanId", dmndPlanIdFromParam);
		result.put("updatedMaster", updated);

		result.put("deletedOgnzCount", deletedOgnz);
		result.put("insertedOgnzCount", ognzVoList.size());

		result.put("deletedFwkStngCount", deletedFwk);
		result.put("insertedFwkStngCount", fwkStngVoList.size());

		result.put("deletedAprvStngCount", deletedAprv);
		result.put("insertedAprvStngCount", insertedAprv);

		return result;
	}

	/**
	 * 출제계획 삭제
	 * @param param
	 * @return
	 */
	public CHashMap remove(CHashMap param) {
		CHashMap result = new CHashMap();
		DmndPlanVo vo = new DmndPlanVo();
		vo.setDmndPlanId(param.getString("dmndPlanId"));
		vo.setDelYn("Y");
		dmndPlanDao.update(vo);
		return result;

	}

}
