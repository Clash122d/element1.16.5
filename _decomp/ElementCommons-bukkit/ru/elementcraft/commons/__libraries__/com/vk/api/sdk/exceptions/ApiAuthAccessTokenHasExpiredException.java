// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAuthAccessTokenHasExpiredException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access token has expired";
    
    public ApiAuthAccessTokenHasExpiredException(final Error error) {
        super(error.setErrorText("Access token has expired"));
    }
    
    public ApiAuthAccessTokenHasExpiredException() {
        super(new Error().setErrorCode(ApiAuthAccessTokenHasExpiredException.ERROR_CODE).setErrorText("Access token has expired"));
    }
    
    static {
        ERROR_CODE = 1117;
    }
}
