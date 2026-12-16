// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.jchronic.handlers;

public class HandlerTypePattern extends HandlerPattern
{
    private Handler.HandlerType _type;
    
    public HandlerTypePattern(final Handler.HandlerType type) {
        this(type, false);
    }
    
    public HandlerTypePattern(final Handler.HandlerType type, final boolean optional) {
        super(optional);
        this._type = type;
    }
    
    public Handler.HandlerType getType() {
        return this._type;
    }
}
