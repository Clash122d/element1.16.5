// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node;

import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import java.util.function.Function;
import java.util.function.Predicate;

final class SimpleNodeType<T extends Node> implements NodeType<T>
{
    private final String name;
    private final Predicate<Node> matches;
    private final Function<Node, T> cast;
    
    SimpleNodeType(final String name, final Predicate<Node> matches, final Function<Node, T> cast) {
        this.name = name;
        this.matches = matches;
        this.cast = cast;
    }
    
    @NotNull
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public boolean matches(final Node node) {
        Objects.requireNonNull(node, "node");
        return this.matches.test(node);
    }
    
    @NotNull
    @Override
    public T cast(final Node node) {
        if (!this.matches(node)) {
            throw new IllegalArgumentException("Node " + node.getClass() + " does not match " + this.name);
        }
        return this.cast.apply(node);
    }
    
    @Override
    public String toString() {
        return this.name();
    }
}
