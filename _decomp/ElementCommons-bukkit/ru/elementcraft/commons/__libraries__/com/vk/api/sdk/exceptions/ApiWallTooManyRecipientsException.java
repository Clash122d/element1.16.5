// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiWallTooManyRecipientsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many recipients";
    
    public ApiWallTooManyRecipientsException(final Error error) {
        super(error.setErrorText("Too many recipients"));
    }
    
    public ApiWallTooManyRecipientsException() {
        super(new Error().setErrorCode(ApiWallTooManyRecipientsException.ERROR_CODE).setErrorText("Too many recipients"));
    }
    
    static {
        ERROR_CODE = 220;
    }
}
