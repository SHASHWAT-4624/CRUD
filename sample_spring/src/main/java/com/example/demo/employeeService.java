package com.example.demo;
import java.util.*;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class employeeService 
{
	
	@Autowired
	employeeRepository obj;
	
	//show api
	public Iterable<employee>showAll()
	{
		return obj.findAll();
	}
	
	//search api
	public Optional<employee> search(int Employee_ID)
	{
		return obj.findById(Employee_ID);
	}
	//save api
	public employee savedata(employee e)
	{
		return obj.save(e);
	}
	//delete api
	public void deletedata(int Employee_ID)
	{
		obj.deleteById(Employee_ID);
	}	

	
	//update
	public employee updatedate(employee e)
	{
		return obj.save(e);
	
	}
}
