package com.example.demo;

public class Guest {

	private Long id;
	private String name;
	private String party;
	private boolean pray;



	public Guest(Long id, String name, String party, boolean pray) {
		super();
		this.id = id;
		this.name = name;
		this.party = party;
		this.pray = true;
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getParty() {
		return party;
	}


	public void setParty(String party) {
		this.party = party;
	}


	public boolean isPray() {
		return pray;
	}


	public void setPray(boolean pray) {
		this.pray = pray;
	}


}
