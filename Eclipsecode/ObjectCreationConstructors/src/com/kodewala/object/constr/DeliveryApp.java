package com.kodewala.object.constr;

public class DeliveryApp {// if no then object class is the parent
	
	// Instance Variables // Attributes // Data // fields
	String name;
	int orderId;
	int itemList;
	String address;
	int amount;
	boolean ifPaymentDone ;
	
	//As per u r requirement create variables , add parameter
	public DeliveryApp(String _name,int _orderId, int _itemList ) {
		
		// set the instance variables
		this.name = _name;
		this.orderId = _orderId;
		this.itemList = _itemList;
		
	}
	public DeliveryApp(String _address, int _amount, boolean _ifPaymentDone) {
		this.address = _address;
		this.amount = _amount;
		this.ifPaymentDone = _ifPaymentDone;
	}

}
