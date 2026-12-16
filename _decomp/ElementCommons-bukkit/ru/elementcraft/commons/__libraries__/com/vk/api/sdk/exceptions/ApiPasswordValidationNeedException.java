// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiPasswordValidationNeedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Password validation needed";
    
    public ApiPasswordValidationNeedException(final Error error) {
        super(error.setErrorText("Password validation needed"));
    }
    
    public ApiPasswordValidationNeedException() {
        super(new Error().setErrorCode(ApiPasswordValidationNeedException.ERROR_CODE).setErrorText("Password validation needed"));
    }
    
    static {
        ERROR_CODE = 3302;
    }
}
