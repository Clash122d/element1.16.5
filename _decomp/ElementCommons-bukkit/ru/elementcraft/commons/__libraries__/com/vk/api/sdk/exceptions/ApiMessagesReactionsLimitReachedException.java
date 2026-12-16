// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesReactionsLimitReachedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Reactions limit for this message has been reached";
    
    public ApiMessagesReactionsLimitReachedException(final Error error) {
        super(error.setErrorText("Reactions limit for this message has been reached"));
    }
    
    public ApiMessagesReactionsLimitReachedException() {
        super(new Error().setErrorCode(ApiMessagesReactionsLimitReachedException.ERROR_CODE).setErrorText("Reactions limit for this message has been reached"));
    }
    
    static {
        ERROR_CODE = 1011;
    }
}
