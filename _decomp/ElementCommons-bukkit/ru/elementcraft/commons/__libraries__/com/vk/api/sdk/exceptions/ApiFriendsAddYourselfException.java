// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiFriendsAddYourselfException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Cannot add user himself as friend";
    
    public ApiFriendsAddYourselfException(final Error error) {
        super(error.setErrorText("Cannot add user himself as friend"));
    }
    
    public ApiFriendsAddYourselfException() {
        super(new Error().setErrorCode(ApiFriendsAddYourselfException.ERROR_CODE).setErrorText("Cannot add user himself as friend"));
    }
    
    static {
        ERROR_CODE = 174;
    }
}
