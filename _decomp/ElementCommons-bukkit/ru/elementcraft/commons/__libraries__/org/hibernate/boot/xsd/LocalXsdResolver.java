// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.xsd;

import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import java.io.IOException;
import org.xml.sax.SAXException;
import javax.xml.transform.Source;
import javax.xml.validation.SchemaFactory;
import javax.xml.transform.stream.StreamSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.xml.XsdException;
import javax.xml.validation.Schema;
import java.net.URL;

public class LocalXsdResolver
{
    public static String latestJpaVerison() {
        return "3.1";
    }
    
    public static boolean isValidJpaVersion(final String version) {
        switch (version) {
            case "1.0":
            case "2.0":
            case "2.1":
            case "2.2":
            case "3.0":
            case "3.1": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public static URL resolveLocalXsdUrl(String resourceName) {
        try {
            final URL url = LocalXsdResolver.class.getClassLoader().getResource(resourceName);
            if (url != null) {
                return url;
            }
        }
        catch (final Exception ex) {}
        if (resourceName.startsWith("/")) {
            resourceName = resourceName.substring(1);
            try {
                final URL url = LocalXsdResolver.class.getClassLoader().getResource(resourceName);
                if (url != null) {
                    return url;
                }
            }
            catch (final Exception ex2) {}
        }
        try {
            return new URL(resourceName);
        }
        catch (final Exception ex3) {
            return null;
        }
    }
    
    public static Schema resolveLocalXsdSchema(final String schemaResourceName) {
        final URL url = resolveLocalXsdUrl(schemaResourceName);
        if (url == null) {
            throw new XsdException("Unable to locate schema [" + schemaResourceName + "] via classpath", schemaResourceName);
        }
        try {
            final InputStream schemaStream = url.openStream();
            try {
                final StreamSource source = new StreamSource(url.openStream());
                final SchemaFactory schemaFactory = SchemaFactory.newInstance("http://www.w3.org/2001/XMLSchema");
                return schemaFactory.newSchema(source);
            }
            catch (final SAXException | IOException e) {
                throw new XsdException("Unable to load schema [" + schemaResourceName, (Throwable)e, schemaResourceName);
            }
            finally {
                try {
                    schemaStream.close();
                }
                catch (final IOException e2) {
                    Logger.getLogger(LocalXsdResolver.class).debugf("Problem closing schema stream [%s]", e2.toString());
                }
            }
        }
        catch (final IOException e3) {
            throw new XsdException("Stream error handling schema url [" + url.toExternalForm(), schemaResourceName);
        }
    }
    
    public static XsdDescriptor buildXsdDescriptor(final String resourceName, final String version, final String namespaceUri) {
        return new XsdDescriptor(resourceName, resolveLocalXsdSchema(resourceName), version, namespaceUri);
    }
}
