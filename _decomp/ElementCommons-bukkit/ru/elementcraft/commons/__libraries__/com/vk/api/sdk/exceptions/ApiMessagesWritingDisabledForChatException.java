// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesWritingDisabledForChatException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Writing is disabled for this chat";
    
    public ApiMessagesWritingDisabledForChatException(final Error error) {
        super(error.setErrorText("Writing is disabled for this chat"));
    }
    
    public ApiMessagesWritingDisabledForChatException() {
        super(new Error().setErrorCode(ApiMessagesWritingDisabledForChatException.ERROR_CODE).setErrorText("Writing is disabled for this chat"));
    }
    
    static {
        ERROR_CODE = 1012;
    }
}
