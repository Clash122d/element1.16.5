// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiNotSupportedHttpMethodException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Not supported http method";
    
    public ApiNotSupportedHttpMethodException(final Error error) {
        super(error.setErrorText("Not supported http method"));
    }
    
    public ApiNotSupportedHttpMethodException() {
        super(new Error().setErrorCode(ApiNotSupportedHttpMethodException.ERROR_CODE).setErrorText("Not supported http method"));
    }
    
    static {
        ERROR_CODE = 9999;
    }
}
