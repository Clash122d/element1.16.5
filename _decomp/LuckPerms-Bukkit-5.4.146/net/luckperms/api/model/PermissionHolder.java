// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.model;

import net.luckperms.api.model.group.Group;
import java.util.SortedSet;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Objects;
import net.luckperms.api.node.NodeType;
import java.util.List;
import java.util.ArrayList;
import net.luckperms.api.node.Node;
import java.util.Collection;
import net.luckperms.api.model.data.NodeMap;
import net.luckperms.api.model.data.DataType;
import net.luckperms.api.cacheddata.CachedDataManager;
import net.luckperms.api.query.QueryOptions;

public interface PermissionHolder
{
    Identifier getIdentifier();
    
    String getFriendlyName();
    
    QueryOptions getQueryOptions();
    
    CachedDataManager getCachedData();
    
    NodeMap getData(final DataType p0);
    
    NodeMap data();
    
    NodeMap transientData();
    
    default Collection<Node> getNodes() {
        final List<Node> nodes = new ArrayList<Node>();
        nodes.addAll(this.data().toCollection());
        nodes.addAll(this.transientData().toCollection());
        return nodes;
    }
    
    default <T extends Node> Collection<T> getNodes(final NodeType<T> type) {
        final Stream<Node> stream = this.getNodes().stream();
        Objects.requireNonNull(type);
        final Stream<Node> filter = stream.filter(type::matches);
        Objects.requireNonNull(type);
        return filter.map((Function<? super Node, ?>)type::cast).collect((Collector<? super Object, ?, Collection<T>>)Collectors.toList());
    }
    
    SortedSet<Node> getDistinctNodes();
    
    Collection<Node> resolveInheritedNodes(final QueryOptions p0);
    
    default <T extends Node> Collection<T> resolveInheritedNodes(final NodeType<T> type, final QueryOptions queryOptions) {
        final Stream<Node> stream = this.resolveInheritedNodes(queryOptions).stream();
        Objects.requireNonNull(type);
        final Stream<Node> filter = stream.filter(type::matches);
        Objects.requireNonNull(type);
        return filter.map((Function<? super Node, ?>)type::cast).collect((Collector<? super Object, ?, Collection<T>>)Collectors.toList());
    }
    
    SortedSet<Node> resolveDistinctInheritedNodes(final QueryOptions p0);
    
    Collection<Group> getInheritedGroups(final QueryOptions p0);
    
    void auditTemporaryNodes();
    
    public interface Identifier
    {
        public static final String USER_TYPE = "user";
        public static final String GROUP_TYPE = "group";
        
        String getName();
        
        String getType();
    }
}
