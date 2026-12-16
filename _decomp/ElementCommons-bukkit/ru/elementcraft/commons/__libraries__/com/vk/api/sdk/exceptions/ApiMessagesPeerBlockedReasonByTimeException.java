// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesPeerBlockedReasonByTimeException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't send message, reply timed out";
    
    public ApiMessagesPeerBlockedReasonByTimeException(final Error error) {
        super(error.setErrorText("Can't send message, reply timed out"));
    }
    
    public ApiMessagesPeerBlockedReasonByTimeException() {
        super(new Error().setErrorCode(ApiMessagesPeerBlockedReasonByTimeException.ERROR_CODE).setErrorText("Can't send message, reply timed out"));
    }
    
    static {
        ERROR_CODE = 950;
    }
}
