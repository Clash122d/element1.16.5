// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiRateLimitException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Rate limit reached";
    
    public ApiRateLimitException(final Error error) {
        super(error.setErrorText("Rate limit reached"));
    }
    
    public ApiRateLimitException() {
        super(new Error().setErrorCode(ApiRateLimitException.ERROR_CODE).setErrorText("Rate limit reached"));
    }
    
    static {
        ERROR_CODE = 29;
    }
}
