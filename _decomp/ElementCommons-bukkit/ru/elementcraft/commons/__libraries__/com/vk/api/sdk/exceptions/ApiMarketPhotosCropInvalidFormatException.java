// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketPhotosCropInvalidFormatException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid image crop format";
    
    public ApiMarketPhotosCropInvalidFormatException(final Error error) {
        super(error.setErrorText("Invalid image crop format"));
    }
    
    public ApiMarketPhotosCropInvalidFormatException() {
        super(new Error().setErrorCode(ApiMarketPhotosCropInvalidFormatException.ERROR_CODE).setErrorText("Invalid image crop format"));
    }
    
    static {
        ERROR_CODE = 1433;
    }
}
