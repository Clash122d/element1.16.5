// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiPrettyCardsCardNotFoundException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Card not found";
    
    public ApiPrettyCardsCardNotFoundException(final Error error) {
        super(error.setErrorText("Card not found"));
    }
    
    public ApiPrettyCardsCardNotFoundException() {
        super(new Error().setErrorCode(ApiPrettyCardsCardNotFoundException.ERROR_CODE).setErrorText("Card not found"));
    }
    
    static {
        ERROR_CODE = 1900;
    }
}
