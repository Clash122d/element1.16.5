// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client;

import java.net.InetSocketAddress;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Credentials;
import java.util.concurrent.CompletionStage;
import ru.elementcraft.commons.__libraries__.org.redisson.config.CredentialsResolver;

public final class DefaultCredentialsResolver implements CredentialsResolver
{
    private final CompletionStage<Credentials> future;
    
    public DefaultCredentialsResolver() {
        this.future = CompletableFuture.completedFuture(new Credentials());
    }
    
    @Override
    public CompletionStage<Credentials> resolve(final InetSocketAddress address) {
        return this.future;
    }
}
