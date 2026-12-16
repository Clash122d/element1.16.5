// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "One of the parameters specified was missing or invalid";
    
    public ApiParamException(final Error error) {
        super(error.setErrorText("One of the parameters specified was missing or invalid"));
    }
    
    public ApiParamException() {
        super(new Error().setErrorCode(ApiParamException.ERROR_CODE).setErrorText("One of the parameters specified was missing or invalid"));
    }
    
    static {
        ERROR_CODE = 100;
    }
}
