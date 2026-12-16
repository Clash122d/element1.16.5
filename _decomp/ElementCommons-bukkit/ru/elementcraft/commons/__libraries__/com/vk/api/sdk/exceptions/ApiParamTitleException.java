// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamTitleException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid title";
    
    public ApiParamTitleException(final Error error) {
        super(error.setErrorText("Invalid title"));
    }
    
    public ApiParamTitleException() {
        super(new Error().setErrorCode(ApiParamTitleException.ERROR_CODE).setErrorText("Invalid title"));
    }
    
    static {
        ERROR_CODE = 119;
    }
}
