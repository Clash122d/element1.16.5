// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketOrdersNoCartItemsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Cart is empty";
    
    public ApiMarketOrdersNoCartItemsException(final Error error) {
        super(error.setErrorText("Cart is empty"));
    }
    
    public ApiMarketOrdersNoCartItemsException() {
        super(new Error().setErrorCode(ApiMarketOrdersNoCartItemsException.ERROR_CODE).setErrorText("Cart is empty"));
    }
    
    static {
        ERROR_CODE = 1427;
    }
}
