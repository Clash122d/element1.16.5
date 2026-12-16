// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAccessAlbumException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access denied";
    
    public ApiAccessAlbumException(final Error error) {
        super(error.setErrorText("Access denied"));
    }
    
    public ApiAccessAlbumException() {
        super(new Error().setErrorCode(ApiAccessAlbumException.ERROR_CODE).setErrorText("Access denied"));
    }
    
    static {
        ERROR_CODE = 200;
    }
}
