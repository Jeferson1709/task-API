package com.example.taskapi.config;

import com.nimbusds.jose.jwk.JWK;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.OctetSequenceKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;
import com.nimbusds.jose.jwk.source.JWKSource;
import com.nimbusds.jose.proc.SecurityContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;

@Configuration
public class JwtConfig {
    // ATENÇÃO: A chave NUNCA deve ser hardcoded em produção. Use variáveis de ambiente.
    private static final String CHAVE_ASSINATURA_JWT =
            "c#@v3S3cr3t@Muit0L0ng@P@r@S3rS3gur@256Bits";
    @Bean
    public SecretKey jwtSecretKey() {
        return new SecretKeySpec(CHAVE_ASSINATURA_JWT.getBytes(StandardCharsets.UTF_8),
                "HmacSHA256");
    }
    @Bean
    public JWKSource<SecurityContext> jwkSource(SecretKey secretKey) {
        JWK jwk = new OctetSequenceKey.Builder(secretKey).build();
        JWKSet jwkSet = new JWKSet(jwk);
        return new ImmutableJWKSet<>(jwkSet);
    }

    @Bean
    public JwtEncoder jwtEncoder(JWKSource<SecurityContext>
                                         jwkSource) {
        return new NimbusJwtEncoder(jwkSource);
    }
    @Bean
    public JwtDecoder jwtDecoder(SecretKey secretKey) {
        return NimbusJwtDecoder.withSecretKey(secretKey).macAlgorithm(MacAlgorithm.HS256).build();
    }
}

