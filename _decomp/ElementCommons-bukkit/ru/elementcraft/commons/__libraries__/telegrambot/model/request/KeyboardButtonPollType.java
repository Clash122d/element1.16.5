// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import ru.elementcraft.commons.__libraries__.telegrambot.model.Poll;
import java.io.Serializable;

public class KeyboardButtonPollType implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String type;
    
    public KeyboardButtonPollType() {
    }
    
    public KeyboardButtonPollType(final String type) {
        this.type = type;
    }
    
    public KeyboardButtonPollType(final Poll.Type type) {
        this(type.name());
    }
}
