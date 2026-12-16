// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallReplyOwnerFloodException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many replies";
    
    public ApiWallReplyOwnerFloodException(final Error error) {
        super(error.setErrorText("Too many replies"));
    }
    
    public ApiWallReplyOwnerFloodException() {
        super(new Error().setErrorCode(ApiWallReplyOwnerFloodException.ERROR_CODE).setErrorText("Too many replies"));
    }
    
    static {
        ERROR_CODE = 223;
    }
}
