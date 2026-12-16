// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils;

import java.util.LinkedList;
import java.util.HashSet;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import java.util.Collection;

public class DFS
{
    public static <N, R> R dfs(@NotNull final Collection<N> nodes, @NotNull final Neighbors<N> neighbors, @NotNull final Visited<N> visited, @NotNull final NodeHandler<N, R> handler) {
        if (nodes == null) {
            $$$reportNull$$$0(0);
        }
        if (neighbors == null) {
            $$$reportNull$$$0(1);
        }
        if (visited == null) {
            $$$reportNull$$$0(2);
        }
        if (handler == null) {
            $$$reportNull$$$0(3);
        }
        for (final N node : nodes) {
            doDfs(node, neighbors, visited, handler);
        }
        return handler.result();
    }
    
    public static <N, R> R dfs(@NotNull final Collection<N> nodes, @NotNull final Neighbors<N> neighbors, @NotNull final NodeHandler<N, R> handler) {
        if (nodes == null) {
            $$$reportNull$$$0(4);
        }
        if (neighbors == null) {
            $$$reportNull$$$0(5);
        }
        if (handler == null) {
            $$$reportNull$$$0(6);
        }
        return dfs(nodes, neighbors, new VisitedWithSet<N>(), handler);
    }
    
    public static <N> Boolean ifAny(@NotNull final Collection<N> nodes, @NotNull final Neighbors<N> neighbors, @NotNull final Function1<N, Boolean> predicate) {
        if (nodes == null) {
            $$$reportNull$$$0(7);
        }
        if (neighbors == null) {
            $$$reportNull$$$0(8);
        }
        if (predicate == null) {
            $$$reportNull$$$0(9);
        }
        final boolean[] result = { false };
        return dfs(nodes, neighbors, (NodeHandler<N, Boolean>)new AbstractNodeHandler<N, Boolean>() {
            @Override
            public boolean beforeChildren(final N current) {
                if (predicate.invoke(current)) {
                    result[0] = true;
                }
                return !result[0];
            }
            
            @Override
            public Boolean result() {
                return result[0];
            }
        });
    }
    
    public static <N> void doDfs(@NotNull final N current, @NotNull final Neighbors<N> neighbors, @NotNull final Visited<N> visited, @NotNull final NodeHandler<N, ?> handler) {
        if (current == null) {
            $$$reportNull$$$0(22);
        }
        if (neighbors == null) {
            $$$reportNull$$$0(23);
        }
        if (visited == null) {
            $$$reportNull$$$0(24);
        }
        if (handler == null) {
            $$$reportNull$$$0(25);
        }
        if (!visited.checkAndMarkVisited(current)) {
            return;
        }
        if (!handler.beforeChildren(current)) {
            return;
        }
        for (final N neighbor : neighbors.getNeighbors(current)) {
            doDfs(neighbor, (Neighbors<Object>)neighbors, (Visited<Object>)visited, (NodeHandler<Object, ?>)handler);
        }
        handler.afterChildren(current);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] args = new Object[3];
        switch (n) {
            default: {
                args[0] = "nodes";
                break;
            }
            case 1:
            case 5:
            case 8:
            case 11:
            case 15:
            case 18:
            case 21:
            case 23: {
                args[0] = "neighbors";
                break;
            }
            case 2:
            case 12:
            case 16:
            case 19:
            case 24: {
                args[0] = "visited";
                break;
            }
            case 3:
            case 6:
            case 13:
            case 25: {
                args[0] = "handler";
                break;
            }
            case 9: {
                args[0] = "predicate";
                break;
            }
            case 10:
            case 14: {
                args[0] = "node";
                break;
            }
            case 22: {
                args[0] = "current";
                break;
            }
        }
        args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/DFS";
        switch (n) {
            default: {
                args[2] = "dfs";
                break;
            }
            case 7:
            case 8:
            case 9: {
                args[2] = "ifAny";
                break;
            }
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16: {
                args[2] = "dfsFromNode";
                break;
            }
            case 17:
            case 18:
            case 19:
            case 20:
            case 21: {
                args[2] = "topologicalOrder";
                break;
            }
            case 22:
            case 23:
            case 24:
            case 25: {
                args[2] = "doDfs";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(format, args));
    }
    
    public abstract static class AbstractNodeHandler<N, R> implements NodeHandler<N, R>
    {
        @Override
        public boolean beforeChildren(final N current) {
            return true;
        }
        
        @Override
        public void afterChildren(final N current) {
        }
    }
    
    public static class VisitedWithSet<N> implements Visited<N>
    {
        private final Set<N> visited;
        
        public VisitedWithSet() {
            this((Set)new HashSet());
        }
        
        public VisitedWithSet(@NotNull final Set<N> visited) {
            if (visited == null) {
                $$$reportNull$$$0(0);
            }
            this.visited = visited;
        }
        
        @Override
        public boolean checkAndMarkVisited(final N current) {
            return this.visited.add(current);
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "visited", "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/DFS$VisitedWithSet", "<init>"));
        }
    }
    
    public abstract static class CollectingNodeHandler<N, R, C extends Iterable<R>> extends AbstractNodeHandler<N, C>
    {
        @NotNull
        protected final C result;
        
        protected CollectingNodeHandler(@NotNull final C result) {
            if (result == null) {
                $$$reportNull$$$0(0);
            }
            this.result = result;
        }
        
        @NotNull
        @Override
        public C result() {
            final Iterable<R> result = this.result;
            if (result == null) {
                $$$reportNull$$$0(1);
            }
            return (C)result;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 1 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "result";
                    break;
                }
                case 1: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/utils/DFS$CollectingNodeHandler";
                    break;
                }
                case 1: {
                    args[1] = "result";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "<init>";
                    break;
                }
                case 1: {
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 1 -> "@NotNull method %s.%s must not return null";
            }, args);
            throw switch (n) {
                default -> new IllegalArgumentException(format2);
                case 1 -> new IllegalStateException(format2);
            };
        }
    }
    
    public abstract static class NodeHandlerWithListResult<N, R> extends CollectingNodeHandler<N, R, LinkedList<R>>
    {
        protected NodeHandlerWithListResult() {
            super(new LinkedList());
        }
    }
    
    public interface NodeHandler<N, R>
    {
        boolean beforeChildren(final N p0);
        
        void afterChildren(final N p0);
        
        R result();
    }
    
    public interface Visited<N>
    {
        boolean checkAndMarkVisited(final N p0);
    }
    
    public interface Neighbors<N>
    {
        @NotNull
        Iterable<? extends N> getNeighbors(final N p0);
    }
}
