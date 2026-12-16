// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiCaptchaException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Captcha needed";
    
    public ApiCaptchaException(final Error error) {
        super(error.setErrorText("Captcha needed"));
    }
    
    public ApiCaptchaException() {
        super(new Error().setErrorCode(ApiCaptchaException.ERROR_CODE).setErrorText("Captcha needed"));
    }
    
    static {
        ERROR_CODE = 14;
    }
}
