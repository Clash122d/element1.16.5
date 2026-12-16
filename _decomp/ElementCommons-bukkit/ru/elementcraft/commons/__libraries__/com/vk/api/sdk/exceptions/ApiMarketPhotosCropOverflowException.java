// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketPhotosCropOverflowException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Crop bottom right corner is outside of the image";
    
    public ApiMarketPhotosCropOverflowException(final Error error) {
        super(error.setErrorText("Crop bottom right corner is outside of the image"));
    }
    
    public ApiMarketPhotosCropOverflowException() {
        super(new Error().setErrorCode(ApiMarketPhotosCropOverflowException.ERROR_CODE).setErrorText("Crop bottom right corner is outside of the image"));
    }
    
    static {
        ERROR_CODE = 1434;
    }
}
