// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallAdsPublishedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Advertisement post was recently added";
    
    public ApiWallAdsPublishedException(final Error error) {
        super(error.setErrorText("Advertisement post was recently added"));
    }
    
    public ApiWallAdsPublishedException() {
        super(new Error().setErrorCode(ApiWallAdsPublishedException.ERROR_CODE).setErrorText("Advertisement post was recently added"));
    }
    
    static {
        ERROR_CODE = 219;
    }
}
