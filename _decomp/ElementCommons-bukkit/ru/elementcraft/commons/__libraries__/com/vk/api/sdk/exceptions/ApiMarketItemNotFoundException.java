// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketItemNotFoundException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Item not found";
    
    public ApiMarketItemNotFoundException(final Error error) {
        super(error.setErrorText("Item not found"));
    }
    
    public ApiMarketItemNotFoundException() {
        super(new Error().setErrorCode(ApiMarketItemNotFoundException.ERROR_CODE).setErrorText("Item not found"));
    }
    
    static {
        ERROR_CODE = 1403;
    }
}
