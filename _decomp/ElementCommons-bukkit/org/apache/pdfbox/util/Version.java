// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.util;

import java.io.InputStream;
import java.io.Closeable;
import org.apache.pdfbox.io.IOUtils;
import java.io.IOException;
import java.util.Properties;
import java.io.BufferedInputStream;

public final class Version
{
    private static final String PDFBOX_VERSION_PROPERTIES = "/org/apache/pdfbox/resources/version.properties";
    
    private Version() {
    }
    
    public static String getVersion() {
        InputStream is = null;
        try {
            is = new BufferedInputStream(Version.class.getResourceAsStream("/org/apache/pdfbox/resources/version.properties"));
            final Properties properties = new Properties();
            properties.load(is);
            return properties.getProperty("pdfbox.version", null);
        }
        catch (final IOException io) {
            return null;
        }
        finally {
            IOUtils.closeQuietly(is);
        }
    }
}
