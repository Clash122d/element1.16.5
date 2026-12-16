// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiFriendsListLimitException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Reached the maximum number of lists";
    
    public ApiFriendsListLimitException(final Error error) {
        super(error.setErrorText("Reached the maximum number of lists"));
    }
    
    public ApiFriendsListLimitException() {
        super(new Error().setErrorCode(ApiFriendsListLimitException.ERROR_CODE).setErrorText("Reached the maximum number of lists"));
    }
    
    static {
        ERROR_CODE = 173;
    }
}
