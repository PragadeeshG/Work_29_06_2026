package com.test1;

public class KubePodsAuth {
	private Integer kubePodsConsoleId;
	private String kubePodsConsoleOwner;
	private boolean activeAccount;
	private Integer kubePodsConsoleTypeId;
	private String kubePodsConsoleType;
	private String kubePodsConsoleStatus;
	private Integer kubePodsConsoleDescription;
	private Integer authorizerCount;
	private String authCountry;
	private Integer authRegionCode;
	private String exceptions;
	private String status;
	private String remarks;

	public KubePodsAuth() {

	}

	public KubePodsAuth(Integer kubePodsConsoleId, String kubePodsConsoleOwner, boolean activeAccount,
			Integer kubePodsConsoleTypeId, String kubePodsConsoleType, String kubePodsConsoleStatus,
			Integer kubePodsConsoleDescription, Integer authorizerCount, String authCountry, Integer authRegionCode,
			String exceptions, String status, String remarks) {
		super();
		this.kubePodsConsoleId = kubePodsConsoleId;
		this.kubePodsConsoleOwner = kubePodsConsoleOwner;
		this.activeAccount = activeAccount;
		this.kubePodsConsoleTypeId = kubePodsConsoleTypeId;
		this.kubePodsConsoleType = kubePodsConsoleType;
		this.kubePodsConsoleStatus = kubePodsConsoleStatus;
		this.kubePodsConsoleDescription = kubePodsConsoleDescription;
		this.authorizerCount = authorizerCount;
		this.authCountry = authCountry;
		this.authRegionCode = authRegionCode;
		this.exceptions = exceptions;
		this.status = status;
		this.remarks = remarks;
	}

	public Integer getKubePodsConsoleId() {
		return kubePodsConsoleId;
	}

	public void setKubePodsConsoleId(Integer kubePodsConsoleId) {
		this.kubePodsConsoleId = kubePodsConsoleId;
	}

	public String getKubePodsConsoleOwner() {
		return kubePodsConsoleOwner;
	}

	public void setKubePodsConsoleOwner(String kubePodsConsoleOwner) {
		this.kubePodsConsoleOwner = kubePodsConsoleOwner;
	}

	public boolean isActiveAccount() {
		return activeAccount;
	}

	public void setActiveAccount(boolean activeAccount) {
		this.activeAccount = activeAccount;
	}

	public Integer getKubePodsConsoleTypeId() {
		return kubePodsConsoleTypeId;
	}

	public void setKubePodsConsoleTypeId(Integer kubePodsConsoleTypeId) {
		this.kubePodsConsoleTypeId = kubePodsConsoleTypeId;
	}

	public String getKubePodsConsoleType() {
		return kubePodsConsoleType;
	}

	public void setKubePodsConsoleType(String kubePodsConsoleType) {
		this.kubePodsConsoleType = kubePodsConsoleType;
	}

	public String getKubePodsConsoleStatus() {
		return kubePodsConsoleStatus;
	}

	public void setKubePodsConsoleStatus(String kubePodsConsoleStatus) {
		this.kubePodsConsoleStatus = kubePodsConsoleStatus;
	}

	public Integer getKubePodsConsoleDescription() {
		return kubePodsConsoleDescription;
	}

	public void setKubePodsConsoleDescription(Integer kubePodsConsoleDescription) {
		this.kubePodsConsoleDescription = kubePodsConsoleDescription;
	}

	public Integer getAuthorizerCount() {
		return authorizerCount;
	}

	public void setAuthorizerCount(Integer authorizerCount) {
		this.authorizerCount = authorizerCount;
	}

	public String getAuthCountry() {
		return authCountry;
	}

	public void setAuthCountry(String authCountry) {
		this.authCountry = authCountry;
	}

	public Integer getAuthRegionCode() {
		return authRegionCode;
	}

	public void setAuthRegionCode(Integer authRegionCode) {
		this.authRegionCode = authRegionCode;
	}

	public String getExceptions() {
		return exceptions;
	}

	public void setExceptions(String exceptions) {
		this.exceptions = exceptions;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

}
