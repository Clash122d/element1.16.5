// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketTooManyItemsInAlbumException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many items in album";
    
    public ApiMarketTooManyItemsInAlbumException(final Error error) {
        super(error.setErrorText("Too many items in album"));
    }
    
    public ApiMarketTooManyItemsInAlbumException() {
        super(new Error().setErrorCode(ApiMarketTooManyItemsInAlbumException.ERROR_CODE).setErrorText("Too many items in album"));
    }
    
    static {
        ERROR_CODE = 1406;
    }
}
