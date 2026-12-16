// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallAdsPostLimitReachedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many ads posts";
    
    public ApiWallAdsPostLimitReachedException(final Error error) {
        super(error.setErrorText("Too many ads posts"));
    }
    
    public ApiWallAdsPostLimitReachedException() {
        super(new Error().setErrorCode(ApiWallAdsPostLimitReachedException.ERROR_CODE).setErrorText("Too many ads posts"));
    }
    
    static {
        ERROR_CODE = 224;
    }
}
