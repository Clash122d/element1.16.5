// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMethodDisabledException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "This method was disabled";
    
    public ApiMethodDisabledException(final Error error) {
        super(error.setErrorText("This method was disabled"));
    }
    
    public ApiMethodDisabledException() {
        super(new Error().setErrorCode(ApiMethodDisabledException.ERROR_CODE).setErrorText("This method was disabled"));
    }
    
    static {
        ERROR_CODE = 23;
    }
}
