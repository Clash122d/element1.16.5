// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.io.Serializable;

public final class Position implements Serializable
{
    @NotNull
    public static final Companion Companion;
    private final int line;
    private final int column;
    @NotNull
    private static final Position NO_POSITION;
    
    public Position(final int line, final int column) {
        this.line = line;
        this.column = column;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Position(line=" + this.line + ", column=" + this.column + ')';
    }
    
    @Override
    public int hashCode() {
        int result = Integer.hashCode(this.line);
        result = result * 31 + Integer.hashCode(this.column);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Position)) {
            return false;
        }
        final Position position = (Position)other;
        return this.line == position.line && this.column == position.column;
    }
    
    public static final /* synthetic */ Position access$getNO_POSITION$cp() {
        return Position.NO_POSITION;
    }
    
    static {
        Companion = new Companion(null);
        NO_POSITION = new Position(-1, -1);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Position getNO_POSITION() {
            return Position.access$getNO_POSITION$cp();
        }
    }
}
