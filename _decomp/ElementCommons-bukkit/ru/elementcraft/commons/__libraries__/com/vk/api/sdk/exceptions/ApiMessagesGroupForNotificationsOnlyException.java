// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesGroupForNotificationsOnlyException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Cannot write to notifications only groups";
    
    public ApiMessagesGroupForNotificationsOnlyException(final Error error) {
        super(error.setErrorText("Cannot write to notifications only groups"));
    }
    
    public ApiMessagesGroupForNotificationsOnlyException() {
        super(new Error().setErrorCode(ApiMessagesGroupForNotificationsOnlyException.ERROR_CODE).setErrorText("Cannot write to notifications only groups"));
    }
    
    static {
        ERROR_CODE = 985;
    }
}
