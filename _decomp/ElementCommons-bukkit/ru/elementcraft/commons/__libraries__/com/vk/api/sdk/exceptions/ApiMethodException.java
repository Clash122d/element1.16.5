// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMethodException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Unknown method passed";
    
    public ApiMethodException(final Error error) {
        super(error.setErrorText("Unknown method passed"));
    }
    
    public ApiMethodException() {
        super(new Error().setErrorCode(ApiMethodException.ERROR_CODE).setErrorText("Unknown method passed"));
    }
    
    static {
        ERROR_CODE = 3;
    }
}
