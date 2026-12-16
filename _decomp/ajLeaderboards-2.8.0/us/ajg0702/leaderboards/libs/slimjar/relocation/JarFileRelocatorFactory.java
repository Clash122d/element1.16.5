// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation;

import java.util.Collection;
import us.ajg0702.leaderboards.libs.slimjar.relocation.facade.JarRelocatorFacadeFactory;

public final class JarFileRelocatorFactory implements RelocatorFactory
{
    private final JarRelocatorFacadeFactory relocatorFacadeFactory;
    
    public JarFileRelocatorFactory(final JarRelocatorFacadeFactory relocatorFacadeFactory) {
        this.relocatorFacadeFactory = relocatorFacadeFactory;
    }
    
    @Override
    public Relocator create(final Collection<RelocationRule> rules) {
        return new JarFileRelocator(rules, this.relocatorFacadeFactory);
    }
}
