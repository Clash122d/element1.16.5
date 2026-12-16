// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWaitException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Need wait";
    
    public ApiWaitException(final Error error) {
        super(error.setErrorText("Need wait"));
    }
    
    public ApiWaitException() {
        super(new Error().setErrorCode(ApiWaitException.ERROR_CODE).setErrorText("Need wait"));
    }
    
    static {
        ERROR_CODE = 32;
    }
}
