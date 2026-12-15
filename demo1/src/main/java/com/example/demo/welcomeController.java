package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

@RestController
public class welcomeController {
    private String[] names = {"Raghad","Nora","Khalid","Majd","Jood"};
    private String name ="Raghad Abdulelah";
    private int age = 27;

    @GetMapping("/name")
    public String name(){
        return "My name is "+ name;
    }

    @GetMapping("/age")
    public String age(){
        return "My age is "+ age;
    }

    @GetMapping("/check/status")
    public String checkStatus(){
        return "Everything OK";
    }

    @GetMapping("/health")
    public String health(){
        return "Server health is up and running";
    }

    @GetMapping("/names")
    public String[] names(){
        return names;
    }
    //Extra endpoints:
    //1. method that print names with character 'J'
    @GetMapping("/names/withJ")
    public ArrayList<String> namesWithJ(){
        ArrayList<String> namesWithJ= new ArrayList<>();
        for(int i=0; i<names.length ;i++){
            if(names[i].toLowerCase().contains("j")){
                namesWithJ.add(names[i]);
            }
        }
        return namesWithJ;}

    //2. method that counts users: (names[])
    @GetMapping("/names/count")
    public String namesCount(){
        return "Total users: "+names.length;}

    //3. method that returns the longest name in the array
    @GetMapping("/names/longest")
    public String namesLongest() {
        String longest = names[0];
        for (int i = 0; i < names.length; i++) {
            if (names[i].length()>longest.length()) {
                longest= names[i];
            }
        }
        return longest;
    }

    //4. method that sorts names in alphabetical order
    @GetMapping("/names/sorted")
    public String [] namesSorted() {
        String [] sorted = names.clone();
        Arrays.sort(sorted);
        return sorted;
    }

    //5. method that returns the user's name and age
    @GetMapping("/profile")
    public String profile() {
        return "Name: "+name +", Age: "+age;
    }

    //6. method that returns the user's age category
    @GetMapping("/age/category")
    public String ageCategory() {
        if(age<13)
            return "Child";
        else if (age<18)
            return "Teenager";
        else
            return "Adult";
    }

    // 7. Method that checks if the user is an adult
    @GetMapping("/age/isAdult")
    public String isAdult() {
        return String.valueOf(age>=18);
    }

}
