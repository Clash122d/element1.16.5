// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.io.InputStream;
import java.net.URL;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;

public class UrlInputStreamAccess implements InputStreamAccess, Serializable
{
    private final URL url;
    
    public UrlInputStreamAccess(final URL url) {
        this.url = url;
    }
    
    @Override
    public String getStreamName() {
        return this.url.toExternalForm();
    }
    
    @Override
    public InputStream accessInputStream() {
        try {
            return this.url.openStream();
        }
        catch (final Exception e) {
            throw new HibernateException("Could not open url stream : " + this.url.toExternalForm());
        }
    }
}
