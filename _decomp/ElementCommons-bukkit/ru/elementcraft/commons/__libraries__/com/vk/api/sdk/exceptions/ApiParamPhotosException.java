// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamPhotosException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid photos";
    
    public ApiParamPhotosException(final Error error) {
        super(error.setErrorText("Invalid photos"));
    }
    
    public ApiParamPhotosException() {
        super(new Error().setErrorCode(ApiParamPhotosException.ERROR_CODE).setErrorText("Invalid photos"));
    }
    
    static {
        ERROR_CODE = 122;
    }
}
