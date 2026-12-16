// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import java.util.concurrent.CompletionStage;
import java.net.InetSocketAddress;

public interface CredentialsResolver
{
    CompletionStage<Credentials> resolve(final InetSocketAddress p0);
}
