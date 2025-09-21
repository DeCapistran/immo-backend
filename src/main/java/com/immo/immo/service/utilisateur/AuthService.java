package com.immo.immo.service.utilisateur;

import java.util.Map;

public interface AuthService {
    Map<String, Object> login(String email, String motDePasse);
}

