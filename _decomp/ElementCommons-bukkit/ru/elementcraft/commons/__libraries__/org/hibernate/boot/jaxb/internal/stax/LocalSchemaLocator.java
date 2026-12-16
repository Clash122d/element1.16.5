// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal.stax;

import java.io.InputStream;
import java.io.IOException;
import javax.xml.transform.Source;
import javax.xml.validation.SchemaFactory;
import javax.xml.transform.stream.StreamSource;
import javax.xml.validation.Schema;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class LocalSchemaLocator
{
    private static final Logger log;
    
    private LocalSchemaLocator() {
    }
    
    public static URL resolveLocalSchemaUrl(final String schemaResourceName) {
        final URL url = LocalSchemaLocator.class.getClassLoader().getResource(schemaResourceName);
        if (url == null) {
            throw new XmlInfrastructureException("Unable to locate schema [" + schemaResourceName + "] via classpath");
        }
        return url;
    }
    
    public static Schema resolveLocalSchema(final String schemaName) {
        return resolveLocalSchema(resolveLocalSchemaUrl(schemaName));
    }
    
    public static Schema resolveLocalSchema(final URL schemaUrl) {
        try {
            final InputStream schemaStream = schemaUrl.openStream();
            try {
                final StreamSource source = new StreamSource(schemaUrl.openStream());
                final SchemaFactory schemaFactory = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
                return schemaFactory.newSchema(source);
            }
            catch (final Exception e) {
                throw new XmlInfrastructureException("Unable to load schema [" + schemaUrl.toExternalForm(), (Throwable)e);
            }
            finally {
                try {
                    schemaStream.close();
                }
                catch (final IOException e2) {
                    LocalSchemaLocator.log.debugf("Problem closing schema stream - %s", e2.toString());
                }
            }
        }
        catch (final IOException e3) {
            throw new XmlInfrastructureException("Stream error handling schema url [" + schemaUrl.toExternalForm());
        }
    }
    
    static {
        log = Logger.getLogger(LocalSchemaLocator.class);
    }
}
