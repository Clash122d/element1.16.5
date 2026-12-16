// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.meta;

import java.nio.file.Path;

@FunctionalInterface
public interface MetaMediatorFactory
{
    MetaMediator create(final Path p0);
}
