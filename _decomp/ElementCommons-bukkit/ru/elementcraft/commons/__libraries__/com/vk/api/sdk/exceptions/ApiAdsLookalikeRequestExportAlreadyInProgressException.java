// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAdsLookalikeRequestExportAlreadyInProgressException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Lookalike request audience save already in progress";
    
    public ApiAdsLookalikeRequestExportAlreadyInProgressException(final Error error) {
        super(error.setErrorText("Lookalike request audience save already in progress"));
    }
    
    public ApiAdsLookalikeRequestExportAlreadyInProgressException() {
        super(new Error().setErrorCode(ApiAdsLookalikeRequestExportAlreadyInProgressException.ERROR_CODE).setErrorText("Lookalike request audience save already in progress"));
    }
    
    static {
        ERROR_CODE = 634;
    }
}
