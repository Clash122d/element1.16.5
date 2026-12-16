// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamDocAccessException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to document is denied";
    
    public ApiParamDocAccessException(final Error error) {
        super(error.setErrorText("Access to document is denied"));
    }
    
    public ApiParamDocAccessException() {
        super(new Error().setErrorCode(ApiParamDocAccessException.ERROR_CODE).setErrorText("Access to document is denied"));
    }
    
    static {
        ERROR_CODE = 1153;
    }
}
