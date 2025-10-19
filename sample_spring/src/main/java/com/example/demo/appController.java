package com.example.demo;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class appController 
{
	@Autowired
	employeeService obj;
	
	//show
	@GetMapping("/showdetails")
	public Iterable<employee> function1()
	{
		return obj.showAll();
	}
	//search by id
	@GetMapping("/searchbyid/{Employee_ID}")
	public String function2(@PathVariable int Employee_ID)
	{
		String s="";
		Optional<employee> os=obj.search(Employee_ID);
		if(os.isPresent()==true)
		{
			employee e=os.get();
			s=s+e.getEmployee_Id()+"<br>"+e.getName()+"</br>"+e.getDesignation()+"</br>"+e.getCompany_Name()+"</br>";
			return s;
		}
		else
		{
			s="EMPLOYEE DDETAILS NOT FOUND";
		}
		
		return s;
	}
	
	//save
	@PostMapping("/savedetails/{Employee_ID}/{Name}/{Designation}/{Company_Name}")
	public employee  function3(@PathVariable int Employee_ID,@PathVariable String Name,@PathVariable String Designation,@PathVariable String Company_Name )
	
	{
		employee e=new employee(Employee_ID,Name,Designation,Company_Name);
		return obj.savedata(e);
	}
	
	//delete
	@DeleteMapping("/deletebyid/{Employee_ID}")
	public void function4(@PathVariable int Employee_ID)
	{
		obj.deletedata(Employee_ID);
	}
	
	@PutMapping("/update/{Employee_ID}/{Name}/{Designation}/{Company_Name}")
	public employee function5(@PathVariable int Employee_ID, @PathVariable String Name,@PathVariable String Designation,@PathVariable String Company_Name)
	{
		
		employee e=new employee(Employee_ID,Name,Designation,Company_Name);
		return obj.updatedate(e);
	}
}
