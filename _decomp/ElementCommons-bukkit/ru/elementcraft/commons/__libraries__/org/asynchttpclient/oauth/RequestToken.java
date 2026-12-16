// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.oauth;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Utf8UrlEncoder;

public class RequestToken
{
    private final String key;
    private final String secret;
    private final String percentEncodedKey;
    
    public RequestToken(final String key, final String token) {
        this.key = key;
        this.secret = token;
        this.percentEncodedKey = Utf8UrlEncoder.percentEncodeQueryElement(key);
    }
    
    public String getKey() {
        return this.key;
    }
    
    public String getSecret() {
        return this.secret;
    }
    
    public String getPercentEncodedKey() {
        return this.percentEncodedKey;
    }
}
