// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamHashException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid hash";
    
    public ApiParamHashException(final Error error) {
        super(error.setErrorText("Invalid hash"));
    }
    
    public ApiParamHashException() {
        super(new Error().setErrorCode(ApiParamHashException.ERROR_CODE).setErrorText("Invalid hash"));
    }
    
    static {
        ERROR_CODE = 121;
    }
}
