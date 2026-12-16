// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal;

import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.Objects;
import java.util.function.Function;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Collections;
import java.util.LinkedList;
import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.SimpleMutableCloudKeyContainer;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import java.util.Map;
import java.lang.reflect.Type;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class CommandNode<C>
{
    public static final CloudKey<Set<Type>> META_KEY_SENDER_TYPES;
    public static final CloudKey<Map<Type, Permission>> META_KEY_ACCESS;
    private final SimpleMutableCloudKeyContainer nodeMeta;
    private final List<CommandNode<C>> children;
    private final CommandComponent<C> component;
    private CommandNode<C> parent;
    private Command<C> command;
    
    public CommandNode(final CommandComponent<C> component) {
        this.nodeMeta = new SimpleMutableCloudKeyContainer(new HashMap<CloudKey<?>, Object>());
        this.children = new LinkedList<CommandNode<C>>();
        this.component = component;
    }
    
    public List<CommandNode<C>> children() {
        return Collections.unmodifiableList((List<? extends CommandNode<C>>)this.children);
    }
    
    public CommandNode<C> addChild(final CommandComponent<C> component) {
        final CommandNode<C> node = new CommandNode<C>(component);
        this.children.add(node);
        return node;
    }
    
    public CommandNode<C> getChild(final CommandComponent<C> component) {
        for (final CommandNode<C> child : this.children) {
            if (component.equals(child.component())) {
                return child;
            }
        }
        return null;
    }
    
    public boolean removeChild(final CommandNode<C> child) {
        return this.children.remove(child);
    }
    
    public boolean isLeaf() {
        return this.children.isEmpty();
    }
    
    public SimpleMutableCloudKeyContainer nodeMeta() {
        return this.nodeMeta;
    }
    
    public CommandComponent<C> component() {
        return this.component;
    }
    
    public Command<C> command() {
        return this.command;
    }
    
    public void command(final Command<C> command) {
        if (this.command != null) {
            throw new IllegalStateException("Cannot replace owning command");
        }
        this.command = command;
    }
    
    public CommandNode<C> parent() {
        return this.parent;
    }
    
    public void parent(final CommandNode<C> parent) {
        this.parent = parent;
    }
    
    public void sortChildren() {
        this.children.sort(Comparator.comparing((Function<? super CommandNode<C>, ? extends Comparable>)CommandNode::component));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommandNode<?> node = (CommandNode<?>)o;
        return Objects.equals(this.component(), node.component());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.component());
    }
    
    @Override
    public String toString() {
        return "Node{value=" + this.component + '}';
    }
    
    static {
        META_KEY_SENDER_TYPES = CloudKey.cloudKey("senderTypes", (TypeToken<Set<Type>>)new TypeToken<Set<Type>>() {});
        META_KEY_ACCESS = CloudKey.cloudKey("access", (TypeToken<Map<Type, Permission>>)new TypeToken<Map<Type, Permission>>() {});
    }
}
