// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.locale.provider;

import java.io.InputStream;
import java.util.Enumeration;
import java.util.jar.JarFile;
import java.net.URLConnection;
import java.net.URL;
import java.util.List;
import java.io.IOException;
import java.io.Reader;
import org.black_ixx.playerpoints.libs.rosegarden.locale.YamlFileLocale;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.jar.JarEntry;
import java.net.JarURLConnection;
import java.util.ArrayList;
import org.black_ixx.playerpoints.libs.rosegarden.locale.Locale;
import java.util.Collection;

public class JarResourceLocaleProvider implements LocaleProvider
{
    private final String resourcePath;
    
    public JarResourceLocaleProvider(final String resourcePath) {
        this.resourcePath = resourcePath;
    }
    
    @Override
    public Collection<Locale> getLocales() {
        try {
            final List<Locale> locales = new ArrayList<Locale>();
            final URL url = JarResourceLocaleProvider.class.getClassLoader().getResource(this.resourcePath);
            if (url == null) {
                throw new IllegalArgumentException("JarResourceLocaleProvider could not find resource path: " + this.resourcePath);
            }
            final URLConnection connection = url.openConnection();
            if (!(connection instanceof JarURLConnection)) {
                throw new IllegalArgumentException("JarResourceLocaleProvider can only handle jar URLs: " + url);
            }
            final JarURLConnection jarConnection = (JarURLConnection)connection;
            final JarFile jarFile = jarConnection.getJarFile();
            final String prefix = jarConnection.getEntryName() + "/";
            final Enumeration<JarEntry> entries = jarFile.entries();
            while (entries.hasMoreElements()) {
                final JarEntry entry = entries.nextElement();
                final String name = entry.getName();
                if (name.startsWith(prefix) && !entry.isDirectory()) {
                    if (!name.endsWith(".yml")) {
                        continue;
                    }
                    final String localeName = name.substring(prefix.length(), name.length() - 4);
                    try (final InputStream inputStream = jarFile.getInputStream(entry)) {
                        try (final InputStreamReader inputStreamReader = new InputStreamReader(inputStream, StandardCharsets.UTF_8)) {
                            final Locale locale = new YamlFileLocale(localeName, inputStreamReader);
                            locales.add(locale);
                        }
                        if (inputStream == null) {
                            continue;
                        }
                    }
                }
            }
            return locales;
        }
        catch (final IOException e) {
            throw new IllegalArgumentException("JarResourceLocaleProvider could not load locales from resource path: " + this.resourcePath, e);
        }
    }
}
