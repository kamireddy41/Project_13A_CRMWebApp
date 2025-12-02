package com.telusko.CRMWebApp.repo;

import org.springframework.data.repository.CrudRepository;

import com.telusko.CRMWebApp.model.Customers;

public interface ICustomerRepo extends CrudRepository<Customers, Integer> {

}
