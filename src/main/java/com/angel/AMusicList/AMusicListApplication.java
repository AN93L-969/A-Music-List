package com.angel.AMusicList;

import com.angel.AMusicList.principal.Principal;
import com.angel.AMusicList.repository.CantanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AMusicListApplication implements CommandLineRunner {

    @Autowired
    private CantanteRepository repository;
	public static void main(String[] args) {
		SpringApplication.run(AMusicListApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        Principal principal = new Principal(repository);
        principal.muestraElMenu();
    }
}
