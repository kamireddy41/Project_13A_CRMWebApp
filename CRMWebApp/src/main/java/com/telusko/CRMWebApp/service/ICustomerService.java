package com.telusko.CRMWebApp.service;

import java.util.List;

import com.telusko.CRMWebApp.model.Customers;

public interface ICustomerService 
{
	public List<Customers> getCustomersInfo();
	public void registerCustomer(Customers customer);
	public void deleteRecord(Integer id);

}
