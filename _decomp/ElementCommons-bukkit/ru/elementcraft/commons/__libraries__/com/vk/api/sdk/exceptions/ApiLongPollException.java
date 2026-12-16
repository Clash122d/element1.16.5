// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiLongPollException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "LongPoll is not available for this group";
    
    public ApiLongPollException(final Error error) {
        super(error);
    }
    
    static {
        ERROR_CODE = 2100;
    }
}
