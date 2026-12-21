package com.tka.dec18HW_inheritance;

public class Gold extends Metal {
	
	private String goldType;
	private int carat;
	
	public Gold() {
		super();
		goldType="";
		carat=0;
	}

	public Gold(String goldType, int carat) {
		super();
		this.goldType = goldType;
		this.carat = carat;
	}

	public String getGoldType() {
		return goldType;
	}

	public void setGoldType(String goldType) {
		this.goldType = goldType;
	}

	public int getCarat() {
		return carat;
	}

	public void setCarat(int carat) {
		this.carat = carat;
	}
	
	public void acceptData() {
		super.acceptData();
		
		System.out.println("Enter Gold Type:");
		goldType=sc.nextLine();
		
		System.out.println("Enter Carat:");
		carat=sc.nextInt();
	}
	
	public void showData() {
		super.showData();
		
		System.out.println("Gold Type:" +goldType);
		
		System.out.println("Carat:" +carat);
	}
}
