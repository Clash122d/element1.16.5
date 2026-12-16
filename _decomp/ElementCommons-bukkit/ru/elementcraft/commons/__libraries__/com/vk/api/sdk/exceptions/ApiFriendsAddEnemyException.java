// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiFriendsAddEnemyException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Cannot add this user to friends as you put him on blacklist";
    
    public ApiFriendsAddEnemyException(final Error error) {
        super(error.setErrorText("Cannot add this user to friends as you put him on blacklist"));
    }
    
    public ApiFriendsAddEnemyException() {
        super(new Error().setErrorCode(ApiFriendsAddEnemyException.ERROR_CODE).setErrorText("Cannot add this user to friends as you put him on blacklist"));
    }
    
    static {
        ERROR_CODE = 176;
    }
}
