// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.util;

import com.google.common.collect.AbstractIterator;
import java.util.Deque;
import java.util.Collection;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Objects;
import java.util.Map;
import java.util.Collections;
import java.util.Arrays;
import me.lucko.helper.config.transformation.NodePath;
import java.util.function.BiConsumer;
import com.google.common.collect.Iterators;
import java.util.Iterator;
import me.lucko.helper.config.ConfigurationNode;

@Deprecated
public abstract class ConfigurationNodeWalker
{
    public static final ConfigurationNodeWalker BREADTH_FIRST;
    public static final ConfigurationNodeWalker DEPTH_FIRST_PRE_ORDER;
    public static final ConfigurationNodeWalker DEPTH_FIRST_POST_ORDER;
    
    public abstract <T extends ConfigurationNode> Iterator<VisitedNode<T>> walkWithPath(final T start);
    
    public <T extends ConfigurationNode> Iterator<T> walk(final T start) {
        return Iterators.transform((Iterator)this.walkWithPath((ConfigurationNode)start), VisitedNode::getNode);
    }
    
    public <T extends ConfigurationNode> void walk(final T start, final BiConsumer<? super NodePath, ? super T> consumer) {
        final Iterator<VisitedNode<T>> it = this.walkWithPath(start);
        while (it.hasNext()) {
            final VisitedNode<T> next = it.next();
            consumer.accept(next.getPath(), next.getNode());
        }
    }
    
    private static Object[] calculatePath(final Object[] path, final Object childKey) {
        if (path.length == 1 && path[0] == null) {
            return new Object[] { childKey };
        }
        final Object[] childPath = Arrays.copyOf(path, path.length + 1);
        childPath[childPath.length - 1] = childKey;
        return childPath;
    }
    
    private static <T extends ConfigurationNode> Iterator<VisitedNodeImpl<T>> getChildren(final VisitedNodeImpl<T> from) {
        final T node = from.getNode();
        switch (node.getValueType()) {
            case LIST: {
                final Object[] path = from.getRawPath();
                return Iterators.transform((Iterator)node.getChildrenList().iterator(), child -> {
                    Objects.requireNonNull(child);
                    final ConfigurationNode castedChild = child;
                    final Object[] childPath = calculatePath(path, child.getKey());
                    return new VisitedNodeImpl(childPath, (T)castedChild);
                });
            }
            case MAP: {
                final Object[] path = from.getRawPath();
                return Iterators.transform((Iterator)node.getChildrenMap().entrySet().iterator(), child -> {
                    Objects.requireNonNull(child);
                    final ConfigurationNode castedChild = child.getValue();
                    final Object[] childPath = calculatePath(path, child.getKey());
                    return new VisitedNodeImpl(childPath, (T)castedChild);
                });
            }
            default: {
                return Collections.emptyIterator();
            }
        }
    }
    
    static {
        BREADTH_FIRST = new ConfigurationNodeWalker() {
            @Override
            public <T extends ConfigurationNode> Iterator<VisitedNode<T>> walkWithPath(final T start) {
                return new BreadthFirstIterator<T>(start);
            }
        };
        DEPTH_FIRST_PRE_ORDER = new ConfigurationNodeWalker() {
            @Override
            public <T extends ConfigurationNode> Iterator<VisitedNode<T>> walkWithPath(final T start) {
                return new DepthFirstPreOrderIterator<T>(start);
            }
        };
        DEPTH_FIRST_POST_ORDER = new ConfigurationNodeWalker() {
            @Override
            public <T extends ConfigurationNode> Iterator<VisitedNode<T>> walkWithPath(final T start) {
                return (Iterator<VisitedNode<T>>)new DepthFirstPostOrderIterator(start);
            }
        };
    }
    
    private static final class BreadthFirstIterator<N extends ConfigurationNode> implements Iterator<VisitedNode<N>>
    {
        private final Queue<VisitedNodeImpl<N>> queue;
        
        BreadthFirstIterator(final N root) {
            (this.queue = new ArrayDeque<VisitedNodeImpl<N>>()).add(new VisitedNodeImpl<N>(root.getPath(), root));
        }
        
