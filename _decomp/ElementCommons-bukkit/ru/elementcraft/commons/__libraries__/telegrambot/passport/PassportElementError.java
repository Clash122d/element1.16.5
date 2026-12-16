// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

import java.io.Serializable;

public abstract class PassportElementError implements Serializable
{
    private static final long serialVersionUID = 0L;
    private final String source;
    private final String type;
    private final String message;
    
    public PassportElementError(final String source, final String type, final String message) {
        this.source = source;
        this.type = type;
        this.message = message;
    }
}
