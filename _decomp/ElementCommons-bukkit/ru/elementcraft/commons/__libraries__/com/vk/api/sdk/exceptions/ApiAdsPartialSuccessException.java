// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAdsPartialSuccessException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Some part of the request has not been completed";
    
    public ApiAdsPartialSuccessException(final Error error) {
        super(error.setErrorText("Some part of the request has not been completed"));
    }
    
    public ApiAdsPartialSuccessException() {
        super(new Error().setErrorCode(ApiAdsPartialSuccessException.ERROR_CODE).setErrorText("Some part of the request has not been completed"));
    }
    
    static {
        ERROR_CODE = 602;
    }
}
