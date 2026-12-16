// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesCantSeeInviteLinkException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "You can't see invite link for this chat";
    
    public ApiMessagesCantSeeInviteLinkException(final Error error) {
        super(error.setErrorText("You can't see invite link for this chat"));
    }
    
    public ApiMessagesCantSeeInviteLinkException() {
        super(new Error().setErrorCode(ApiMessagesCantSeeInviteLinkException.ERROR_CODE).setErrorText("You can't see invite link for this chat"));
    }
    
    static {
        ERROR_CODE = 919;
    }
}
