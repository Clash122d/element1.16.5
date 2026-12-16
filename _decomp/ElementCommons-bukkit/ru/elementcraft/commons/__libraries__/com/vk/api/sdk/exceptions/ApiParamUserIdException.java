// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamUserIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid user id";
    
    public ApiParamUserIdException(final Error error) {
        super(error.setErrorText("Invalid user id"));
    }
    
    public ApiParamUserIdException() {
        super(new Error().setErrorCode(ApiParamUserIdException.ERROR_CODE).setErrorText("Invalid user id"));
    }
    
    static {
        ERROR_CODE = 113;
    }
}
