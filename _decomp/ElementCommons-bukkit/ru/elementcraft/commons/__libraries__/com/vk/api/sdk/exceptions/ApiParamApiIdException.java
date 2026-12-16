// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamApiIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid application API ID";
    
    public ApiParamApiIdException(final Error error) {
        super(error.setErrorText("Invalid application API ID"));
    }
    
    public ApiParamApiIdException() {
        super(new Error().setErrorCode(ApiParamApiIdException.ERROR_CODE).setErrorText("Invalid application API ID"));
    }
    
    static {
        ERROR_CODE = 101;
    }
}
