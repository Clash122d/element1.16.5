// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class OAuthException extends ApiException
{
    public static final Integer ERROR_CODE;
    private String redirectUri;
    
    public OAuthException(final Error error, final String redirectUri) {
        super(error);
        this.redirectUri = redirectUri;
    }
    
    public String getRedirectUri() {
        return this.redirectUri;
    }
    
    static {
        ERROR_CODE = 0;
    }
}
