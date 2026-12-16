// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesTooLongMessageException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Message is too long";
    
    public ApiMessagesTooLongMessageException(final Error error) {
        super(error.setErrorText("Message is too long"));
    }
    
    public ApiMessagesTooLongMessageException() {
        super(new Error().setErrorCode(ApiMessagesTooLongMessageException.ERROR_CODE).setErrorText("Message is too long"));
    }
    
    static {
        ERROR_CODE = 914;
    }
}
