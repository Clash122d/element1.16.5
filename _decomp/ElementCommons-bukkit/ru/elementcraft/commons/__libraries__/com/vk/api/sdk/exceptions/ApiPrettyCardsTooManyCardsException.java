// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiPrettyCardsTooManyCardsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many cards";
    
    public ApiPrettyCardsTooManyCardsException(final Error error) {
        super(error.setErrorText("Too many cards"));
    }
    
    public ApiPrettyCardsTooManyCardsException() {
        super(new Error().setErrorCode(ApiPrettyCardsTooManyCardsException.ERROR_CODE).setErrorText("Too many cards"));
    }
    
    static {
        ERROR_CODE = 1901;
    }
}
