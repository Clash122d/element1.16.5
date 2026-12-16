// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesContactNotFoundException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Contact not found";
    
    public ApiMessagesContactNotFoundException(final Error error) {
        super(error.setErrorText("Contact not found"));
    }
    
    public ApiMessagesContactNotFoundException() {
        super(new Error().setErrorCode(ApiMessagesContactNotFoundException.ERROR_CODE).setErrorText("Contact not found"));
    }
    
    static {
        ERROR_CODE = 936;
    }
}
