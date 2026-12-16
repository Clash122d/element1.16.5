// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAppAuthException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Application authorization failed";
    
    public ApiAppAuthException(final Error error) {
        super(error.setErrorText("Application authorization failed"));
    }
    
    public ApiAppAuthException() {
        super(new Error().setErrorCode(ApiAppAuthException.ERROR_CODE).setErrorText("Application authorization failed"));
    }
    
    static {
        ERROR_CODE = 28;
    }
}
