// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiInvalidAddressException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid screen name";
    
    public ApiInvalidAddressException(final Error error) {
        super(error.setErrorText("Invalid screen name"));
    }
    
    public ApiInvalidAddressException() {
        super(new Error().setErrorCode(ApiInvalidAddressException.ERROR_CODE).setErrorText("Invalid screen name"));
    }
    
    static {
        ERROR_CODE = 1260;
    }
}
