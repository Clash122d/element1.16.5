// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class InlineQueryResultGame extends InlineQueryResult<InlineQueryResultGame> implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String game_short_name;
    
    public InlineQueryResultGame(final String id, final String gameShortName) {
        super("game", id);
        this.game_short_name = gameShortName;
    }
}
