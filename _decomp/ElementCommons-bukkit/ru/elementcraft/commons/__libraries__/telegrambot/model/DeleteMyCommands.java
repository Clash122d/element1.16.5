// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import ru.elementcraft.commons.__libraries__.telegrambot.model.botcommandscope.BotCommandScope;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.request.BaseRequest;

@Deprecated
public class DeleteMyCommands extends BaseRequest<DeleteMyCommands, BaseResponse>
{
    public DeleteMyCommands() {
        super(BaseResponse.class);
    }
    
    public DeleteMyCommands scope(final BotCommandScope scope) {
        this.add("scope", scope);
        return this;
    }
    
    public DeleteMyCommands languageCode(final String languageCode) {
        this.add("language_code", languageCode);
        return this;
    }
}
