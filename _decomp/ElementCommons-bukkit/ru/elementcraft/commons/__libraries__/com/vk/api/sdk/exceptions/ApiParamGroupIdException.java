// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamGroupIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid group id";
    
    public ApiParamGroupIdException(final Error error) {
        super(error.setErrorText("Invalid group id"));
    }
    
    public ApiParamGroupIdException() {
        super(new Error().setErrorCode(ApiParamGroupIdException.ERROR_CODE).setErrorText("Invalid group id"));
    }
    
    static {
        ERROR_CODE = 125;
    }
}
