// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAdsLookalikeRequestExportRetargetingGroupLimitException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Max count of retargeting groups reached";
    
    public ApiAdsLookalikeRequestExportRetargetingGroupLimitException(final Error error) {
        super(error.setErrorText("Max count of retargeting groups reached"));
    }
    
    public ApiAdsLookalikeRequestExportRetargetingGroupLimitException() {
        super(new Error().setErrorCode(ApiAdsLookalikeRequestExportRetargetingGroupLimitException.ERROR_CODE).setErrorText("Max count of retargeting groups reached"));
    }
    
    static {
        ERROR_CODE = 636;
    }
}
