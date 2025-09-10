package com.shourov.paginationDemo;

import com.shourov.paginationDemo.model.Student;
import com.shourov.paginationDemo.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class PaginationDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(PaginationDemoApplication.class, args);
	}
    
    @Bean
    public CommandLineRunner loadData(StudentRepository repository) {
        return args -> {
            repository.save(Student.builder().firstName("Alex").lastName("Smith").gender('M').build());
            repository.save(Student.builder().firstName("Ken").lastName("William").gender('M').build());
            repository.save(Student.builder().firstName("Tiffany").lastName("Jones").gender('F').build());
            repository.save(Student.builder().firstName("Julia").lastName("Child").gender('F').build());
            repository.save(Student.builder().firstName("Henry").lastName("Cavil").gender('M').build());
        };
    }

}
