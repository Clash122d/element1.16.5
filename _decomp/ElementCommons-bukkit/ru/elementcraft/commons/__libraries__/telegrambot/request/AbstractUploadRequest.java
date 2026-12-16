// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import java.io.File;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public abstract class AbstractUploadRequest<T extends BaseRequest<T, R>, R extends BaseResponse> extends BaseRequest<T, R>
{
    private final boolean isMultipart;
    
    public AbstractUploadRequest(final Class<? extends R> responseClass, final String paramName, final Object data) {
        super(responseClass);
        if (data instanceof String) {
            this.isMultipart = false;
        }
        else if (data instanceof File) {
            this.isMultipart = true;
        }
        else {
            if (!(data instanceof byte[])) {
                throw new IllegalArgumentException("Sending data should be String, File or byte[]");
            }
            this.isMultipart = true;
        }
        this.add(paramName, data);
    }
    
    @Override
    public boolean isMultipart() {
        return this.isMultipart;
    }
}
