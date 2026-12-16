// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiBlockedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Content blocked";
    
    public ApiBlockedException(final Error error) {
        super(error.setErrorText("Content blocked"));
    }
    
    public ApiBlockedException() {
        super(new Error().setErrorCode(ApiBlockedException.ERROR_CODE).setErrorText("Content blocked"));
    }
    
    static {
        ERROR_CODE = 19;
    }
}
