// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiFriendsAddInEnemyException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Cannot add this user to friends as they have put you on their blacklist";
    
    public ApiFriendsAddInEnemyException(final Error error) {
        super(error.setErrorText("Cannot add this user to friends as they have put you on their blacklist"));
    }
    
    public ApiFriendsAddInEnemyException() {
        super(new Error().setErrorCode(ApiFriendsAddInEnemyException.ERROR_CODE).setErrorText("Cannot add this user to friends as they have put you on their blacklist"));
    }
    
    static {
        ERROR_CODE = 175;
    }
}
