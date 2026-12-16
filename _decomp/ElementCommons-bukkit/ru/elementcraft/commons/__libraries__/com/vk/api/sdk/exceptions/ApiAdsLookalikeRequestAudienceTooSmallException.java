// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAdsLookalikeRequestAudienceTooSmallException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Given audience is too small";
    
    public ApiAdsLookalikeRequestAudienceTooSmallException(final Error error) {
        super(error.setErrorText("Given audience is too small"));
    }
    
    public ApiAdsLookalikeRequestAudienceTooSmallException() {
        super(new Error().setErrorCode(ApiAdsLookalikeRequestAudienceTooSmallException.ERROR_CODE).setErrorText("Given audience is too small"));
    }
    
    static {
        ERROR_CODE = 632;
    }
}
