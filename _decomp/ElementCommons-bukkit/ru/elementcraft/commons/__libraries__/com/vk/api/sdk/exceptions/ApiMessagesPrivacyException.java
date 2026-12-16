// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesPrivacyException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't send messages to this user due to their privacy settings";
    
    public ApiMessagesPrivacyException(final Error error) {
        super(error.setErrorText("Can't send messages to this user due to their privacy settings"));
    }
    
    public ApiMessagesPrivacyException() {
        super(new Error().setErrorCode(ApiMessagesPrivacyException.ERROR_CODE).setErrorText("Can't send messages to this user due to their privacy settings"));
    }
    
    static {
        ERROR_CODE = 902;
    }
}
