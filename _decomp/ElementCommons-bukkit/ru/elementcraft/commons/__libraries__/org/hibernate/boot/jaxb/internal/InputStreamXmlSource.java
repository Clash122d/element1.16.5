// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.InvalidMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.XmlSource;

public class InputStreamXmlSource extends XmlSource
{
    private static final Logger log;
    private final InputStream inputStream;
    private final boolean autoClose;
    
    public InputStreamXmlSource(final Origin origin, final InputStream inputStream, final boolean autoClose) {
        super(origin);
        this.inputStream = inputStream;
        this.autoClose = autoClose;
    }
    
    @Override
    public Binding doBind(final Binder binder) {
        return doBind(binder, this.inputStream, this.getOrigin(), this.autoClose);
    }
    
    public static Binding doBind(final Binder binder, final InputStream inputStream, final Origin origin, final boolean autoClose) {
        try {
            return binder.bind(inputStream, origin);
        }
        catch (final Exception e) {
            throw new InvalidMappingException(origin, e);
        }
        finally {
            if (autoClose) {
                try {
                    inputStream.close();
                }
                catch (final IOException ignore) {
                    InputStreamXmlSource.log.trace("Was unable to close input stream");
                }
            }
        }
    }
    
    static {
        log = CoreLogging.logger(InputStreamXmlSource.class);
    }
}
