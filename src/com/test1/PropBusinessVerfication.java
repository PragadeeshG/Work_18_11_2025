package com.test1;

public class PropBusinessVerfication {
	private long verificationId;
	private long onboardingId;
	private String verificationType;
	private String verificationStatus;
	private String verificationRemarks;
	private String submittedBy;
	private String submittedString;
	private String reviewedBy;
	private String reviewedString;
	private String lastUpdatedBy;
	private String lastUpdatedString;

	public PropBusinessVerfication() {

	}

	public PropBusinessVerfication(long verificationId, long onboardingId, String verificationType,
			String verificationStatus, String verificationRemarks, String submittedBy, String submittedString,
			String reviewedBy, String reviewedString, String lastUpdatedBy, String lastUpdatedString) {
		super();
		this.verificationId = verificationId;
		this.onboardingId = onboardingId;
		this.verificationType = verificationType;
		this.verificationStatus = verificationStatus;
		this.verificationRemarks = verificationRemarks;
		this.submittedBy = submittedBy;
		this.submittedString = submittedString;
		this.reviewedBy = reviewedBy;
		this.reviewedString = reviewedString;
		this.lastUpdatedBy = lastUpdatedBy;
		this.lastUpdatedString = lastUpdatedString;
	}

	public long getVerificationId() {
		return verificationId;
	}

	public void setVerificationId(long verificationId) {
		this.verificationId = verificationId;
	}

	public long getOnboardingId() {
		return onboardingId;
	}

	public void setOnboardingId(long onboardingId) {
		this.onboardingId = onboardingId;
	}

	public String getVerificationType() {
		return verificationType;
	}

	public void setVerificationType(String verificationType) {
		this.verificationType = verificationType;
	}

	public String getVerificationStatus() {
		return verificationStatus;
	}

	public void setVerificationStatus(String verificationStatus) {
		this.verificationStatus = verificationStatus;
	}

	public String getVerificationRemarks() {
		return verificationRemarks;
	}

	public void setVerificationRemarks(String verificationRemarks) {
		this.verificationRemarks = verificationRemarks;
	}

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
	}

	public String getSubmittedString() {
		return submittedString;
	}

	public void setSubmittedString(String submittedString) {
		this.submittedString = submittedString;
	}

	public String getReviewedBy() {
		return reviewedBy;
	}

	public void setReviewedBy(String reviewedBy) {
		this.reviewedBy = reviewedBy;
	}

	public String getReviewedString() {
		return reviewedString;
	}

	public void setReviewedString(String reviewedString) {
		this.reviewedString = reviewedString;
	}

	public String getLastUpdatedBy() {
		return lastUpdatedBy;
	}

	public void setLastUpdatedBy(String lastUpdatedBy) {
		this.lastUpdatedBy = lastUpdatedBy;
	}

	public String getLastUpdatedString() {
		return lastUpdatedString;
	}

	public void setLastUpdatedString(String lastUpdatedString) {
		this.lastUpdatedString = lastUpdatedString;
	}

}
