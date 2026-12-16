// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiPrettyCardsCardIsConnectedToPostException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Card is connected to post";
    
    public ApiPrettyCardsCardIsConnectedToPostException(final Error error) {
        super(error.setErrorText("Card is connected to post"));
    }
    
    public ApiPrettyCardsCardIsConnectedToPostException() {
        super(new Error().setErrorCode(ApiPrettyCardsCardIsConnectedToPostException.ERROR_CODE).setErrorText("Card is connected to post"));
    }
    
    static {
        ERROR_CODE = 1902;
    }
}
