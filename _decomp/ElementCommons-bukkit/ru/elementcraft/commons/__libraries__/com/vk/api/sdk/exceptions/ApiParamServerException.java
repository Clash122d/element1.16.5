// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamServerException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid server";
    
    public ApiParamServerException(final Error error) {
        super(error.setErrorText("Invalid server"));
    }
    
    public ApiParamServerException() {
        super(new Error().setErrorCode(ApiParamServerException.ERROR_CODE).setErrorText("Invalid server"));
    }
    
    static {
        ERROR_CODE = 118;
    }
}
