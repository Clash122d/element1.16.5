// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.util.scanner.classpath;

import java.io.IOException;
import java.net.URL;

public class DefaultUrlResolver implements UrlResolver
{
    @Override
    public URL toStandardJavaUrl(final URL url) throws IOException {
        return url;
    }
}
