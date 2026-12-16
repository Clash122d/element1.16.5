// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAdsSpecificException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Some ads error occurs";
    
    public ApiAdsSpecificException(final Error error) {
        super(error.setErrorText("Some ads error occurs"));
    }
    
    public ApiAdsSpecificException() {
        super(new Error().setErrorCode(ApiAdsSpecificException.ERROR_CODE).setErrorText("Some ads error occurs"));
    }
    
    static {
        ERROR_CODE = 603;
    }
}
