package com.healer.hash;

import java.security.*;
import java.security.spec.*;
import java.util.HexFormat;
import org.mindrot.jbcrypt.BCrypt;

/**
 * Hash Generator - Gerador de Hashes Criptográficos
 * 
 * Ferramenta educacional para geração e verificação de hashes:
 * - MD5 (legado, não seguro)
 * - SHA-1 (legado, não seguro)
 * - SHA-256, SHA-512 (seguros)
 * - bcrypt (senhas, com salt)
 * 
 * @author Healer
 * @version 1.0.0
 */
public class HashGenerator {
    
    /**
     * Gera hash MD5 (NÃO USAR PARA SEGURANÇA - apenas para checksum)
     */
    public static String generateMD5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] hash = md.digest(input.getBytes("UTF-8"));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar MD5", e);
        }
    }
    
    /**
     * Gera hash SHA-1 (NÃO USAR PARA SEGURANÇA)
     */
    public static String generateSHA1(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] hash = md.digest(input.getBytes("UTF-8"));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar SHA-1", e);
        }
    }
    
    /**
     * Gera hash SHA-256 (SEGURO)
     */
    public static String generateSHA256(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes("UTF-8"));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar SHA-256", e);
        }
    }
    
    /**
     * Gera hash SHA-512 (MAIS SEGURO)
     */
    public static String generateSHA512(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-512");
            byte[] hash = md.digest(input.getBytes("UTF-8"));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar SHA-512", e);
        }
    }
    
    /**
     * Gera hash bcrypt para senhas (COM SALT AUTOMÁTICO)
     * @param password Senha para hashear
     * @param strength Fator de custo (4-31, recomendado 10-12)
     */
    public static String generateBCrypt(String password, int strength) {
        if (strength < 4) strength = 4;
        if (strength > 31) strength = 31;
        return BCrypt.hashpw(password, BCrypt.gensalt(strength));
    }
    
    /**
     * Verifica se uma senha corresponde a um hash bcrypt
     */
    public static boolean verifyBCrypt(String password, String hashed) {
        try {
            return BCrypt.checkpw(password, hashed);
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * Gera HMAC-SHA256 com chave secreta
     */
    public static String generateHMAC(String input, String secretKey) {
        try {
            SecretKeySpec keySpec = new SecretKeySpec(
                secretKey.getBytes("UTF-8"), "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(keySpec);
            byte[] hmac = mac.doFinal(input.getBytes("UTF-8"));
            return HexFormat.of().formatHex(hmac);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar HMAC", e);
        }
    }
    
    /**
     * Compara segurança de diferentes algoritmos
     */
    public static void compareAlgorithms(String input) {
        System.out.println("=".repeat(70));
        System.out.println("COMPARAÇÃO DE ALGORITMOS DE HASH");
        System.out.println("=".repeat(70));
        System.out.println("Input: " + input);
        System.out.println("=".repeat(70));
        
        long start, end;
        
        // MD5
        start = System.nanoTime();
        String md5 = generateMD5(input);
        end = System.nanoTime();
        System.out.printf("MD5      (%d bits): %s... (%.2f μs)%n", 
            128, md5.substring(0, 16), (end - start) / 1000.0);
        System.out.println("           ⚠️  INSEGURO - Colisões conhecidas");
        
        // SHA-1
        start = System.nanoTime();
        String sha1 = generateSHA1(input);
        end = System.nanoTime();
        System.out.printf("SHA-1    (%d bits): %s... (%.2f μs)%n", 
            160, sha1.substring(0, 16), (end - start) / 1000.0);
        System.out.println("           ⚠️  INSEGURO - Ataque teórico demonstrado");
        
        // SHA-256
        start = System.nanoTime();
        String sha256 = generateSHA256(input);
        end = System.nanoTime();
        System.out.printf("SHA-256  (%d bits): %s... (%.2f μs)%n", 
            256, sha256.substring(0, 16), (end - start) / 1000.0);
        System.out.println("           ✅ SEGURO - Recomendado para maioria dos casos");
        
        // SHA-512
        start = System.nanoTime();
        String sha512 = generateSHA512(input);
        end = System.nanoTime();
        System.out.printf("SHA-512  (%d bits): %s... (%.2f μs)%n", 
            512, sha512.substring(0, 16), (end - start) / 1000.0);
        System.out.println("           ✅ MAIS SEGURO - Melhor para dados críticos");
        
        // bcrypt
        start = System.nanoTime();
        String bcrypt = generateBCrypt(input, 10);
        end = System.nanoTime();
        System.out.printf("bcrypt   (60 chars): %s... (%.2f ms)%n", 
            bcrypt.substring(0, 20), (end - start) / 1_000_000.0);
        System.out.println("           ✅ IDEAL PARA SENHAS - Com salt, lento intencional");
        
        System.out.println("=".repeat(70));
    }
    
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   HASH GENERATOR - Cybersecurity Tool");
        System.out.println("========================================\n");
        
        if (args.length == 0) {
            // Modo demonstração
            String sampleText = "MinhaSenha123!";
            System.out.println("Modo demonstração - analisando: " + sampleText);
            System.out.println();
            compareAlgorithms(sampleText);
            
            // Demo de verificação bcrypt
            System.out.println("\n🔐 DEMO: Verificação de Senha com bcrypt");
            System.out.println("-".repeat(70));
            
            String password = "SenhaSecreta123";
            String hashed = generateBCrypt(password, 10);
            System.out.println("Senha original: " + password);
            System.out.println("Hash bcrypt: " + hashed);
            
            System.out.println("\nVerificando:");
            System.out.println("  Senha correta: " + verifyBCrypt(password, hashed));
            System.out.println("  Senha errada: " + verifyBCrypt("SenhaErrada", hashed));
            
            // Gateway Hash Checker
            System.out.println("\n" + "=".repeat(70));
            System.out.println("🌐 HAVE I BEEN PWNED? (Simulação)");
            System.out.println("=".repeat(70));
            System.out.println("O serviço 'Have I Been Pwned' usa os primeiros 5 caracteres");
            System.out.println("do hash SHA-1 para verificar senhas vazadas sem expô-las.");
            System.out.println("\nSenha: " + sampleText);
            System.out.println("SHA-1: " + generateSHA1(sampleText));
            System.out.println("Prefixo (5 chars): " + generateSHA1(sampleText).substring(0, 5).toUpperCase());
            System.out.println("\nNa API real, você enviaria apenas os 5 primeiros chars.");
            
        } else if (args[0].equalsIgnoreCase("check")) {
            // Modo verificação de senha
            if (args.length < 3) {
                System.out.println("Uso: java HashGenerator check <senha> <hash_bcrypt>");
                return;
            }
            String password = args[1];
            String hash = args[2];
            boolean valid = verifyBCrypt(password, hash);
            System.out.println("Senha válida: " + valid);
            
        } else {
            // Modo geração de hash
            String input = String.join(" ", args);
            System.out.println("Input: " + input);
            System.out.println();
            System.out.println("MD5:     " + generateMD5(input));
            System.out.println("SHA-1:   " + generateSHA1(input));
            System.out.println("SHA-256: " + generateSHA256(input));
            System.out.println("SHA-512: " + generateSHA512(input));
            System.out.println();
            System.out.println("bcrypt (custo 10):");
            System.out.println("         " + generateBCrypt(input, 10));
        }
        
        System.out.println("\n========================================");
        System.out.println("📚 DICAS DE SEGURANÇA:");
        System.out.println("  ❌ MD5/SHA-1: Nunca use para senhas!");
        System.out.println("  ✅ SHA-256/512: Bom para integridade de arquivos");
        System.out.println("  ✅ bcrypt: SEMPRE use para senhas de usuários");
        System.out.println("  🔒 Nunca armazene senhas em texto puro!");
        System.out.println("========================================");
    }
}