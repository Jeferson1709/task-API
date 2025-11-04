package com.example.taskapi;

import com.example.taskapi.model.Role;
import com.example.taskapi.model.Task;
import com.example.taskapi.model.User;
import com.example.taskapi.repository.RoleRepository;
import com.example.taskapi.repository.TaskRepository;
import com.example.taskapi.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

@SpringBootApplication
public class TaskapiApplication {

    public static void main(String[] args) {
        SpringApplication.run(TaskapiApplication.class, args);
    }

    @Bean
    public CommandLineRunner initDatabase(UserRepository userRepository,
                                          RoleRepository roleRepository,
                                          PasswordEncoder passwordEncoder,
                                          TaskRepository taskRepository) {
        return args -> {
            // ====== CRIA ROLES (se não existirem) ======
            if (roleRepository.count() == 0) {
                Role userRole = new Role();
                userRole.setName("ROLE_USER");
                roleRepository.save(userRole);

                Role adminRole = new Role();
                adminRole.setName("ROLE_ADMIN");
                roleRepository.save(adminRole);
            }

            // Obtém roles (assumindo que o ID é a string "ROLE_USER"/"ROLE_ADMIN")
            Role userRole = roleRepository.findById("ROLE_USER").orElseThrow(() ->
                    new IllegalStateException("ROLE_USER não encontrada"));
            Role adminRole = roleRepository.findById("ROLE_ADMIN").orElseThrow(() ->
                    new IllegalStateException("ROLE_ADMIN não encontrada"));

            // ====== CRIA USUÁRIOS (se não existirem) ======
            if (userRepository.findByUsername("user").isEmpty()) {
                User normalUser = new User();
                normalUser.setFullName("Usuário Comum");
                normalUser.setUsername("user");
                normalUser.setPassword(passwordEncoder.encode("password123"));
                normalUser.setRoles(Set.of(userRole));
                userRepository.save(normalUser);
            }

            if (userRepository.findByUsername("admin").isEmpty()) {
                User adminUser = new User();
                adminUser.setFullName("Usuário Administrador");
                adminUser.setUsername("admin");
                adminUser.setPassword(passwordEncoder.encode("admin123"));
                adminUser.setRoles(Set.of(userRole, adminRole));
                userRepository.save(adminUser);
            }

            if (userRepository.findByUsername("joao").isEmpty()) {
                User joao = new User();
                joao.setFullName("João Silva");
                joao.setUsername("joao");
                joao.setPassword(passwordEncoder.encode("123456"));
                joao.setRoles(Set.of(userRole));
                userRepository.save(joao);
            }

            if (userRepository.findByUsername("maria").isEmpty()) {
                User maria = new User();
                maria.setFullName("Maria Souza");
                maria.setUsername("maria");
                maria.setPassword(passwordEncoder.encode("123456"));
                maria.setRoles(Set.of(userRole));
                userRepository.save(maria);
            }

            if (userRepository.findByUsername("pedro").isEmpty()) {
                User pedro = new User();
                pedro.setFullName("Pedro Lima");
                pedro.setUsername("pedro");
                pedro.setPassword(passwordEncoder.encode("123456"));
                pedro.setRoles(Set.of(userRole));
                userRepository.save(pedro);
            }

            // ====== CRIA TAREFAS INICIAIS (se não existirem) ======
            if (taskRepository.count() == 0) {
                Task t1 = new Task();
                t1.setTitle("Estudar Spring Boot");
                t1.setDescription("Aprender sobre injeção de dependência e JPA");
                t1.setCompleted(false);

                Task t2 = new Task();
                t2.setTitle("Fazer compras");
                t2.setDescription("Comprar leite, pão e frutas");
                t2.setCompleted(false);

                Task t3 = new Task();
                t3.setTitle("Treinar Java");
                t3.setDescription("Praticar Streams e Collections");
                t3.setCompleted(true);

                Task t4 = new Task();
                t4.setTitle("Revisar código do projeto");
                t4.setDescription("Refatorar classes de serviço");
                t4.setCompleted(false);

                Task t5 = new Task();
                t5.setTitle("Assistir aula de Banco de Dados");
                t5.setDescription("Aula sobre SQL e chaves estrangeiras");
                t5.setCompleted(true);

                taskRepository.saveAll(Set.of(t1, t2, t3, t4, t5));

                System.out.println(">>> Tarefas iniciais criadas com sucesso! <<<");
            }

            System.out.println(">>> Banco inicializado com usuários e tarefas padrão <<<");
        };
    }
}
