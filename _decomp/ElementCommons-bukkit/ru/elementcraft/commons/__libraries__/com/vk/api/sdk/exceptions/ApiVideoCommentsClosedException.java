// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiVideoCommentsClosedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Comments for this video are closed";
    
    public ApiVideoCommentsClosedException(final Error error) {
        super(error.setErrorText("Comments for this video are closed"));
    }
    
    public ApiVideoCommentsClosedException() {
        super(new Error().setErrorCode(ApiVideoCommentsClosedException.ERROR_CODE).setErrorText("Comments for this video are closed"));
    }
    
    static {
        ERROR_CODE = 801;
    }
}
