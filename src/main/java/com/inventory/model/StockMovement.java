package com.inventory.model;

public class StockMovement {public StockMovement(int id, int productId, String movementType,
        int quantity, String movementDate) {

this.id = id;
this.productId = productId;
this.movementType = movementType;
this.quantity = quantity;
this.movementDate = movementDate;

}

    public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public int getProductId() {
	return productId;
}
public void setProductId(int productId) {
	this.productId = productId;
}
public String getMovementType() {
	return movementType;
}
public void setMovementType(String movementType) {
	this.movementType = movementType;
}
public int getQuantity() {
	return quantity;
}
public void setQuantity(int quantity) {
	this.quantity = quantity;
}
public String getMovementDate() {
	return movementDate;
}
public void setMovementDate(String movementDate) {
	this.movementDate = movementDate;
}

	private int id;
    private int productId;
    private String movementType;
    private int quantity;
    private String movementDate;

}