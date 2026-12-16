// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketPhotosCropSizeTooLowException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Crop size is less than the minimum";
    
    public ApiMarketPhotosCropSizeTooLowException(final Error error) {
        super(error.setErrorText("Crop size is less than the minimum"));
    }
    
    public ApiMarketPhotosCropSizeTooLowException() {
        super(new Error().setErrorCode(ApiMarketPhotosCropSizeTooLowException.ERROR_CODE).setErrorText("Crop size is less than the minimum"));
    }
    
    static {
        ERROR_CODE = 1435;
    }
}
