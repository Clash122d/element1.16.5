// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesCantDeleteForAllException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't delete this message for everybody";
    
    public ApiMessagesCantDeleteForAllException(final Error error) {
        super(error.setErrorText("Can't delete this message for everybody"));
    }
    
    public ApiMessagesCantDeleteForAllException() {
        super(new Error().setErrorCode(ApiMessagesCantDeleteForAllException.ERROR_CODE).setErrorText("Can't delete this message for everybody"));
    }
    
    static {
        ERROR_CODE = 924;
    }
}
