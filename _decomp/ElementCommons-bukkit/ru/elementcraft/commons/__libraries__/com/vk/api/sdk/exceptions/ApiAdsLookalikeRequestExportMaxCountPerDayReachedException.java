// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAdsLookalikeRequestExportMaxCountPerDayReachedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Max count of lookalike request audience saves per day reached";
    
    public ApiAdsLookalikeRequestExportMaxCountPerDayReachedException(final Error error) {
        super(error.setErrorText("Max count of lookalike request audience saves per day reached"));
    }
    
    public ApiAdsLookalikeRequestExportMaxCountPerDayReachedException() {
        super(new Error().setErrorCode(ApiAdsLookalikeRequestExportMaxCountPerDayReachedException.ERROR_CODE).setErrorText("Max count of lookalike request audience saves per day reached"));
    }
    
    static {
        ERROR_CODE = 635;
    }
}
