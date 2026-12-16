// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.configurate.reference;

import java.util.Map;
import us.ajg0702.leaderboards.libs.configurate.util.UnmodifiableCollections;
import java.nio.file.StandardWatchEventKinds;
import us.ajg0702.leaderboards.libs.configurate.ConfigurateException;
import us.ajg0702.leaderboards.libs.configurate.ConfigurationNode;
import java.util.concurrent.Executor;
import us.ajg0702.leaderboards.libs.configurate.loader.ConfigurationLoader;
import us.ajg0702.leaderboards.libs.configurate.reactive.Disposable;
import java.nio.file.WatchEvent;
import us.ajg0702.leaderboards.libs.configurate.reactive.Subscriber;
import us.ajg0702.leaderboards.libs.configurate.ScopedConfigurationNode;

class WatchingConfigurationReference<N extends ScopedConfigurationNode<N>> extends ManualConfigurationReference<N> implements Subscriber<WatchEvent<?>>
{
    private volatile boolean saveSuppressed;
    private Disposable disposable;
    
    WatchingConfigurationReference(final ConfigurationLoader<? extends N> loader, final Executor taskExecutor) {
        super(loader, taskExecutor);
    }
    
    @Override
    public void save(final ConfigurationNode newNode) throws ConfigurateException {
        synchronized (this.loader()) {
            try {
                this.saveSuppressed = true;
                super.save(newNode);
            }
            finally {
                this.saveSuppressed = false;
            }
        }
    }
    
    @Override
    public void close() {
        super.close();
        if (this.disposable != null) {
            this.disposable.dispose();
            this.disposable = null;
        }
    }
    
    @Override
    public void submit(final WatchEvent<?> item) {
        if (this.saveSuppressed) {
            if (item.kind() != StandardWatchEventKinds.ENTRY_MODIFY) {
                return;
            }
        }
        try {
            this.load();
        }
        catch (final Exception e) {
            this.errorListener.submit((Map.Entry<ConfigurationReference.ErrorPhase, Throwable>)UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.LOADING, e));
        }
    }
    
    @Override
    public void onError(final Throwable thrown) {
        this.errorListener.submit(UnmodifiableCollections.immutableMapEntry(ConfigurationReference.ErrorPhase.UNKNOWN, thrown));
    }
    
    @Override
    public void onClose() {
        this.close();
    }
    
    void disposable(final Disposable disposable) {
        this.disposable = disposable;
    }
}
