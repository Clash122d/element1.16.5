// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAuthAnonymousTokenHasExpiredException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Anonymous token has expired";
    
    public ApiAuthAnonymousTokenHasExpiredException(final Error error) {
        super(error.setErrorText("Anonymous token has expired"));
    }
    
    public ApiAuthAnonymousTokenHasExpiredException() {
        super(new Error().setErrorCode(ApiAuthAnonymousTokenHasExpiredException.ERROR_CODE).setErrorText("Anonymous token has expired"));
    }
    
    static {
        ERROR_CODE = 1114;
    }
}
