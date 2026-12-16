// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAlbumsLimitException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Albums number limit is reached";
    
    public ApiAlbumsLimitException(final Error error) {
        super(error.setErrorText("Albums number limit is reached"));
    }
    
    public ApiAlbumsLimitException() {
        super(new Error().setErrorCode(ApiAlbumsLimitException.ERROR_CODE).setErrorText("Albums number limit is reached"));
    }
    
    static {
        ERROR_CODE = 302;
    }
}
