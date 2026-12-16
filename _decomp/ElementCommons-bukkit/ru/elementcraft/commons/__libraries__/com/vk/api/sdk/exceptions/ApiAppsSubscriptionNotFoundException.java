// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAppsSubscriptionNotFoundException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Subscription not found";
    
    public ApiAppsSubscriptionNotFoundException(final Error error) {
        super(error.setErrorText("Subscription not found"));
    }
    
    public ApiAppsSubscriptionNotFoundException() {
        super(new Error().setErrorCode(ApiAppsSubscriptionNotFoundException.ERROR_CODE).setErrorText("Subscription not found"));
    }
    
    static {
        ERROR_CODE = 1256;
    }
}
