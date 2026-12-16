// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public class SetMyShortDescription extends BaseRequest<SetMyDescription, BaseResponse>
{
    public SetMyShortDescription() {
        super(BaseResponse.class);
    }
    
    public SetMyShortDescription description(final String shortDescription) {
        this.add("short_description", shortDescription);
        return this;
    }
    
    public SetMyShortDescription languageCode(final String languageCode) {
        this.add("language_code", languageCode);
        return this;
    }
}
