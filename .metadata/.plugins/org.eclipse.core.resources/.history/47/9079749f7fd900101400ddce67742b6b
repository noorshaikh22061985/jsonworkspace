package com.example.demo.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.IntStream;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Guest;
import com.example.demo.model.AtmosphereDetails;
import com.example.demo.model.CategoryType;
import com.example.demo.model.GenericItem;
import com.example.demo.model.PropertyDetails;

@RestController
@RequestMapping("/api/items")
public class GenericController {

    private final List<GenericItem<?>> items = new ArrayList<>();

    @GetMapping("/Randomly")
    public Set<Integer> getRandomSevenOutOfThirty() {

		/*
		 * Random random = new Random(); Set<Integer> result = new HashSet<>();
		 * 
		 * while (result.size() < 7) { int number = random.nextInt(30) + 1; // 1 to 30
		 * result.add(number);     return result;}
		 */
        
        Set<Integer> result = new HashSet<>();
       // Random r = new Random();
        int low = 1;
        int high = 30;
        int number = high-low;
        int output = reverseAndSubtract(number);
        result.add(output);
        return result;
    }
    
    @GetMapping("/Randomly-ParseDate")
    public Set<Integer> getDate() {

    	//17 Thursday - 34week (229-136)
    	
    	String input = "Thursday 2025 December 7:00:00 PM";

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(
                "EEEE yyyy MMMM h:mm:ss a",
                Locale.ENGLISH
        );

        LocalDateTime dateTime = LocalDateTime.parse(input, formatter);
        
        String json = """
                {
                  "year": %d,
                  "month": "%s",
                  "day": %d,
                  "hour": %d,
                  "minute": %d,
                  "second": %d
                }
                """.formatted(
                dateTime.getYear(),
                dateTime.getMonth(),
                dateTime.getDayOfMonth(),
                dateTime.getHour(),
                dateTime.getMinute(),
                dateTime.getSecond()
        );

        System.out.println(json);
    	
		/*
		 * Random random = new Random(); Set<Integer> result = new HashSet<>();
		 * 
		 * while (result.size() < 7) { int number = random.nextInt(30) + 1; // 1 to 30
		 * result.add(number);     return result;}
		 */
        
        Set<Integer> result = new HashSet<>();
       // Random r = new Random();
        int low = 1;
        int high = 30;
        int number = high-low;
        int output = reverseAndSubtract(number);
        result.add(output);
        return result;
    }
    
    private int reverseAndSubtract(int number) {

        // Reverse the number
        int reversed = 0;
        int temp = number;

        while (temp != 0) {
            reversed = reversed * 10 + (temp % 10);
            temp /= 10;
        }

        // Separate digits (assuming 2-digit number)
        int firstDigit = reversed / 10;
        int secondDigit = reversed % 10;

        // Subtract
        return firstDigit - secondDigit;
    }
    
    @GetMapping
    public List<GenericItem<?>> getAllItems() {
        return items;
    }

    @PostMapping("/home")
    public GenericItem<PropertyDetails> addHome() {
        GenericItem<PropertyDetails> home = new GenericItem<>(
                1L,
                "Luxury Bungalow",
                CategoryType.BUNGALOW,
                new PropertyDetails("Mumbai", 5, 2_50_00_000)
        );
        items.add(home);
        
        return home;
    }

    private void GuestWelcome() {
    	
    	//List<String> list = List.of(101", "GuestName", "Party", "true");
    	 //List<Guest> list = IntStream.rangeClosed(1, 700)
		 List<Guest> list = IntStream.rangeClosed(1, 100)
	                .mapToObj(i -> new Guest(
	                        (long) i,
	                        "Guest -" + i,
	                        i % 3 == 0 ? "INVITE" : i % 3 == 1 ? "CELEBRATE" : "LIVE", false
	                ))
	                .toList();
		 Iterator<Guest> iterator = list.iterator();

		 while (iterator.hasNext()) {
		     Guest guest = iterator.next();
		     System.out.println(guest.getName());
		 }
		 
	}
    
	@PostMapping("/atmosphere")
    public GenericItem<AtmosphereDetails> addAtmosphere() {
		GuestWelcome();
        GenericItem<AtmosphereDetails> weather = new GenericItem<>(
                2L,
                "Monsoon Weather",
                CategoryType.ATMOSPHERE,
                new AtmosphereDetails("Cloudy", 85)
        );
        items.add(weather);
        return weather;
    }
}
