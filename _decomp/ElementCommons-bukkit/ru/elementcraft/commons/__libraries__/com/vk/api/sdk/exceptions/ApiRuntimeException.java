// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiRuntimeException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Runtime error occurred during code invocation";
    
    public ApiRuntimeException(final Error error) {
        super(error.setErrorText("Runtime error occurred during code invocation"));
    }
    
    public ApiRuntimeException() {
        super(new Error().setErrorCode(ApiRuntimeException.ERROR_CODE).setErrorText("Runtime error occurred during code invocation"));
    }
    
    static {
        ERROR_CODE = 13;
    }
}
