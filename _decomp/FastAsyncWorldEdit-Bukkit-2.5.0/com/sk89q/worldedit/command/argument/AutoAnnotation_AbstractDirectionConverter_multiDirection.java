// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.argument;

import java.io.Serializable;
import com.sk89q.worldedit.internal.annotation.MultiDirection;

final class AutoAnnotation_AbstractDirectionConverter_multiDirection implements MultiDirection, Serializable
{
    private static final long serialVersionUID = 231310279470082624L;
    private final boolean includeDiagonals;
    
    AutoAnnotation_AbstractDirectionConverter_multiDirection(final boolean includeDiagonals) {
        this.includeDiagonals = includeDiagonals;
    }
    
    @Override
    public Class<? extends MultiDirection> annotationType() {
        return MultiDirection.class;
    }
    
    @Override
    public boolean includeDiagonals() {
        return this.includeDiagonals;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("@com.sk89q.worldedit.internal.annotation.MultiDirection(");
        sb.append("includeDiagonals=");
        sb.append(this.includeDiagonals);
        return sb.append(')').toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof final MultiDirection that) {
            return this.includeDiagonals == that.includeDiagonals();
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return 0x5949F7EA ^ (this.includeDiagonals ? 1231 : 1237);
    }
}
