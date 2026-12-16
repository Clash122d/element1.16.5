// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.extension;

import java.util.Collection;
import java.io.IOException;
import java.nio.file.Path;

public interface ExtensionManager
{
    void loadExtension(final Extension p0);
    
    Extension loadExtension(final Path p0) throws IOException;
    
    Collection<Extension> getLoadedExtensions();
}
