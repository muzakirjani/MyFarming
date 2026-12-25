package com.farm.mapper.service;

import java.util.List;

import com.farm.mapper.vo.FooterLinkVO;

public interface FooterLinkMtbService {

	public List<FooterLinkVO> findAll();

	public FooterLinkVO findByUId(String uid);
	
	public FooterLinkVO findByMenuId(String subMenuId);

	public FooterLinkVO save(FooterLinkVO mtb);

	public FooterLinkVO updateByUid(String FooterLinkUid, FooterLinkVO vo);

	public void deleteByUid(String FooterLinkUid);
	
}
