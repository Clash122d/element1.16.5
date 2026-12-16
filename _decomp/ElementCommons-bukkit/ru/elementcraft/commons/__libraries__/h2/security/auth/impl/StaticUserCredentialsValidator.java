// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth.impl;

import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import ru.elementcraft.commons.__libraries__.h2.security.auth.ConfigProperties;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationException;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import ru.elementcraft.commons.__libraries__.h2.security.auth.AuthenticationInfo;
import ru.elementcraft.commons.__libraries__.h2.security.SHA256;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.h2.util.MathUtils;
import java.util.regex.Pattern;
import ru.elementcraft.commons.__libraries__.h2.api.CredentialsValidator;

public class StaticUserCredentialsValidator implements CredentialsValidator
{
    private Pattern userNamePattern;
    private String password;
    private byte[] salt;
    private byte[] hashWithSalt;
    
    public StaticUserCredentialsValidator() {
    }
    
    public StaticUserCredentialsValidator(final String s, final String s2) {
        if (s != null) {
            this.userNamePattern = Pattern.compile(s.toUpperCase());
        }
        this.salt = MathUtils.secureRandomBytes(256);
        this.hashWithSalt = SHA256.getHashWithSalt(s2.getBytes(StandardCharsets.UTF_8), this.salt);
    }
    
    @Override
    public boolean validateCredentials(final AuthenticationInfo authenticationInfo) throws AuthenticationException {
        if (this.userNamePattern != null && !this.userNamePattern.matcher(authenticationInfo.getUserName()).matches()) {
            return false;
        }
        if (this.password != null) {
            return this.password.equals(authenticationInfo.getPassword());
        }
        return Utils.compareSecure(this.hashWithSalt, SHA256.getHashWithSalt(authenticationInfo.getPassword().getBytes(StandardCharsets.UTF_8), this.salt));
    }
    
    @Override
    public void configure(final ConfigProperties configProperties) {
        final String stringValue = configProperties.getStringValue("userNamePattern", null);
        if (stringValue != null) {
            this.userNamePattern = Pattern.compile(stringValue);
        }
        this.password = configProperties.getStringValue("password", this.password);
        final String stringValue2 = configProperties.getStringValue("salt", null);
        if (stringValue2 != null) {
            this.salt = StringUtils.convertHexToBytes(stringValue2);
        }
        final String stringValue3 = configProperties.getStringValue("hash", null);
        if (stringValue3 != null) {
            this.hashWithSalt = SHA256.getHashWithSalt(StringUtils.convertHexToBytes(stringValue3), this.salt);
        }
    }
}
