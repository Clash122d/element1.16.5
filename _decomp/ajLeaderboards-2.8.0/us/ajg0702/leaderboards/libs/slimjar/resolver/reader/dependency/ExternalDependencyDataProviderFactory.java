// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.resolver.reader.dependency;

import java.net.URL;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade.GsonFacadeFactory;
import us.ajg0702.leaderboards.libs.slimjar.resolver.reader.facade.GsonFacade;

public final class ExternalDependencyDataProviderFactory implements DependencyDataProviderFactory
{
    private final GsonFacade gson;
    
    public ExternalDependencyDataProviderFactory(final GsonFacadeFactory gsonFactory) throws ReflectiveOperationException {
        this.gson = gsonFactory.createFacade();
    }
    
    public ExternalDependencyDataProviderFactory(final GsonFacade gson) {
        this.gson = gson;
    }
    
    @Override
    public DependencyDataProvider create(final URL dependencyFileURL) {
        final DependencyReader dependencyReader = new GsonDependencyReader(this.gson);
        return new ModuleDependencyDataProvider(dependencyReader, dependencyFileURL);
    }
}
