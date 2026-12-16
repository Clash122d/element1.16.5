// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketItemAlreadyAddedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Item already added to album";
    
    public ApiMarketItemAlreadyAddedException(final Error error) {
        super(error.setErrorText("Item already added to album"));
    }
    
    public ApiMarketItemAlreadyAddedException() {
        super(new Error().setErrorCode(ApiMarketItemAlreadyAddedException.ERROR_CODE).setErrorText("Item already added to album"));
    }
    
    static {
        ERROR_CODE = 1404;
    }
}
