// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config;

import java.util.Objects;

class VisitorNodeEnd
{
    private final ConfigurationNode end;
    private final boolean isMap;
    
    VisitorNodeEnd(final ConfigurationNode end, final boolean isMap) {
        this.end = end;
        this.isMap = isMap;
    }
    
    ConfigurationNode getEnd() {
        return this.end;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof VisitorNodeEnd)) {
            return false;
        }
        final VisitorNodeEnd that = (VisitorNodeEnd)o;
        return this.getEnd().equals(that.getEnd());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getEnd());
    }
    
    static <A extends SimpleConfigurationNode, S, E extends Exception> A popFromVisitor(final Object unknown, final ConfigurationVisitor<S, ?, E> visitor, final S state) throws E, Exception {
        if (unknown instanceof VisitorNodeEnd) {
            final VisitorNodeEnd end = (VisitorNodeEnd)unknown;
            if (end.isMap) {
                visitor.exitMappingNode(end.end, state);
            }
            else {
                visitor.exitListNode(end.end, state);
            }
            return null;
        }
        if (unknown instanceof SimpleConfigurationNode) {
            return (A)unknown;
        }
        throw new IllegalStateException("Unknown value type " + unknown);
    }
}
