package com.saloni.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data 
@AllArgsConstructor

public class Student {

    private Integer sId;
    private String sName;
    private String course;
    private int sub1;
    private int sub2;
    private int sub3;
    private int sub4;
    private int sub5;
    private int total;
    private double avg;
    private String grade;

    public Student() {
    }
    
    public String getGrade() {

        double avg = getAvg();

        if (avg >= 90) {
            return "A";
        } else if (avg >= 75) {
            return "B";
        } else if (avg >= 60) {
            return "C";
        } else if (avg >= 40) {
            return "D";
        } else {
            return "Fail";
        }
    }
    public void setGrade(String grade)
    {
    	this.grade=grade;
    }
    public int getTotal()
    {
    	return sub1+sub2+sub3+sub4+sub5;
    }
    public void setTotal(int total)
    {
    	this.total=total;
    }
    
    public double getAvg()
    {
    	return getTotal()/5.0;
    }
}