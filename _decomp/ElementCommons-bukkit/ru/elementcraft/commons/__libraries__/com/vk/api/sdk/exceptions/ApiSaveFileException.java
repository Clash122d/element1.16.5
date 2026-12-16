// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions;

import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.base.Error;

public class ApiSaveFileException extends ApiException
{
    public static final Integer ERROR_CODE;
    public static final String ERROR_DESCRIPTION = "Couldn't save file";
    
    public ApiSaveFileException(final Error error) {
        super(error.setErrorText("Couldn't save file"));
    }
    
    public ApiSaveFileException() {
        super(new Error().setErrorCode(ApiSaveFileException.ERROR_CODE).setErrorText("Couldn't save file"));
    }
    
    static {
        ERROR_CODE = 105;
    }
}
