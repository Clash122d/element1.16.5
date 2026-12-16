// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reference;

import com.google.common.collect.Maps;
import java.nio.file.StandardWatchEventKinds;
import java.io.IOException;
import java.util.concurrent.Executor;
import me.lucko.helper.config.loader.ConfigurationLoader;
import me.lucko.helper.config.reactive.Disposable;
import java.nio.file.WatchEvent;
import me.lucko.helper.config.reactive.Subscriber;
import me.lucko.helper.config.ConfigurationNode;

class WatchingConfigurationReference<N extends ConfigurationNode> extends ManualConfigurationReference<N> implements Subscriber<WatchEvent<?>>
{
    private volatile boolean saveSuppressed;
    private Disposable disposable;
    
    WatchingConfigurationReference(final ConfigurationLoader<? extends N> loader, final Executor taskExecutor) {
        super(loader, taskExecutor);
        this.saveSuppressed = false;
    }
    
    @Override
    public void save(final N newNode) throws IOException {
        synchronized (this.getLoader()) {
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
            this.errorListener.submit(Maps.immutableEntry((Object)ConfigurationReference.ErrorPhase.LOADING, (Object)e));
        }
    }
    
    @Override
    public void onError(final Throwable e) {
        this.errorListener.submit(Maps.immutableEntry((Object)ConfigurationReference.ErrorPhase.UNKNOWN, (Object)e));
    }
    
    @Override
    public void onClose() {
        this.close();
    }
    
    void setDisposable(final Disposable disposable) {
        this.disposable = disposable;
    }
}
