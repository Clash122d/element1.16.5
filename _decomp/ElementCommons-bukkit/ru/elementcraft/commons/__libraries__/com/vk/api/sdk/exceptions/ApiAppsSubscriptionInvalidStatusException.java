// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiAppsSubscriptionInvalidStatusException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Subscription is in invalid status";
    
    public ApiAppsSubscriptionInvalidStatusException(final Error error) {
        super(error.setErrorText("Subscription is in invalid status"));
    }
    
    public ApiAppsSubscriptionInvalidStatusException() {
        super(new Error().setErrorCode(ApiAppsSubscriptionInvalidStatusException.ERROR_CODE).setErrorText("Subscription is in invalid status"));
    }
    
    static {
        ERROR_CODE = 1257;
    }
}
