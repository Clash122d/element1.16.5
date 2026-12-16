// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import java.net.UnknownHostException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.XmlSource;

public class UrlXmlSource extends XmlSource
{
    private final URL url;
    
    public UrlXmlSource(final Origin origin, final URL url) {
        super(origin);
        this.url = url;
    }
    
    @Override
    public Binding doBind(final Binder binder) {
        try {
            final InputStream stream = this.url.openStream();
            return InputStreamXmlSource.doBind(binder, stream, this.getOrigin(), true);
        }
        catch (final UnknownHostException e) {
            throw new MappingNotFoundException("Invalid URL", e, this.getOrigin());
        }
        catch (final IOException e2) {
            throw new MappingException("Unable to open URL InputStream", e2, this.getOrigin());
        }
    }
}
