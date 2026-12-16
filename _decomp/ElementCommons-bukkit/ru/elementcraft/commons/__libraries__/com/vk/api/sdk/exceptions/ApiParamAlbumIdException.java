// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamAlbumIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid album id";
    
    public ApiParamAlbumIdException(final Error error) {
        super(error.setErrorText("Invalid album id"));
    }
    
    public ApiParamAlbumIdException() {
        super(new Error().setErrorCode(ApiParamAlbumIdException.ERROR_CODE).setErrorText("Invalid album id"));
    }
    
    static {
        ERROR_CODE = 114;
    }
}
