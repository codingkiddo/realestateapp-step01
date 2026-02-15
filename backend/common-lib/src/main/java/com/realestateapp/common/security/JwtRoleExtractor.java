package com.realestateapp.common.security;

import java.util.*;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;

/** Keycloak realm roles => realm_access.roles -> ROLE_<role> */
public class JwtRoleExtractor implements Converter<Jwt, AbstractAuthenticationToken> {
    @Override
    @SuppressWarnings("unchecked")
    public AbstractAuthenticationToken convert(Jwt jwt) {
        Set<SimpleGrantedAuthority> authorities = new LinkedHashSet<>();
        Object realmAccess = jwt.getClaims().get("realm_access");
        if (realmAccess instanceof Map<?, ?> map) {
            Object roles = map.get("roles");
            if (roles instanceof Collection<?> roleList) {
                for (Object r : roleList) {
                    if (r != null) authorities.add(new SimpleGrantedAuthority("ROLE_" + r));
                }
            }
        }
        Object scope = jwt.getClaims().get("scope");
        if (scope instanceof String s) {
            for (String token : s.split("\s+")) {
                if (!token.isBlank()) authorities.add(new SimpleGrantedAuthority("SCOPE_" + token));
            }
        }
        return new JwtAuthenticationToken(jwt, authorities, jwt.getSubject());
    }
}
