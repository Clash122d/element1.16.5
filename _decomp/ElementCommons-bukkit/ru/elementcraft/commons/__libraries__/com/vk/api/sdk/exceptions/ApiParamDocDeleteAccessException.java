// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamDocDeleteAccessException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Access to document deleting is denied";
    
    public ApiParamDocDeleteAccessException(final Error error) {
        super(error.setErrorText("Access to document deleting is denied"));
    }
    
    public ApiParamDocDeleteAccessException() {
        super(new Error().setErrorCode(ApiParamDocDeleteAccessException.ERROR_CODE).setErrorText("Access to document deleting is denied"));
    }
    
    static {
        ERROR_CODE = 1151;
    }
}
