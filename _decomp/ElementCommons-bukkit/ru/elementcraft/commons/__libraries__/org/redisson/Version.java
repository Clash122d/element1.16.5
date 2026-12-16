// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import org.slf4j.LoggerFactory;
import java.util.jar.Attributes;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.jar.Manifest;
import java.net.URL;
import org.slf4j.Logger;

public class Version
{
    private static final Logger log;
    
    public static void logVersion() {
        try {
            final Enumeration<URL> resources = Version.class.getClassLoader().getResources("META-INF/MANIFEST.MF");
            while (resources.hasMoreElements()) {
                final InputStream inputStream = resources.nextElement().openStream();
                try {
                    final Manifest manifest = new Manifest(inputStream);
                    final Attributes attrs = manifest.getMainAttributes();
                    if (attrs == null) {
                        if (inputStream == null) {
                            continue;
                        }
                        inputStream.close();
                    }
                    else {
                        final String name = attrs.getValue("Bundle-Name");
                        if ("Redisson".equals(name)) {
                            Version.log.info("Redisson {}", (Object)attrs.getValue("Bundle-Version"));
                            if (inputStream != null) {
                                inputStream.close();
                                break;
                            }
                            break;
                        }
                        else {
                            if (inputStream == null) {
                                continue;
                            }
                            inputStream.close();
                        }
                    }
                }
                catch (final Throwable t) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        }
                        catch (final Throwable exception) {
                            t.addSuppressed(exception);
                        }
                    }
                    throw t;
                }
            }
        }
        catch (final Exception ex) {}
    }
    
    static {
        log = LoggerFactory.getLogger((Class)Version.class);
    }
}
