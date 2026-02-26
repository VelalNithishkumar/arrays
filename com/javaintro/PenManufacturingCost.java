package com.javaintro;

public class PenManufacturingCost {
	

	public static void main(String[] args) {
		int rawMaterialCost=18000;
		int labourCost=12000;
		int factoryOverheads=6000;
		int packagingCost=3000;
		int marketingCost=4000;
		int totalPens=2000;
		int materialWastage=rawMaterialCost*5/100;
		int scrapSale=rawMaterialCost*2/100;
	    int totalManufacturingCost=
		rawMaterialCost+labourCost+factoryOverheads+packagingCost+marketingCost+materialWastage-scrapSale;
		int costPerPen=totalManufacturingCost/totalPens;
		System.out.println("TOTAL MANUFACTURING COST:"+totalManufacturingCost);
		System.out.println("COST PER PEN:"+costPerPen);
	}

}
