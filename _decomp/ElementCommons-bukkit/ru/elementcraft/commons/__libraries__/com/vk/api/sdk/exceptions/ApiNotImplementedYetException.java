// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiNotImplementedYetException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Not implemented yet";
    
    public ApiNotImplementedYetException(final Error error) {
        super(error.setErrorText("Not implemented yet"));
    }
    
    public ApiNotImplementedYetException() {
        super(new Error().setErrorCode(ApiNotImplementedYetException.ERROR_CODE).setErrorText("Not implemented yet"));
    }
    
    static {
        ERROR_CODE = 33;
    }
}
