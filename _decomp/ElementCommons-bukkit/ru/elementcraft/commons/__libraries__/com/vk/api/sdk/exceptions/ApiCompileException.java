// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiCompileException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Unable to compile code";
    
    public ApiCompileException(final Error error) {
        super(error.setErrorText("Unable to compile code"));
    }
    
    public ApiCompileException() {
        super(new Error().setErrorCode(ApiCompileException.ERROR_CODE).setErrorText("Unable to compile code"));
    }
    
    static {
        ERROR_CODE = 12;
    }
}
