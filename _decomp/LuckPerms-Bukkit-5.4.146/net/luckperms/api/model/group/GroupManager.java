// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.model.group;

import java.util.Set;
import net.luckperms.api.node.HeldNode;
import java.util.List;
import java.util.Collection;
import java.util.Map;
import net.luckperms.api.node.Node;
import net.luckperms.api.node.matcher.NodeMatcher;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public interface GroupManager
{
    CompletableFuture<Group> createAndLoadGroup(final String p0);
    
    CompletableFuture<Optional<Group>> loadGroup(final String p0);
    
    CompletableFuture<Void> saveGroup(final Group p0);
    
    CompletableFuture<Void> deleteGroup(final Group p0);
    
    default CompletableFuture<Void> modifyGroup(final String name, final Consumer<? super Group> action) {
        return this.createAndLoadGroup(name).thenApplyAsync(group -> {
            action.accept(group);
            return group;
        }).thenCompose((Function<? super Object, ? extends CompletionStage<Void>>)this::saveGroup);
    }
    
    CompletableFuture<Void> loadAllGroups();
    
     <T extends Node> CompletableFuture<Map<String, Collection<T>>> searchAll(final NodeMatcher<? extends T> p0);
    
    @Deprecated
    CompletableFuture<List<HeldNode<String>>> getWithPermission(final String p0);
    
    Group getGroup(final String p0);
    
    Set<Group> getLoadedGroups();
    
    boolean isLoaded(final String p0);
}
