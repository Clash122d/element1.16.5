// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesGroupPeerAccessException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Your community can't interact with this peer";
    
    public ApiMessagesGroupPeerAccessException(final Error error) {
        super(error.setErrorText("Your community can't interact with this peer"));
    }
    
    public ApiMessagesGroupPeerAccessException() {
        super(new Error().setErrorCode(ApiMessagesGroupPeerAccessException.ERROR_CODE).setErrorText("Your community can't interact with this peer"));
    }
    
    static {
        ERROR_CODE = 932;
    }
}
