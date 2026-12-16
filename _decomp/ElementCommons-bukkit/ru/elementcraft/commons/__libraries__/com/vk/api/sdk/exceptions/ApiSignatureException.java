// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiSignatureException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Incorrect signature";
    
    public ApiSignatureException(final Error error) {
        super(error.setErrorText("Incorrect signature"));
    }
    
    public ApiSignatureException() {
        super(new Error().setErrorCode(ApiSignatureException.ERROR_CODE).setErrorText("Incorrect signature"));
    }
    
    static {
        ERROR_CODE = 4;
    }
}
