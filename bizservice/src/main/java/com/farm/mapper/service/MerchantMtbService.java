package com.farm.mapper.service;

import java.util.List;

import com.farm.common.constants.CommonContants;
import com.farm.mapper.vo.MerchantVO;

public interface MerchantMtbService extends CommonContants {

	public List<MerchantVO> findAll();

	public MerchantVO findByUId(String uid);

	public MerchantVO findByMerchantId(String merchantId);

	public MerchantVO save(MerchantVO vo);

	public MerchantVO updateByUid(String merchantUid, MerchantVO vo);

	public void deleteByUid(String merchantUid);

	public List<MerchantVO> findAllByPackageUid(String packageUid);

	public MerchantVO updateMerchantAndPackageMapping(String merchantUid, List<String> packages);

}
