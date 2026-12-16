// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiVideoAlreadyAddedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "This video is already added";
    
    public ApiVideoAlreadyAddedException(final Error error) {
        super(error.setErrorText("This video is already added"));
    }
    
    public ApiVideoAlreadyAddedException() {
        super(new Error().setErrorCode(ApiVideoAlreadyAddedException.ERROR_CODE).setErrorText("This video is already added"));
    }
    
    static {
        ERROR_CODE = 800;
    }
}
