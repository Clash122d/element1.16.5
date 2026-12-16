// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesMemberAccessToGroupDeniedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't add user to chat, because user has no access to group";
    
    public ApiMessagesMemberAccessToGroupDeniedException(final Error error) {
        super(error.setErrorText("Can't add user to chat, because user has no access to group"));
    }
    
    public ApiMessagesMemberAccessToGroupDeniedException() {
        super(new Error().setErrorCode(ApiMessagesMemberAccessToGroupDeniedException.ERROR_CODE).setErrorText("Can't add user to chat, because user has no access to group"));
    }
    
    static {
        ERROR_CODE = 947;
    }
}
