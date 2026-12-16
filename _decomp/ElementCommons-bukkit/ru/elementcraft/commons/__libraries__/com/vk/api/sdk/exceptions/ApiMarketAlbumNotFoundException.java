// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketAlbumNotFoundException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Album not found";
    
    public ApiMarketAlbumNotFoundException(final Error error) {
        super(error.setErrorText("Album not found"));
    }
    
    public ApiMarketAlbumNotFoundException() {
        super(new Error().setErrorCode(ApiMarketAlbumNotFoundException.ERROR_CODE).setErrorText("Album not found"));
    }
    
    static {
        ERROR_CODE = 1402;
    }
}
