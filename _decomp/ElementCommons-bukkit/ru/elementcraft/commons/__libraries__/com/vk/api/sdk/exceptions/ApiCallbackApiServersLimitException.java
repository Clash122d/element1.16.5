// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiCallbackApiServersLimitException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Servers number limit is reached";
    
    public ApiCallbackApiServersLimitException(final Error error) {
        super(error.setErrorText("Servers number limit is reached"));
    }
    
    public ApiCallbackApiServersLimitException() {
        super(new Error().setErrorCode(ApiCallbackApiServersLimitException.ERROR_CODE).setErrorText("Servers number limit is reached"));
    }
    
    static {
        ERROR_CODE = 2000;
    }
}
