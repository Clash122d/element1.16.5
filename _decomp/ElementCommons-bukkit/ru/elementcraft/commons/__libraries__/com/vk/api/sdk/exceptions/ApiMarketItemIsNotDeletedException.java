// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketItemIsNotDeletedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Item is not deleted";
    
    public ApiMarketItemIsNotDeletedException(final Error error) {
        super(error.setErrorText("Item is not deleted"));
    }
    
    public ApiMarketItemIsNotDeletedException() {
        super(new Error().setErrorCode(ApiMarketItemIsNotDeletedException.ERROR_CODE).setErrorText("Item is not deleted"));
    }
    
    static {
        ERROR_CODE = 1518;
    }
}
