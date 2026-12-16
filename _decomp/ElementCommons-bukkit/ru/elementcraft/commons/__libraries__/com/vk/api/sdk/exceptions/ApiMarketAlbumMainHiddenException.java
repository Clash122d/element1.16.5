// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketAlbumMainHiddenException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Main album can not be hidden";
    
    public ApiMarketAlbumMainHiddenException(final Error error) {
        super(error.setErrorText("Main album can not be hidden"));
    }
    
    public ApiMarketAlbumMainHiddenException() {
        super(new Error().setErrorCode(ApiMarketAlbumMainHiddenException.ERROR_CODE).setErrorText("Main album can not be hidden"));
    }
    
    static {
        ERROR_CODE = 1446;
    }
}
