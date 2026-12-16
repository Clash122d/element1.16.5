// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs;

import io.github.gonalez.uptodatechecker.VersionProvider;
import io.github.gonalez.uptodatechecker.http.HttpClient;
import io.github.gonalez.uptodatechecker.providers.SpigetVersionProvider;
import io.github.gonalez.uptodatechecker.http.HttpClientImpl;
import io.github.gonalez.uptodatechecker.UpToDateCheckerBuilder;
import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicBoolean;
import io.github.gonalez.uptodatechecker.UpToDateChecker;
import java.util.concurrent.Executor;

public final class Updatechecks
{
    static final String RESOURCE_ID = "80940";
    private static Updatechecks instance;
    private final Executor executor;
    private final String versionString;
    private final UpToDateChecker upToDateChecker;
    private final AtomicBoolean update;
    
    private Updatechecks(final Executor executor, final String versionString) {
        this.update = new AtomicBoolean();
        this.executor = (Executor)Preconditions.checkNotNull((Object)executor);
        this.versionString = (String)Preconditions.checkNotNull((Object)versionString);
        this.upToDateChecker = this.buildUpdateChecker();
    }
    
    public static synchronized Updatechecks getInstance() {
        if (Updatechecks.instance == null) {}
        return Updatechecks.instance;
    }
    
    private UpToDateChecker buildUpdateChecker() {
        return UpToDateCheckerBuilder.newBuilder().setExecutor(this.executor).addVersionProvider((VersionProvider)new SpigetVersionProvider(this.executor, (HttpClient)new HttpClientImpl(this.executor))).build();
    }
    
    public boolean isUpdated() {
        return this.update.get();
    }
    
    static {
        Updatechecks.instance = null;
    }
}
