// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamPhotoException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid photo";
    
    public ApiParamPhotoException(final Error error) {
        super(error.setErrorText("Invalid photo"));
    }
    
    public ApiParamPhotoException() {
        super(new Error().setErrorCode(ApiParamPhotoException.ERROR_CODE).setErrorText("Invalid photo"));
    }
    
    static {
        ERROR_CODE = 129;
    }
}
