// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.track;

import java.util.Set;
import java.util.concurrent.CompletionStage;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

public interface TrackManager
{
    CompletableFuture<Track> createAndLoadTrack(final String p0);
    
    CompletableFuture<Optional<Track>> loadTrack(final String p0);
    
    CompletableFuture<Void> saveTrack(final Track p0);
    
    CompletableFuture<Void> deleteTrack(final Track p0);
    
    default CompletableFuture<Void> modifyTrack(final String name, final Consumer<? super Track> action) {
        return this.createAndLoadTrack(name).thenApplyAsync(track -> {
            action.accept(track);
            return track;
        }).thenCompose((Function<? super Object, ? extends CompletionStage<Void>>)this::saveTrack);
    }
    
    CompletableFuture<Void> loadAllTracks();
    
    Track getTrack(final String p0);
    
    Set<Track> getLoadedTracks();
    
    boolean isLoaded(final String p0);
}
