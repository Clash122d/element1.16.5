// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAuthAnonymousTokenIpMismatchException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Anonymous token ip mismatch";
    
    public ApiAuthAnonymousTokenIpMismatchException(final Error error) {
        super(error.setErrorText("Anonymous token ip mismatch"));
    }
    
    public ApiAuthAnonymousTokenIpMismatchException() {
        super(new Error().setErrorCode(ApiAuthAnonymousTokenIpMismatchException.ERROR_CODE).setErrorText("Anonymous token ip mismatch"));
    }
    
    static {
        ERROR_CODE = 1118;
    }
}
