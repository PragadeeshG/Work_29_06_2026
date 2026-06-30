package com.test1;

public class KubePodsAutomationUpdtSys {
	private Integer enterpriseCode;
	private Integer kubePodsConsoleCode;
	private String kubePodsConsoleCodePosition;
	private String kubePodsConsoleCodeLength;
	private String kubePodsConsoleDigitsPosition;
	private String kubePodsConsoleDigitsLength;
	private boolean fileHoldingPosition;
	private String fileLength;
	private String requiredMetaPosition;
	private String requiredMetaLength;
	private String delAllowed;
	private String forceDel;
	private String purgeSpaceName;
	private String futureDatedCode;

	public KubePodsAutomationUpdtSys() {

	}

	public KubePodsAutomationUpdtSys(Integer enterpriseCode, Integer kubePodsConsoleCode,
			String kubePodsConsoleCodePosition, String kubePodsConsoleCodeLength, String kubePodsConsoleDigitsPosition,
			String kubePodsConsoleDigitsLength, boolean fileHoldingPosition, String fileLength,
			String requiredMetaPosition, String requiredMetaLength, String delAllowed, String forceDel,
			String purgeSpaceName, String futureDatedCode) {
		super();
		this.enterpriseCode = enterpriseCode;
		this.kubePodsConsoleCode = kubePodsConsoleCode;
		this.kubePodsConsoleCodePosition = kubePodsConsoleCodePosition;
		this.kubePodsConsoleCodeLength = kubePodsConsoleCodeLength;
		this.kubePodsConsoleDigitsPosition = kubePodsConsoleDigitsPosition;
		this.kubePodsConsoleDigitsLength = kubePodsConsoleDigitsLength;
		this.fileHoldingPosition = fileHoldingPosition;
		this.fileLength = fileLength;
		this.requiredMetaPosition = requiredMetaPosition;
		this.requiredMetaLength = requiredMetaLength;
		this.delAllowed = delAllowed;
		this.forceDel = forceDel;
		this.purgeSpaceName = purgeSpaceName;
		this.futureDatedCode = futureDatedCode;
	}

	public Integer getEnterpriseCode() {
		return enterpriseCode;
	}

	public void setEnterpriseCode(Integer enterpriseCode) {
		this.enterpriseCode = enterpriseCode;
	}

	public Integer getKubePodsConsoleCode() {
		return kubePodsConsoleCode;
	}

	public void setKubePodsConsoleCode(Integer kubePodsConsoleCode) {
		this.kubePodsConsoleCode = kubePodsConsoleCode;
	}

	public String getKubePodsConsoleCodePosition() {
		return kubePodsConsoleCodePosition;
	}

	public void setKubePodsConsoleCodePosition(String kubePodsConsoleCodePosition) {
		this.kubePodsConsoleCodePosition = kubePodsConsoleCodePosition;
	}

	public String getKubePodsConsoleCodeLength() {
		return kubePodsConsoleCodeLength;
	}

	public void setKubePodsConsoleCodeLength(String kubePodsConsoleCodeLength) {
		this.kubePodsConsoleCodeLength = kubePodsConsoleCodeLength;
	}

	public String getKubePodsConsoleDigitsPosition() {
		return kubePodsConsoleDigitsPosition;
	}

	public void setKubePodsConsoleDigitsPosition(String kubePodsConsoleDigitsPosition) {
		this.kubePodsConsoleDigitsPosition = kubePodsConsoleDigitsPosition;
	}

	public String getKubePodsConsoleDigitsLength() {
		return kubePodsConsoleDigitsLength;
	}

	public void setKubePodsConsoleDigitsLength(String kubePodsConsoleDigitsLength) {
		this.kubePodsConsoleDigitsLength = kubePodsConsoleDigitsLength;
	}

	public boolean isFileHoldingPosition() {
		return fileHoldingPosition;
	}

	public void setFileHoldingPosition(boolean fileHoldingPosition) {
		this.fileHoldingPosition = fileHoldingPosition;
	}

	public String getFileLength() {
		return fileLength;
	}

	public void setFileLength(String fileLength) {
		this.fileLength = fileLength;
	}

	public String getRequiredMetaPosition() {
		return requiredMetaPosition;
	}

	public void setRequiredMetaPosition(String requiredMetaPosition) {
		this.requiredMetaPosition = requiredMetaPosition;
	}

	public String getRequiredMetaLength() {
		return requiredMetaLength;
	}

	public void setRequiredMetaLength(String requiredMetaLength) {
		this.requiredMetaLength = requiredMetaLength;
	}

	public String getDelAllowed() {
		return delAllowed;
	}

	public void setDelAllowed(String delAllowed) {
		this.delAllowed = delAllowed;
	}

	public String getForceDel() {
		return forceDel;
	}

	public void setForceDel(String forceDel) {
		this.forceDel = forceDel;
	}

	public String getPurgeSpaceName() {
		return purgeSpaceName;
	}

	public void setPurgeSpaceName(String purgeSpaceName) {
		this.purgeSpaceName = purgeSpaceName;
	}

	public String getFutureDatedCode() {
		return futureDatedCode;
	}

	public void setFutureDatedCode(String futureDatedCode) {
		this.futureDatedCode = futureDatedCode;
	}

}
