// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation;

import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.relocation.facade.JarRelocatorFacade;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.relocation.facade.JarRelocatorFacadeFactory;
import java.util.Collection;

public final class JarFileRelocator implements Relocator
{
    private final Collection<RelocationRule> relocations;
    private final JarRelocatorFacadeFactory relocatorFacadeFactory;
    
    public JarFileRelocator(final Collection<RelocationRule> relocations, final JarRelocatorFacadeFactory relocatorFacadeFactory) {
        this.relocations = relocations;
        this.relocatorFacadeFactory = relocatorFacadeFactory;
    }
    
    @Override
    public void relocate(final File input, final File output) throws IOException, ReflectiveOperationException {
        output.getParentFile().mkdirs();
        output.createNewFile();
        final JarRelocatorFacade jarRelocator = this.relocatorFacadeFactory.createFacade(input, output, this.relocations);
        jarRelocator.run();
    }
}
