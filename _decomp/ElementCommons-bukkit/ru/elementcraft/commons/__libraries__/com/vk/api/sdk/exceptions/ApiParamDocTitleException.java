// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamDocTitleException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid document title";
    
    public ApiParamDocTitleException(final Error error) {
        super(error.setErrorText("Invalid document title"));
    }
    
    public ApiParamDocTitleException() {
        super(new Error().setErrorCode(ApiParamDocTitleException.ERROR_CODE).setErrorText("Invalid document title"));
    }
    
    static {
        ERROR_CODE = 1152;
    }
}
