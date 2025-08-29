package kr.re.kice.adnp.ad.am.base.domain.ase.bbs.service;

import kr.re.kice.adnp.ad.am.base.domain.ase.bbs.vo.AseBbsBVo;

public interface AseBbsBService {

	/**
	 * 게시글 조회
	 */
	public AseBbsBVo getById(Integer bbsSn);

	/**
	 * 게시글 등록
	 */
	public int create(AseBbsBVo vo);

	/**
	 * 게시글 수정
	 */
	public int update(AseBbsBVo vo);

	/**
	 * 게시글 삭제
	 */
	public int delete(Integer bbsSn);

}
