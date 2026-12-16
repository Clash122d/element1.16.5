// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.downloader.verify;

import java.io.IOException;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.resolver.DependencyResolver;

public final class PassthroughDependencyVerifierFactory implements DependencyVerifierFactory
{
    @Override
    public DependencyVerifier create(final DependencyResolver resolver) {
        return new PassthroughVerifier();
    }
    
    private static final class PassthroughVerifier implements DependencyVerifier
    {
        @Override
        public boolean verify(final File file, final Dependency dependency) throws IOException {
            return file.exists();
        }
        
        @Override
        public File getChecksumFile(final Dependency dependency) {
            return null;
        }
    }
}
