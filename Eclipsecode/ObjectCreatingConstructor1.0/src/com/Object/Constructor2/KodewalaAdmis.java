package com.Object.Constructor2;

public class KodewalaAdmis 
{
	String name;
	String contNumb;
	String email;
	String address;
	int fees;
	int discount;
	
	public KodewalaAdmis(String _name,String _contNumb,String _email, String _address )
	{
		
		this.name = _name;
		this.contNumb = _contNumb;
		this.email = _email;
		this.address = _address;
		
	}
	
	public KodewalaAdmis(String _name, int _fees,int _discount ) {
		// TODO Auto-generated constructor stub
		
		this.name = _name;
		this.fees = _fees;
		this.discount = _discount;
	}

}