        @Override
        public boolean hasNext() {
            return !this.queue.isEmpty();
        }
        
        @Override
        public VisitedNode<N> next() {
            final VisitedNodeImpl<N> current = this.queue.remove();
            Iterators.addAll((Collection)this.queue, getChildren((VisitedNodeImpl<ConfigurationNode>)current));
            return current;
        }
    }
    
    private static final class DepthFirstPreOrderIterator<N extends ConfigurationNode> implements Iterator<VisitedNode<N>>
    {
        private final Deque<Iterator<VisitedNodeImpl<N>>> stack;
        
        DepthFirstPreOrderIterator(final N root) {
            (this.stack = new ArrayDeque<Iterator<VisitedNodeImpl<N>>>()).push((Iterator<VisitedNodeImpl<N>>)Iterators.singletonIterator((Object)new VisitedNodeImpl(root.getPath(), root)));
        }
        
        @Override
        public boolean hasNext() {
            return !this.stack.isEmpty();
        }
        
        @Override
        public VisitedNode<N> next() {
            final Iterator<VisitedNodeImpl<N>> iterator = this.stack.getLast();
            final VisitedNodeImpl<N> result = iterator.next();
            if (!iterator.hasNext()) {
                this.stack.removeLast();
            }
            final Iterator<VisitedNodeImpl<N>> childIterator = (Iterator<VisitedNodeImpl<N>>)getChildren((VisitedNodeImpl<ConfigurationNode>)result);
            if (childIterator.hasNext()) {
                this.stack.addLast(childIterator);
            }
            return result;
        }
    }
    
    private static final class DepthFirstPostOrderIterator<N extends ConfigurationNode> extends AbstractIterator<VisitedNode<N>>
    {
        private final ArrayDeque<NodeAndChildren> stack;
        
        DepthFirstPostOrderIterator(final N root) {
            (this.stack = new ArrayDeque<NodeAndChildren>()).addLast(new NodeAndChildren(null, (Iterator<VisitedNodeImpl<N>>)Iterators.singletonIterator((Object)new VisitedNodeImpl(root.getPath(), root))));
        }
        
        protected VisitedNode<N> computeNext() {
            while (!this.stack.isEmpty()) {
                final NodeAndChildren tail = this.stack.getLast();
                if (tail.children.hasNext()) {
                    final VisitedNodeImpl<N> child = tail.children.next();
                    this.stack.addLast(new NodeAndChildren(child, getChildren((VisitedNodeImpl<ConfigurationNode>)child)));
                }
                else {
                    this.stack.removeLast();
                    if (tail.node != null) {
                        return tail.node;
                    }
                    continue;
                }
            }
            return (VisitedNode)this.endOfData();
        }
        
        private final class NodeAndChildren
        {
            final VisitedNodeImpl<N> node;
            final Iterator<VisitedNodeImpl<N>> children;
            
            NodeAndChildren(final VisitedNodeImpl<N> node, final Iterator<VisitedNodeImpl<N>> children) {
                this.node = node;
                this.children = children;
            }
        }
    }
    
    private static final class VisitedNodeImpl<T extends ConfigurationNode> implements VisitedNode<T>, NodePath
    {
        private final Object[] path;
        private final T node;
        
        VisitedNodeImpl(final Object[] path, final T node) {
            this.path = path;
            this.node = node;
        }
        
        Object[] getRawPath() {
            return this.path;
        }
        
        @Override
        public T getNode() {
            return this.node;
        }
        
        @Override
        public NodePath getPath() {
            return this;
        }
        
        @Override
        public Object get(final int i) {
            return this.path[i];
        }
        
        @Override
        public int size() {
            return this.path.length;
        }
        
        @Override
        public Object[] getArray() {
            return Arrays.copyOf(this.path, this.path.length);
        }
        
        @Override
        public Iterator<Object> iterator() {
            return (Iterator<Object>)Iterators.forArray(this.path);
        }
    }
    
    public interface VisitedNode<T extends ConfigurationNode>
    {
        T getNode();
        
        NodePath getPath();
    }
}
