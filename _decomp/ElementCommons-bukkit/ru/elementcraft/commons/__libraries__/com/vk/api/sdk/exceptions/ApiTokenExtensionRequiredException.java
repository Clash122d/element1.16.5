// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiTokenExtensionRequiredException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Token extension required";
    
    public ApiTokenExtensionRequiredException(final Error error) {
        super(error.setErrorText("Token extension required"));
    }
    
    public ApiTokenExtensionRequiredException() {
        super(new Error().setErrorCode(ApiTokenExtensionRequiredException.ERROR_CODE).setErrorText("Token extension required"));
    }
    
    static {
        ERROR_CODE = 3609;
    }
}
