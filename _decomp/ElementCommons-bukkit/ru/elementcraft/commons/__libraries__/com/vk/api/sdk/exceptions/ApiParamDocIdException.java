// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamDocIdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Invalid document id";
    
    public ApiParamDocIdException(final Error error) {
        super(error.setErrorText("Invalid document id"));
    }
    
    public ApiParamDocIdException() {
        super(new Error().setErrorCode(ApiParamDocIdException.ERROR_CODE).setErrorText("Invalid document id"));
    }
    
    static {
        ERROR_CODE = 1150;
    }
}
