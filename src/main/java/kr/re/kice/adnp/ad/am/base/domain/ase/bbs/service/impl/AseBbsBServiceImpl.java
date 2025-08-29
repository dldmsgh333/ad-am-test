package kr.re.kice.adnp.ad.am.base.domain.ase.bbs.service.impl;

import java.util.Objects;

import org.egovframe.rte.fdl.cmmn.EgovAbstractServiceImpl;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import kr.re.kice.adnp.ad.am.base.domain.ase.bbs.dao.AseBbsBDao;
import kr.re.kice.adnp.ad.am.base.domain.ase.bbs.service.AseBbsBService;
import kr.re.kice.adnp.ad.am.base.domain.ase.bbs.vo.AseBbsBVo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Primary
public class AseBbsBServiceImpl extends EgovAbstractServiceImpl implements AseBbsBService {
	private final AseBbsBDao aseBbsDao;

	/**
	 * 게시글 조회
	 */
	@Override
	@Transactional(readOnly = true)
	public AseBbsBVo getById(Integer bbsSn) {
		return aseBbsDao.findById(bbsSn);
	}

	/**
	 * 게시글 등록
	 */
	@Override
	@Transactional
	public int create(AseBbsBVo vo) {
		Objects.requireNonNull(vo, "AseBbsVo must not be null");
		return aseBbsDao.insert(vo);
	}

	/**
	 * 게시글 수정
	 */
	@Override
	@Transactional
	public int update(AseBbsBVo vo) {
		Objects.requireNonNull(vo, "AseBbsVo must not be null");
		return aseBbsDao.update(vo);
	}

	/**
	 * 게시글 삭제
	 */
	@Override
	@Transactional
	public int delete(Integer bbsSn) {
		Objects.requireNonNull(bbsSn, "bbsSn must not be null");
		return aseBbsDao.delete(bbsSn);
	}
}
