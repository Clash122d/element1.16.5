// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiMessagesCantEditPinnedYetException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Can't edit pinned message yet";
    
    public ApiMessagesCantEditPinnedYetException(final Error error) {
        super(error.setErrorText("Can't edit pinned message yet"));
    }
    
    public ApiMessagesCantEditPinnedYetException() {
        super(new Error().setErrorCode(ApiMessagesCantEditPinnedYetException.ERROR_CODE).setErrorText("Can't edit pinned message yet"));
    }
    
    static {
        ERROR_CODE = 949;
    }
}
