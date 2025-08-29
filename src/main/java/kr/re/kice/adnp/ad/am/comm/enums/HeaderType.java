package kr.re.kice.adnp.ad.am.comm.enums;

import lombok.Getter;

@Getter
public enum HeaderType {
	ACCESS_TOKEN("X-Access-Token"),
	REFRESH_TOKEN("X-Refresh-Token"),
	TENANT_ID("X-Tenant-Id");

	private String name;

	HeaderType(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

}
