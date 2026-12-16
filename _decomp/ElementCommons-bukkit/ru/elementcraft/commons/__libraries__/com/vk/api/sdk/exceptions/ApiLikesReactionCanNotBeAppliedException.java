// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiLikesReactionCanNotBeAppliedException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Reaction can not be applied to the object";
    
    public ApiLikesReactionCanNotBeAppliedException(final Error error) {
        super(error.setErrorText("Reaction can not be applied to the object"));
    }
    
    public ApiLikesReactionCanNotBeAppliedException() {
        super(new Error().setErrorCode(ApiLikesReactionCanNotBeAppliedException.ERROR_CODE).setErrorText("Reaction can not be applied to the object"));
    }
    
    static {
        ERROR_CODE = 232;
    }
}
