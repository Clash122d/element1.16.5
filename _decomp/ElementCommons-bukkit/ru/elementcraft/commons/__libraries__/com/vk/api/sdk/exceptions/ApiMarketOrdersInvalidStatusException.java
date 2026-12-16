// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketOrdersInvalidStatusException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Order status is invalid";
    
    public ApiMarketOrdersInvalidStatusException(final Error error) {
        super(error.setErrorText("Order status is invalid"));
    }
    
    public ApiMarketOrdersInvalidStatusException() {
        super(new Error().setErrorCode(ApiMarketOrdersInvalidStatusException.ERROR_CODE).setErrorText("Order status is invalid"));
    }
    
    static {
        ERROR_CODE = 1456;
    }
}
