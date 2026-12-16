// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiOtpValidationNeedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Otp app validation needed";
    
    public ApiOtpValidationNeedException(final Error error) {
        super(error.setErrorText("Otp app validation needed"));
    }
    
    public ApiOtpValidationNeedException() {
        super(new Error().setErrorCode(ApiOtpValidationNeedException.ERROR_CODE).setErrorText("Otp app validation needed"));
    }
    
    static {
        ERROR_CODE = 3303;
    }
}
