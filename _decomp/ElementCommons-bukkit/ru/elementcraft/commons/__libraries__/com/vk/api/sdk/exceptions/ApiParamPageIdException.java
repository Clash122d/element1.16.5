// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamPageIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Page not found";
    
    public ApiParamPageIdException(final Error error) {
        super(error.setErrorText("Page not found"));
    }
    
    public ApiParamPageIdException() {
        super(new Error().setErrorCode(ApiParamPageIdException.ERROR_CODE).setErrorText("Page not found"));
    }
    
    static {
        ERROR_CODE = 140;
    }
}
