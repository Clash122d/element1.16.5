// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesTooManyPostsException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Too many posts in messages";
    
    public ApiMessagesTooManyPostsException(final Error error) {
        super(error.setErrorText("Too many posts in messages"));
    }
    
    public ApiMessagesTooManyPostsException() {
        super(new Error().setErrorCode(ApiMessagesTooManyPostsException.ERROR_CODE).setErrorText("Too many posts in messages"));
    }
    
    static {
        ERROR_CODE = 940;
    }
}
