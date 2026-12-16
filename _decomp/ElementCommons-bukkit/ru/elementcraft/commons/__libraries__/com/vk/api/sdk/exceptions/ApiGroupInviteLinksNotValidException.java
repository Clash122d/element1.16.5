// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiGroupInviteLinksNotValidException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invite link is invalid - expired, deleted or not exists";
    
    public ApiGroupInviteLinksNotValidException(final Error error) {
        super(error.setErrorText("Invite link is invalid - expired, deleted or not exists"));
    }
    
    public ApiGroupInviteLinksNotValidException() {
        super(new Error().setErrorCode(ApiGroupInviteLinksNotValidException.ERROR_CODE).setErrorText("Invite link is invalid - expired, deleted or not exists"));
    }
    
    static {
        ERROR_CODE = 714;
    }
}
