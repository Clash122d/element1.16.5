// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.secondhotbar;

import lombok.Generated;
import ru.cwcode.tkach.locale.Message;

public enum HotbarState
{
    FIRST(new Message("<red>\u041f\u0435\u0440\u0432\u044b\u0439 \u0445\u043e\u0442\u0431\u0430\u0440 \u0430\u043a\u0442\u0438\u0432\u0438\u0440\u043e\u0432\u0430\u043d")), 
    SECOND(new Message("<green>§a\u0412\u0442\u043e\u0440\u043e\u0439 \u0445\u043e\u0442\u0431\u0430\u0440 \u0430\u043a\u0442\u0438\u0432\u0438\u0440\u043e\u0432\u0430\u043d"));
    
    private final Message activateMessage;
    
    public boolean isFirst() {
        return this == HotbarState.FIRST;
    }
    
    public boolean isSecond() {
        return this == HotbarState.SECOND;
    }
    
    public HotbarState getAnother() {
        return this.isFirst() ? HotbarState.SECOND : HotbarState.FIRST;
    }
    
    @Generated
    public Message getActivateMessage() {
        return this.activateMessage;
    }
    
    @Generated
    private HotbarState(final Message activateMessage) {
        this.activateMessage = activateMessage;
    }
}
