// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesCantPinExpiringMessageException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Cannot pin an expiring message";
    
    public ApiMessagesCantPinExpiringMessageException(final Error error) {
        super(error.setErrorText("Cannot pin an expiring message"));
    }
    
    public ApiMessagesCantPinExpiringMessageException() {
        super(new Error().setErrorCode(ApiMessagesCantPinExpiringMessageException.ERROR_CODE).setErrorText("Cannot pin an expiring message"));
    }
    
    static {
        ERROR_CODE = 970;
    }
}
