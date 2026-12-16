// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.model.user;

import net.luckperms.api.node.HeldNode;
import java.util.List;
import java.util.Collection;
import java.util.Map;
import net.luckperms.api.node.Node;
import net.luckperms.api.node.matcher.NodeMatcher;
import java.util.Set;
import net.luckperms.api.model.PlayerSaveResult;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.concurrent.CompletableFuture;
import java.util.UUID;

public interface UserManager
{
    CompletableFuture<User> loadUser(final UUID p0, final String p1);
    
    default CompletableFuture<User> loadUser(final UUID uniqueId) {
        return this.loadUser(uniqueId, null);
    }
    
    CompletableFuture<UUID> lookupUniqueId(final String p0);
    
    CompletableFuture<String> lookupUsername(final UUID p0);
    
    CompletableFuture<Void> saveUser(final User p0);
    
    default CompletableFuture<Void> modifyUser(final UUID uniqueId, final Consumer<? super User> action) {
        return this.loadUser(uniqueId).thenApplyAsync(user -> {
            action.accept(user);
            return user;
        }).thenCompose((Function<? super Object, ? extends CompletionStage<Void>>)this::saveUser);
    }
    
    CompletableFuture<PlayerSaveResult> savePlayerData(final UUID p0, final String p1);
    
    CompletableFuture<Void> deletePlayerData(final UUID p0);
    
    CompletableFuture<Set<UUID>> getUniqueUsers();
    
     <T extends Node> CompletableFuture<Map<UUID, Collection<T>>> searchAll(final NodeMatcher<? extends T> p0);
    
    @Deprecated
    CompletableFuture<List<HeldNode<UUID>>> getWithPermission(final String p0);
    
    User getUser(final UUID p0);
    
    User getUser(final String p0);
    
    Set<User> getLoadedUsers();
    
    boolean isLoaded(final UUID p0);
    
    void cleanupUser(final User p0);
}
