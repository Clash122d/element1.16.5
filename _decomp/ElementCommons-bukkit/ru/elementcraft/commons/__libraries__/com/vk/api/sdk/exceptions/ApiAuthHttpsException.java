// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAuthHttpsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "HTTP authorization failed";
    
    public ApiAuthHttpsException(final Error error) {
        super(error.setErrorText("HTTP authorization failed"));
    }
    
    public ApiAuthHttpsException() {
        super(new Error().setErrorCode(ApiAuthHttpsException.ERROR_CODE).setErrorText("HTTP authorization failed"));
    }
    
    static {
        ERROR_CODE = 16;
    }
}
