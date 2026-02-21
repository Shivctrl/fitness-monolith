package com.project.fitness.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.security.Key;
import java.util.Date;
import java.util.List;

//helper class
@Component
public class JwtUtils {

    private String jwtSecret = "YS1zdHJpbmctc2VjcmV0LWF0LWxlYXN0LTI1Ni1iaXRzLWxvbmc=";
    private int jwtExpirationMs = 172800000;


    //to extract the jwt token
    public String getJwtFromHeader(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");//wyh Authorization  we use this on postman so we got headeer
        if (bearerToken != null && bearerToken.startsWith("Bearer "))
            return  bearerToken.substring(7);//taken token from 7 idx measn skip bearer and space
        return null;

    }

    public String generateToken(String userId , String role) {

        return Jwts.builder()
                .subject(userId)//sub means whom the token refer to
                .claim("roles", List.of(role))
                .issuedAt(new Date())
                .expiration(new Date(new Date().getTime() + jwtExpirationMs))
                .signWith(key())
                .compact();
    }

    //simple we do validate
    public boolean validateJwtToken(String jwtToken){
        try{
            Jwts.parser().verifyWith((SecretKey)key()).build().parseSignedClaims(jwtToken);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return true;
    }

    private Key key() {

        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtSecret));
    }

    public String getUserIdFromToken(String jwt) {//extract usernaem from token
        return Jwts.parser().verifyWith((SecretKey) key())
                .build().parseSignedClaims(jwt)
                //abo 2 line r used to validate
                .getPayload().getSubject();  //we retrieve payload and subject kyuki payload me subject h or usme useername
    }

    public Claims getAllClaims(String jwt) {
        return Jwts.parser().verifyWith((SecretKey) key())
                .build().parseSignedClaims(jwt)
                //abo 2 line r used to validate
                .getPayload();
    }
}
