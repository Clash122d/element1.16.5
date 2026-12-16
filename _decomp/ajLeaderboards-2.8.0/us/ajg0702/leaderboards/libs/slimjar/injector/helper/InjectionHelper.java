// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.injector.helper;

import java.io.IOException;
import java.io.File;
import us.ajg0702.leaderboards.libs.slimjar.resolver.data.Dependency;
import us.ajg0702.leaderboards.libs.slimjar.relocation.helper.RelocationHelper;
import us.ajg0702.leaderboards.libs.slimjar.downloader.DependencyDownloader;

public final class InjectionHelper
{
    private final DependencyDownloader dependencyDownloader;
    private final RelocationHelper relocationHelper;
    
    public InjectionHelper(final DependencyDownloader dependencyDownloader, final RelocationHelper relocationHelper) {
        this.dependencyDownloader = dependencyDownloader;
        this.relocationHelper = relocationHelper;
    }
    
    public File fetch(final Dependency dependency) throws IOException, ReflectiveOperationException {
        final File downloaded = this.dependencyDownloader.download(dependency);
        if (downloaded == null) {
            return null;
        }
        return this.relocationHelper.relocate(dependency, downloaded);
    }
}
