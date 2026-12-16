// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiDisabledException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Application is disabled. Enable your application or use test mode";
    
    public ApiDisabledException(final Error error) {
        super(error.setErrorText("Application is disabled. Enable your application or use test mode"));
    }
    
    public ApiDisabledException() {
        super(new Error().setErrorCode(ApiDisabledException.ERROR_CODE).setErrorText("Application is disabled. Enable your application or use test mode"));
    }
    
    static {
        ERROR_CODE = 2;
    }
}
