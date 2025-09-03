package br.edu.unipaulistana.backend.Blog.dominionmodel.repositories;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor

public class User {
    private Long id;
    private String name;
    private String email;
    private String password;
    private Profile profile;
    private List<Role> roles;
    }


