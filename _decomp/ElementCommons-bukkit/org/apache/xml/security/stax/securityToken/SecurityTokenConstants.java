// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.securityToken;

import org.apache.xml.security.stax.ext.ComparableType;

public class SecurityTokenConstants
{
    public static final TokenUsage TokenUsage_Signature;
    public static final TokenUsage TokenUsage_Encryption;
    public static final KeyUsage KeyUsage_Signature_Verification;
    public static final KeyUsage KeyUsage_Decryption;
    public static final KeyIdentifier KeyIdentifier_KeyValue;
    public static final KeyIdentifier KeyIdentifier_KeyName;
    public static final KeyIdentifier KeyIdentifier_IssuerSerial;
    public static final KeyIdentifier KeyIdentifier_SkiKeyIdentifier;
    public static final KeyIdentifier KeyIdentifier_X509KeyIdentifier;
    public static final KeyIdentifier KeyIdentifier_X509SubjectName;
    public static final KeyIdentifier KeyIdentifier_NoKeyInfo;
    public static final KeyIdentifier KeyIdentifier_EncryptedKey;
    public static final TokenType EncryptedKeyToken;
    public static final TokenType X509V3Token;
    public static final TokenType X509V1Token;
    public static final TokenType X509Pkcs7Token;
    public static final TokenType X509PkiPathV1Token;
    public static final TokenType KeyValueToken;
    public static final TokenType KeyNameToken;
    public static final TokenType DefaultToken;
    public static final TokenType DerivedKeyToken;
    
    static {
        TokenUsage_Signature = new TokenUsage("Signature");
        TokenUsage_Encryption = new TokenUsage("Encryption");
        KeyUsage_Signature_Verification = new KeyUsage("Signature_Verification");
        KeyUsage_Decryption = new KeyUsage("Decryption");
        KeyIdentifier_KeyValue = new KeyIdentifier("KeyValue");
        KeyIdentifier_KeyName = new KeyIdentifier("KeyName");
        KeyIdentifier_IssuerSerial = new KeyIdentifier("IssuerSerial");
        KeyIdentifier_SkiKeyIdentifier = new KeyIdentifier("SkiKeyIdentifier");
        KeyIdentifier_X509KeyIdentifier = new KeyIdentifier("X509KeyIdentifier");
        KeyIdentifier_X509SubjectName = new KeyIdentifier("X509SubjectName");
        KeyIdentifier_NoKeyInfo = new KeyIdentifier("NoKeyInfo");
        KeyIdentifier_EncryptedKey = new KeyIdentifier("EncryptedKey");
        EncryptedKeyToken = new TokenType("EncryptedKeyToken");
        X509V3Token = new TokenType("X509V3Token");
        X509V1Token = new TokenType("X509V1Token");
        X509Pkcs7Token = new TokenType("X509Pkcs7Token");
        X509PkiPathV1Token = new TokenType("X509PkiPathV1Token");
        KeyValueToken = new TokenType("KeyValueToken");
        KeyNameToken = new TokenType("KeyNameToken");
        DefaultToken = new TokenType("DefaultToken");
        DerivedKeyToken = new TokenType("DerivedKeyToken");
    }
    
    public static class TokenUsage extends ComparableType<TokenUsage>
    {
        public TokenUsage(final String name) {
            super(name);
        }
    }
    
    public static class KeyUsage extends ComparableType<KeyUsage>
    {
        public KeyUsage(final String name) {
            super(name);
        }
    }
    
    public static class KeyIdentifier extends ComparableType<KeyIdentifier>
    {
        public KeyIdentifier(final String name) {
            super(name);
        }
    }
    
    public static class TokenType extends ComparableType<TokenType>
    {
        public TokenType(final String name) {
            super(name);
        }
    }
}
