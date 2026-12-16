// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiPhotoChangedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Original photo was changed";
    
    public ApiPhotoChangedException(final Error error) {
        super(error.setErrorText("Original photo was changed"));
    }
    
    public ApiPhotoChangedException() {
        super(new Error().setErrorCode(ApiPhotoChangedException.ERROR_CODE).setErrorText("Original photo was changed"));
    }
    
    static {
        ERROR_CODE = 1160;
    }
}
