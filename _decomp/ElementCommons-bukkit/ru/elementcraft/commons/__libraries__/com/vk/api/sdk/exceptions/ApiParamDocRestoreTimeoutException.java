// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiParamDocRestoreTimeoutException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Document was deleted too long ago";
    
    public ApiParamDocRestoreTimeoutException(final Error error) {
        super(error.setErrorText("Document was deleted too long ago"));
    }
    
    public ApiParamDocRestoreTimeoutException() {
        super(new Error().setErrorCode(ApiParamDocRestoreTimeoutException.ERROR_CODE).setErrorText("Document was deleted too long ago"));
    }
    
    static {
        ERROR_CODE = 1155;
    }
}
