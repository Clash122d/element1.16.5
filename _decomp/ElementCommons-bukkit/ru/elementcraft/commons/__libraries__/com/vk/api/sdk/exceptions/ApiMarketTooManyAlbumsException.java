// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketTooManyAlbumsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many albums";
    
    public ApiMarketTooManyAlbumsException(final Error error) {
        super(error.setErrorText("Too many albums"));
    }
    
    public ApiMarketTooManyAlbumsException() {
        super(new Error().setErrorCode(ApiMarketTooManyAlbumsException.ERROR_CODE).setErrorText("Too many albums"));
    }
    
    static {
        ERROR_CODE = 1407;
    }
}
