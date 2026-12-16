// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiLimitsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Out of limits";
    
    public ApiLimitsException(final Error error) {
        super(error.setErrorText("Out of limits"));
    }
    
    public ApiLimitsException() {
        super(new Error().setErrorCode(ApiLimitsException.ERROR_CODE).setErrorText("Out of limits"));
    }
    
    static {
        ERROR_CODE = 103;
    }
}
