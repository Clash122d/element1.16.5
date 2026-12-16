// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAlbumFullException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "This album is full";
    
    public ApiAlbumFullException(final Error error) {
        super(error.setErrorText("This album is full"));
    }
    
    public ApiAlbumFullException() {
        super(new Error().setErrorCode(ApiAlbumFullException.ERROR_CODE).setErrorText("This album is full"));
    }
    
    static {
        ERROR_CODE = 300;
    }
}
