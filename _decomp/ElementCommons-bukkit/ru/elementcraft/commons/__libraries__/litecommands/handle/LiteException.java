// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.handle;

import ru.elementcraft.commons.__libraries__.litecommands.command.InvalidUsage;

public class LiteException extends RuntimeException
{
    private final Object result;
    
    public LiteException(final Object result) {
        this.result = result;
    }
    
    public Object getResult() {
        return this.result;
    }
    
    public static LiteException newInvalidUsage() {
        return new LiteException(InvalidUsage.INSTANCE);
    }
}
