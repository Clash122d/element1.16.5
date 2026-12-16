// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesChatUserNotInChatException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "User not found in chat";
    
    public ApiMessagesChatUserNotInChatException(final Error error) {
        super(error.setErrorText("User not found in chat"));
    }
    
    public ApiMessagesChatUserNotInChatException() {
        super(new Error().setErrorCode(ApiMessagesChatUserNotInChatException.ERROR_CODE).setErrorText("User not found in chat"));
    }
    
    static {
        ERROR_CODE = 935;
    }
}
