# Hash Generator - Java Cybersecurity Tool

🔐 Gerador de hashes criptográficos desenvolvido em Java para fins educacionais em cybersecurity.

## 📋 Descrição

Esta ferramenta gera e verifica hashes usando múltiplos algoritmos:
- **MD5** (legado, não seguro)
- **SHA-1** (legado, não seguro)
- **SHA-256** (seguro)
- **SHA-512** (mais seguro)
- **bcrypt** (ideal para senhas)
- **HMAC-SHA256** (com chave secreta)

## ⚠️ Aviso Legal

**Use apenas para fins educacionais e em SEUS próprios sistemas.**
Nunca use hashes inseguros (MD5, SHA-1) para proteção de dados reais.

## 🚀 Requisitos

- Java 11 ou superior
- Maven 3.6+

## 🛠️ Instalação

```bash
cd hash-generator
mvn clean package
```

## 💻 Uso

### Gerar Hashes de uma String
```bash
java -jar target/hash-generator-1.0.0.jar MinhaSenha123
```

### Comparação de Algoritmos (Demo)
```bash
java -jar target/hash-generator-1.0.0.jar
```

### Verificar Senha com bcrypt
```bash
java -jar target/hash-generator-1.0.0.jar check senha hash_bcrypt
```

## 📊 Algoritmos e Segurança

| Algoritmo | Bits | Seguro? | Uso Recomendado |
|-----------|------|---------|-----------------|
| MD5 | 128 | ❌ Não | Checksum de arquivos (não segurança) |
| SHA-1 | 160 | ❌ Não | Legacy systems apenas |
| SHA-256 | 256 | ✅ Sim | Integridade de dados, assinaturas |
| SHA-512 | 512 | ✅✅ Mais | Dados críticos, alta segurança |
| bcrypt | 184 | ✅✅ Ideal | **Senhas de usuários** |

## 📚 Conceitos de Cybersecurity

### O que é Hashing?
Hashing transforma dados de qualquer tamanho em uma string fixa de forma:
- **Determinística**: mesma entrada = mesma saída
- **Unidirecional**: não pode reverter (não tem "des-hash")
- **Resistente a colisões**: difícil encontrar duas entradas com mesmo hash

### Por que bcrypt é melhor para senhas?
1. **Com Salt**: Cada hash é único mesmo para senhas iguais
2. **Lento Intencional**: Dificulta ataques de força bruta
3. **Fator de Custo**: Ajustável conforme hardware evolui

### Have I Been Pwned API
O serviço usa **k-anonymity**:
- Você envia apenas os **5 primeiros caracteres** do SHA-1
- Retorna todos os hashes que começam com aqueles 5 chars
- Verificação local sem expor sua senha completa

## 🔧 API em Java

```java
// Hashes simples
String sha256 = HashGenerator.generateSHA256("senha123");
String sha512 = HashGenerator.generateSHA512("senha123");

// bcrypt para senhas
String hashed = HashGenerator.generateBCrypt("senha123", 10);
boolean valid = HashGenerator.verifyBCrypt("senha123", hashed);

// HMAC com chave secreta
String hmac = HashGenerator.generateHMAC("dados", "chave-secreta");
```

## 📁 Estrutura do Projeto

```
hash-generator/
├── src/main/java/com/healer/hash/
│   └── HashGenerator.java
├── pom.xml
└── README.md
```

## 🤝 Contribuição

Ideias de melhoria:
- [ ] Integração com API Have I Been Pwned
- [ ] Hash de arquivos grandes (streaming)
- [ ] Comparador de hashes (verificar integrity)
- [ ] Interface gráfica

## 📄 Licença

MIT License

## 👨‍💻 Autor

Desenvolvido por Healer para estudos em Java e Cybersecurity.