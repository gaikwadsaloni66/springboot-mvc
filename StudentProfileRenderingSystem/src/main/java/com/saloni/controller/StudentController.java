package com.saloni.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.saloni.model.Student;

@Controller
public class StudentController {
	@RequestMapping("/student")
public String ShowStudentDetails(Map<String ,List<Student>> map)
{

			Student s1 = new Student(
			        101,
			        "Saloni",
			        "B.Tech",
			        85, 90, 78, 88, 92,0,0.0, null
			);

			Student s2 = new Student(
			        102,
			        "Rahul",
			        "BCA",
			        70, 75, 80, 68, 72,0, 0.0, null
			);

			Student s3 = new Student(
			        103,
			        "Priya",
			        "MCA",
			        95, 91, 93, 89, 96 ,0, 0.0, null
			);

			Student s4 = new Student(
			        104,
			        "Amit",
			        "B.Sc",
			        55, 60, 58, 62, 57,0, 0.0, null
			);

			Student s5 = new Student(
			        105,
			        "Neha",
			        "MBA",
			        35, 40, 38, 45, 42,0, 0.0, null
			);
			s1.setAvg(s1.getTotal());
			s2.setAvg(s2.getTotal());
			s3.setAvg(s3.getTotal());
			s4.setAvg(s4.getTotal());
			s5.setAvg(s5.getTotal());
			s1.setGrade(s1.getGrade());
			s2.setGrade(s2.getGrade());
			s3.setGrade(s3.getGrade());
			s4.setGrade(s4.getGrade());
			s5.setGrade(s5.getGrade());
			s1.setTotal(s1.getTotal());
			s2.setTotal(s2.getTotal());
			s3.setTotal(s3.getTotal());
			s4.setTotal(s4.getTotal());
			s5.setTotal(s5.getTotal());
			
			map.put("StudentList", Arrays.asList(s1,s2,s3,s4,s5));
			
			
	return "student_report";
}
}
