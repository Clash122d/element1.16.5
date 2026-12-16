// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAuthFloodErrorException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many auth attempts, try again later";
    
    public ApiAuthFloodErrorException(final Error error) {
        super(error.setErrorText("Too many auth attempts, try again later"));
    }
    
    public ApiAuthFloodErrorException() {
        super(new Error().setErrorCode(ApiAuthFloodErrorException.ERROR_CODE).setErrorText("Too many auth attempts, try again later"));
    }
    
    static {
        ERROR_CODE = 1105;
    }
}
