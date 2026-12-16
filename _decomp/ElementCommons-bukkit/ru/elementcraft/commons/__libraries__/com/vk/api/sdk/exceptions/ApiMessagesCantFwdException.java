// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesCantFwdException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't forward these messages";
    
    public ApiMessagesCantFwdException(final Error error) {
        super(error.setErrorText("Can't forward these messages"));
    }
    
    public ApiMessagesCantFwdException() {
        super(new Error().setErrorCode(ApiMessagesCantFwdException.ERROR_CODE).setErrorText("Can't forward these messages"));
    }
    
    static {
        ERROR_CODE = 921;
    }
}
