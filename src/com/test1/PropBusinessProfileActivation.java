package com.test1;

public class PropBusinessProfileActivation {
	private long activationId;
	private long onboardingId;
	private String profileStatus;
	private String activationChannel;
	private String activatedBy;
	private String activatedString;
	private String deactivatedBy;
	private String deactivatedString;
	private String statusRemarks;
	private String currentStatus;

	public PropBusinessProfileActivation() {

	}

	public PropBusinessProfileActivation(long activationId, long onboardingId, String profileStatus,
			String activationChannel, String activatedBy, String activatedString, String deactivatedBy,
			String deactivatedString, String statusRemarks, String currentStatus) {
		super();
		this.activationId = activationId;
		this.onboardingId = onboardingId;
		this.profileStatus = profileStatus;
		this.activationChannel = activationChannel;
		this.activatedBy = activatedBy;
		this.activatedString = activatedString;
		this.deactivatedBy = deactivatedBy;
		this.deactivatedString = deactivatedString;
		this.statusRemarks = statusRemarks;
		this.currentStatus = currentStatus;
	}

	public long getActivationId() {
		return activationId;
	}

	public void setActivationId(long activationId) {
		this.activationId = activationId;
	}

	public long getOnboardingId() {
		return onboardingId;
	}

	public void setOnboardingId(long onboardingId) {
		this.onboardingId = onboardingId;
	}

	public String getProfileStatus() {
		return profileStatus;
	}

	public void setProfileStatus(String profileStatus) {
		this.profileStatus = profileStatus;
	}

	public String getActivationChannel() {
		return activationChannel;
	}

	public void setActivationChannel(String activationChannel) {
		this.activationChannel = activationChannel;
	}

	public String getActivatedBy() {
		return activatedBy;
	}

	public void setActivatedBy(String activatedBy) {
		this.activatedBy = activatedBy;
	}

	public String getActivatedString() {
		return activatedString;
	}

	public void setActivatedString(String activatedString) {
		this.activatedString = activatedString;
	}

	public String getDeactivatedBy() {
		return deactivatedBy;
	}

	public void setDeactivatedBy(String deactivatedBy) {
		this.deactivatedBy = deactivatedBy;
	}

	public String getDeactivatedString() {
		return deactivatedString;
	}

	public void setDeactivatedString(String deactivatedString) {
		this.deactivatedString = deactivatedString;
	}

	public String getStatusRemarks() {
		return statusRemarks;
	}

	public void setStatusRemarks(String statusRemarks) {
		this.statusRemarks = statusRemarks;
	}

	public String getCurrentStatus() {
		return currentStatus;
	}

	public void setCurrentStatus(String currentStatus) {
		this.currentStatus = currentStatus;
	}

}
