package com.example.demo.Entitys;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data	
public class TrainerDto {
	private String specialization;
	private Integer experience;

}
