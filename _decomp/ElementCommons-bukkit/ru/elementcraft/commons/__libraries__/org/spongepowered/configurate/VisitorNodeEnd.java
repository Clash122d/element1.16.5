// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import java.util.Objects;

final class VisitorNodeEnd
{
    private final ConfigurationNode end;
    private final boolean isMap;
    
    VisitorNodeEnd(final ConfigurationNode end, final boolean isMap) {
        this.end = end;
        this.isMap = isMap;
    }
    
    ConfigurationNode end() {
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
        return this.end().equals(that.end());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.end());
    }
    
    static <A extends AbstractConfigurationNode<?, A>, S, E extends Exception> A popFromVisitor(final Object unknown, final ConfigurationVisitor<S, ?, E> visitor, final S state) throws E, Exception {
        if (unknown instanceof VisitorNodeEnd) {
            final ConfigurationNode node = ((VisitorNodeEnd)unknown).end();
            if (((VisitorNodeEnd)unknown).isMap) {
                visitor.exitMappingNode(node, state);
            }
            else {
                visitor.exitListNode(node, state);
            }
            return null;
        }
        if (unknown instanceof AbstractConfigurationNode) {
            return (A)unknown;
        }
        throw new IllegalStateException("Unknown value type " + unknown);
    }
}
