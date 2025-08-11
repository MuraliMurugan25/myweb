package com.demo;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class FirstWeb {
@GetMapping(value="/get")
public String get() {
	return ("Hello World");
}
@GetMapping(value="/name")
public String getName() {
	return "Murali IT";
}
@GetMapping(value="/gst")
public String getSalary() {
	return "Murali gst is : "+50000*18/100;
}
@GetMapping(value="/getvalue/{a}")
public String gets(@PathVariable String a) {
	return "Hello " +a;
	
}
@GetMapping(value="/getvalu/{a}/{b}")
public int non(@PathVariable int a, @PathVariable int b) {
	if( a > b) {
		return a;
	}
	else {
		return b;
	}
}
@GetMapping(value="/getvalues")
public String value(@RequestParam String a, @RequestParam String b) {
	if(a.equals("Hello") && b.equals("World")) {
		return "path is correct";
	}
	else {
		return "path is incorrect";
	}
}
@GetMapping(value="/findvalue")
public String mmb(@RequestParam String a,@RequestParam int b) {
	if(a.equals("Murali") && b==12345) {
		return " Is PassWord "; 
	}
	else {
		return "Not Password";
	}
	
}
@GetMapping(value="/save/{name}")
public String bm(@PathVariable String name,@RequestParam int id) {
	if(name.equals("Murali") && id == 1001) {
		return "Is a Employee";
	}
	else {
		return "Is Not Employee";
		}
	}
@GetMapping(value="/saves/{email}")
public String b(@RequestParam int password,@PathVariable String email) {
	if(password == 12345 && email.equals("m@mail.com")) {
		return "Login";
	}
	else {
		return "Not Access"; 
	}
}
@PostMapping(value="/murali")
public String getName(@RequestBody UseEmployee e) {
	return e.getName()+" "+e.getId()+" "+e.getSalary();
}
@PostMapping(value="/murali12") 
public int get(@RequestBody List<UseEmployee> e) {
	return e.stream().map(x-> x.getSalary()).max(Comparable::compareTo).get();
}
@PostMapping(value="/murali13")
public int getSalary1(@RequestBody List<UseEmployee> r) {
	return  r.stream().map(x-> x.getSalary()).sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().get();
}
@PostMapping(value ="/murali14")
public boolean getName1(@RequestBody List<UseEmployee> ar) {
	return ar.stream().anyMatch(x-> x.getName().startsWith("parthi"));
}
@PostMapping(value = "/murali15")
public String getName2(@RequestBody List<UseEmployee> q) {
	return q.stream().map(x -> x.getName()).sorted().findFirst().get();
}
@PostMapping(value = "/murali16/{name}/{salary}") 
public boolean a1(@RequestBody List<UseEmployee> re,@PathVariable String name,@PathVariable int salary) {
	boolean a=re.stream().anyMatch(x ->x.getName().equals(name) && x.getSalary() == salary);
	return a;
}
@GetMapping(value = "/save1/{num}")
public String Even(@PathVariable int num ) {
	

		boolean isPrime = true;
		if(num%2==0) {
			isPrime = false;
		}
		if(isPrime == true) {
			return "Prime Number";
		}
		else {
			return "Not Prime Number";
		}
	}
    }




