// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketFailedToUnsetAlbumAsMainException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Failed to unset album as main";
    
    public ApiMarketFailedToUnsetAlbumAsMainException(final Error error) {
        super(error.setErrorText("Failed to unset album as main"));
    }
    
    public ApiMarketFailedToUnsetAlbumAsMainException() {
        super(new Error().setErrorCode(ApiMarketFailedToUnsetAlbumAsMainException.ERROR_CODE).setErrorText("Failed to unset album as main"));
    }
    
    static {
        ERROR_CODE = 1458;
    }
}
