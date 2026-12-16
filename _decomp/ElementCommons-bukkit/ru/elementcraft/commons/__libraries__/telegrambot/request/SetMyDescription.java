// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetMyDescription extends BaseRequest<SetMyDescription, BaseResponse>
{
    public SetMyDescription() {
        super(BaseResponse.class);
    }
    
    public SetMyDescription description(final String description) {
        this.add("description", description);
        return this;
    }
    
    public SetMyDescription languageCode(final String languageCode) {
        this.add("language_code", languageCode);
        return this;
    }
}
