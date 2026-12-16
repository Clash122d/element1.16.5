// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesCantChangeInviteLinkException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "You can't change invite link for this chat";
    
    public ApiMessagesCantChangeInviteLinkException(final Error error) {
        super(error.setErrorText("You can't change invite link for this chat"));
    }
    
    public ApiMessagesCantChangeInviteLinkException() {
        super(new Error().setErrorCode(ApiMessagesCantChangeInviteLinkException.ERROR_CODE).setErrorText("You can't change invite link for this chat"));
    }
    
    static {
        ERROR_CODE = 931;
    }
}
