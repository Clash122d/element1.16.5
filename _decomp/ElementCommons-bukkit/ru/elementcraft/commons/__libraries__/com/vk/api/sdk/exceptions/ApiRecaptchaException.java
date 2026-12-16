// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiRecaptchaException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Recaptcha needed";
    
    public ApiRecaptchaException(final Error error) {
        super(error.setErrorText("Recaptcha needed"));
    }
    
    public ApiRecaptchaException() {
        super(new Error().setErrorCode(ApiRecaptchaException.ERROR_CODE).setErrorText("Recaptcha needed"));
    }
    
    static {
        ERROR_CODE = 3300;
    }
}
