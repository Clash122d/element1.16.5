// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAsrInvalidHashException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid hash";
    
    public ApiAsrInvalidHashException(final Error error) {
        super(error.setErrorText("Invalid hash"));
    }
    
    public ApiAsrInvalidHashException() {
        super(new Error().setErrorCode(ApiAsrInvalidHashException.ERROR_CODE).setErrorText("Invalid hash"));
    }
    
    static {
        ERROR_CODE = 7703;
    }
}
