// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetMyName extends BaseRequest<SetMyName, BaseResponse>
{
    public SetMyName() {
        super(BaseResponse.class);
    }
    
    public SetMyName name(final String name) {
        this.add("name", name);
        return this;
    }
    
    public SetMyName languageCode(final String languageCode) {
        this.add("language_code", languageCode);
        return this;
    }
}
