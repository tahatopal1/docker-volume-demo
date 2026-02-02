package com.project.dockervolumedemo.feedback;

public class FeedbackForm {
	private String month;
	private String feedback;

	public FeedbackForm() {
	}

	public FeedbackForm(String month, String feedback) {
		this.month = month;
		this.feedback = feedback;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getFeedback() {
		return feedback;
	}

	public void setFeedback(String feedback) {
		this.feedback = feedback;
	}
}

