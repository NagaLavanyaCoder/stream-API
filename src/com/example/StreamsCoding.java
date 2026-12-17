package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamsCoding {
	
	//filter
	//map
	//collect
	//Collectors
	//toList()
	//toMap()
	//intermediate - filter, sorted, map etc
	//terminal Operations - collect, forEach, count etc
	
	
	
	//COMMON STREAM METHODS 
	//1. findFirst()
//	2. findAny()
//	3.allMatch()
//	4.noneMatch()
//	5.orMatch()
//	
	
	public static void main(String args[]) {
		//		Predicate<Integer> p1 = (num) -> {
		//			
		//			if(num % 2 == 0) {
		//				return true;
		//			}
		//			return false;
		//		};

		Predicate<Integer> p2 = num -> num % 2 == 0;

		System.out.println(p2.test(11));


		Function<Integer, Integer> f1 = (number) -> number * number;

		System.out.println(f1.apply(10));

		Consumer<Integer> c1 = (num) -> System.out.println(num);

		c1.accept(1000);

		Supplier<Integer> s1 = () -> {
			return (int) Math.random();
		};

		System.out.println(s1.get());



		List<Integer> list = new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9));;

		Stream<Integer> stream = list.stream();

		stream.forEach(data -> System.out.print(data + "\t"));

		System.out.println();
		list.stream().filter(element -> element % 2 == 0)
		.forEach(data -> System.out.print(data + "\t"));

		System.out.println();

		list.stream().map(data -> data * data)
		.forEach(data -> System.out.print(data + "\t"));

		System.out.println("ALL");

		list.stream().filter(element -> element % 2 ==0)
		.map(data1 -> data1 * data1)
		.forEach(ele -> System.out.print(ele + "\t"));




		String str = "swisss";

		Character result = str.chars()
				.mapToObj(c -> (char) c)
				.collect(Collectors.groupingBy(
						c -> c,
						() -> new LinkedHashMap<>(),
						Collectors.counting()
						))
				.entrySet()
				.stream()
				.filter(entry -> entry.getValue() == 1)
				.map(entry -> entry.getKey())
				.findFirst()
				.orElse(null);

		System.out.println(result);


		System.out.println("filter with tech and print names of the empllyees");
		List<Employee1> empdata = Arrays.asList(
				new Employee1(1, "Naga", "Tech"),
				new Employee1(2, "venkata", "HR"),
				new Employee1(3, "ajay", "HR"),
				new Employee1(4, "surendra", "Finance"),
				new Employee1(5, "lakshmi", "HR"),
				new Employee1(6, "lavanya", "Marketing"),
				new Employee1(7, "raj", "IT"),
				new Employee1(1, "chandana", "Tech")
				);

		//here we used map to convert emp object to name and printed 
		//without converting also we can directly print
		empdata.stream().filter(department -> department.tech().equals("Tech"))
		.map(empObj -> empObj.name())
		.forEach(dep -> System.out.println(dep));


		//if we want to store the result and convert to data structure we can use collentors
		List<String> emp =  empdata.stream()
				.filter(department -> department.tech().equals("Tech"))
				.map(empObj -> empObj.name())
				.collect(Collectors.toList());


		System.out.println(emp);


		Function<Employee1, Integer> f3 = (empl) -> empl.id();
		Function<Employee1, String> f2 = (empl) -> empl.name();


		Map<Integer, String> map = empdata.stream()
				.collect(Collectors.toMap(f3, f2, (e,r) -> e));

		Map<Integer, String> empmap = empdata.stream()
				.collect(Collectors.toMap(emp2 -> emp2.id(), emp2 -> emp2.name(), (exis, repl) -> exis));

		System.out.println(empmap);

		Map<Integer, String> empmap1 = empdata.stream()
				.collect(Collectors.toMap(emp2 -> emp2.id(), emp2 -> emp2.name(), (exis, repl) -> exis + " , " + repl));

		System.out.println(empmap1);
		
		
		
		List<String> names = new ArrayList<>(
				Arrays.asList("naga", "lavanya", "metla", "Ajay", "Raj", "Ajay" ));
		
		Optional<String> name = names.stream().findFirst();
				
		System.out.println(name.get());
		
		Optional<String> startswith =  names.stream().filter(nam -> nam.startsWith("A"))
		.findFirst();
		
		System.out.println(startswith.orElse("Noo name found"));
		//ystem.out.println(startswith.get());
		
		Optional<String> startswitht =  names.stream().filter(nam -> nam.startsWith("a"))
				.findAny();
		
		System.out.println(startswitht.orElse("no name found"));
				
		
		names.stream().sorted(String.CASE_INSENSITIVE_ORDER).forEach(namee -> System.out.println(namee));
	
	
	
	
	
	
	}

}
