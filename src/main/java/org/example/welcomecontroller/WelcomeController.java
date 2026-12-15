package org.example.welcomecontroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/name")
    public String getName() {
        return ("My name is Lama");
    }


    @GetMapping("/age")
    public String getAge() {
        return ("My age is 26");
    }

    @GetMapping("/check/status")
    public String checkStatus() {
        return ("Everything Ok");
    }

    @GetMapping("/health")
    public String health() {
        return ("Server health is up and running");
    }

    @GetMapping("/names")
    public String[] getNames() {
        String[] names = {"Lama" , "Sara" , "Rana" , "Ghada" , "Fatima"};
        return names;
    }

    // ages
    @GetMapping("/ages")
    public int[] getAges() {
        int[] ages = {23, 22, 24, 26, 28};
        return ages;
    }

    // majors
    @GetMapping ("/majors")
    public String[] getMajors() {
        String[] majors = {"Information System", "Compute Science",
                "Data Science", "Software Engineering", "Cybersecurity"};
        return majors;
    }

    //cities
    @GetMapping ("/cities")
    public String[] getCities() {
        String[] cities = {"Ryiadh", "Abha", "Jeddah", "Makkah", "Khobar"};
        return cities;
    }

    //GPAs
    @GetMapping("/GPAs")
    public double[] getGPAs() {
        double [] GPAs = {4.5 , 3.3 , 5 , 4.2 , 3.1};
        return GPAs;
    }


    // universities
    @GetMapping("/universities")
    public String[] getUniversities() {
        String[] universities = {"King Khalid University", "King Saud University", "King Abdulaziz University", "Imam University", "Taibah University"};
        return universities;
    }

    // graduation years
    @GetMapping("/graduation-years")
    public int[] getGraduationYears() {
        int[] graduationYears = {2023, 2024, 2025, 2026, 2027};
        return graduationYears;
    }

    // student IDs
    @GetMapping("/ids")
    public String[] getIds() {
        String[] ids = {"S101", "S102", "S103", "S104", "S105"};
        return ids;
    }


}