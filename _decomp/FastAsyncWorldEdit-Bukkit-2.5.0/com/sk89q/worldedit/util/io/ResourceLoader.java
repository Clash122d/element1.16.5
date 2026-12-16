// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.io;

import java.nio.file.Path;
import javax.annotation.Nullable;
import java.io.IOException;
import com.google.common.base.Preconditions;
import java.net.URL;

public interface ResourceLoader
{
    @Nullable
    default URL getResource(final Class<?> clazz, final String pathName) throws IOException {
        Preconditions.checkArgument(!pathName.startsWith("/"), (Object)"pathName must not start with /");
        final String qualifiedName = clazz.getName().substring(0, clazz.getName().lastIndexOf(46)).replace(".", "/") + "/" + pathName;
        return this.getRootResource(qualifiedName);
    }
    
    @Nullable
    default URL getRootResource(final String pathName) throws IOException {
        Preconditions.checkArgument(!pathName.startsWith("/"), (Object)"pathName must not start with /");
        return this.getClass().getClassLoader().getResource(pathName);
    }
    
    Path getLocalResource(final String pathName);
}
