// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAdsObjectDeletedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Object deleted";
    
    public ApiAdsObjectDeletedException(final Error error) {
        super(error.setErrorText("Object deleted"));
    }
    
    public ApiAdsObjectDeletedException() {
        super(new Error().setErrorCode(ApiAdsObjectDeletedException.ERROR_CODE).setErrorText("Object deleted"));
    }
    
    static {
        ERROR_CODE = 629;
    }
}
