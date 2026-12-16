// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallCheckLinkCantDetermineSourceException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Specified link is incorrect (can't find source)";
    
    public ApiWallCheckLinkCantDetermineSourceException(final Error error) {
        super(error.setErrorText("Specified link is incorrect (can't find source)"));
    }
    
    public ApiWallCheckLinkCantDetermineSourceException() {
        super(new Error().setErrorCode(ApiWallCheckLinkCantDetermineSourceException.ERROR_CODE).setErrorText("Specified link is incorrect (can't find source)"));
    }
    
    static {
        ERROR_CODE = 3102;
    }
}
