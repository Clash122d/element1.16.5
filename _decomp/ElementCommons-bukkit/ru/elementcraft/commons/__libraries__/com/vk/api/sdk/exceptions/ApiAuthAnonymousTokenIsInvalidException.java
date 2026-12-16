// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAuthAnonymousTokenIsInvalidException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Anonymous token is invalid";
    
    public ApiAuthAnonymousTokenIsInvalidException(final Error error) {
        super(error.setErrorText("Anonymous token is invalid"));
    }
    
    public ApiAuthAnonymousTokenIsInvalidException() {
        super(new Error().setErrorCode(ApiAuthAnonymousTokenIsInvalidException.ERROR_CODE).setErrorText("Anonymous token is invalid"));
    }
    
    static {
        ERROR_CODE = 1116;
    }
}
