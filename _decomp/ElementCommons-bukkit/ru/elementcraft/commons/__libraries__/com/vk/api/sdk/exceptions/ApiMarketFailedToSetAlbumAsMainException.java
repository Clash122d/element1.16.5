// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketFailedToSetAlbumAsMainException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Failed to set album as main";
    
    public ApiMarketFailedToSetAlbumAsMainException(final Error error) {
        super(error.setErrorText("Failed to set album as main"));
    }
    
    public ApiMarketFailedToSetAlbumAsMainException() {
        super(new Error().setErrorCode(ApiMarketFailedToSetAlbumAsMainException.ERROR_CODE).setErrorText("Failed to set album as main"));
    }
    
    static {
        ERROR_CODE = 1457;
    }
}
