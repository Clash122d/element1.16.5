// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketTooManyItemsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many items";
    
    public ApiMarketTooManyItemsException(final Error error) {
        super(error.setErrorText("Too many items"));
    }
    
    public ApiMarketTooManyItemsException() {
        super(new Error().setErrorCode(ApiMarketTooManyItemsException.ERROR_CODE).setErrorText("Too many items"));
    }
    
    static {
        ERROR_CODE = 1405;
    }
}
