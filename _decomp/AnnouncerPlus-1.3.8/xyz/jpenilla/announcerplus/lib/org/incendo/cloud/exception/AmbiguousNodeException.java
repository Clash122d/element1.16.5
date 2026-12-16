// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception;

import java.util.Iterator;
import java.util.Collections;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class AmbiguousNodeException extends IllegalStateException
{
    private final CommandNode<?> parentNode;
    private final CommandNode<?> ambiguousNode;
    private final List<CommandNode<?>> children;
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    public AmbiguousNodeException(final CommandNode<?> parentNode, final CommandNode<?> ambiguousNode, final List<CommandNode<?>> children) {
        this.parentNode = parentNode;
        this.ambiguousNode = ambiguousNode;
        this.children = children;
    }
    
    public CommandNode<?> parentNode() {
        return this.parentNode;
    }
    
    public CommandNode<?> ambiguousNode() {
        return this.ambiguousNode;
    }
    
    public List<CommandNode<?>> children() {
        return Collections.unmodifiableList((List<? extends CommandNode<?>>)this.children);
    }
    
    @Override
    public String getMessage() {
        final StringBuilder stringBuilder = new StringBuilder("Ambiguous Node: ").append(this.ambiguousNode.component().name()).append(" cannot be added as a child to ").append((this.parentNode == null) ? "<root>" : this.parentNode.component().name()).append(" (All children: ");
        final Iterator<CommandNode<?>> childIterator = this.children.iterator();
        while (childIterator.hasNext()) {
            stringBuilder.append(childIterator.next().component().name());
            if (childIterator.hasNext()) {
                stringBuilder.append(", ");
            }
        }
        return stringBuilder.append(")").toString();
    }
}
