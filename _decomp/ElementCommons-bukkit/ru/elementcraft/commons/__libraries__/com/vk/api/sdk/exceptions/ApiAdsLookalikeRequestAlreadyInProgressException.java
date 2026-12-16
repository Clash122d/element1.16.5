// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAdsLookalikeRequestAlreadyInProgressException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Lookalike request with same source already in progress";
    
    public ApiAdsLookalikeRequestAlreadyInProgressException(final Error error) {
        super(error.setErrorText("Lookalike request with same source already in progress"));
    }
    
    public ApiAdsLookalikeRequestAlreadyInProgressException() {
        super(new Error().setErrorCode(ApiAdsLookalikeRequestAlreadyInProgressException.ERROR_CODE).setErrorText("Lookalike request with same source already in progress"));
    }
    
    static {
        ERROR_CODE = 630;
    }
}
