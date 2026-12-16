// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAuthException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "User authorization failed";
    
    public ApiAuthException(final Error error) {
        super(error.setErrorText("User authorization failed"));
    }
    
    public ApiAuthException() {
        super(new Error().setErrorCode(ApiAuthException.ERROR_CODE).setErrorText("User authorization failed"));
    }
    
    static {
        ERROR_CODE = 5;
    }
}
