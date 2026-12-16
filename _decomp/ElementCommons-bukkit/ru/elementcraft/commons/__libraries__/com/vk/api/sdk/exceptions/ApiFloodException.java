// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiFloodException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Flood control";
    
    public ApiFloodException(final Error error) {
        super(error.setErrorText("Flood control"));
    }
    
    public ApiFloodException() {
        super(new Error().setErrorCode(ApiFloodException.ERROR_CODE).setErrorText("Flood control"));
    }
    
    static {
        ERROR_CODE = 9;
    }
}
