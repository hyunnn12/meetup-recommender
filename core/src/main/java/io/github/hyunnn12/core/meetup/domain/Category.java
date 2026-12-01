package io.github.hyunnn12.core.meetup.domain;

public enum Category {
	DATE("데이트"),
	FRIENDS("친구 모임"),
	HEALING("힐링"),
	ACTIVITY("액티비티"),
	RESTAURANT("맛집"),
	CAFE("카페, 대화"),
	DRINKS("술자리"),
	CULTURE("문화, 전시"),
	STUDY("스터디, 작업");
	
	private final String label;
	
	Category(String label) {
		this.label = label;
	}
	
	public String getLabel() {
		return label;
	}
}
