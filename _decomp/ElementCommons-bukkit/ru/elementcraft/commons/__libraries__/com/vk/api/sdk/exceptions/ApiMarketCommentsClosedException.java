// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMarketCommentsClosedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Comments for this market are closed";
    
    public ApiMarketCommentsClosedException(final Error error) {
        super(error.setErrorText("Comments for this market are closed"));
    }
    
    public ApiMarketCommentsClosedException() {
        super(new Error().setErrorCode(ApiMarketCommentsClosedException.ERROR_CODE).setErrorText("Comments for this market are closed"));
    }
    
    static {
        ERROR_CODE = 1401;
    }
}
