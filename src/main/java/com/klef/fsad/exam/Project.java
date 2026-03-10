package com.klef.fsad.exam;
import javax.persistence.*;

@Entity
public class Project {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	int id;

String name,description,date,status;

}
