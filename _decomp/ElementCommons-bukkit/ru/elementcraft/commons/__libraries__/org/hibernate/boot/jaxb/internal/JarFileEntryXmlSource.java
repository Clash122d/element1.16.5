// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import java.util.zip.ZipEntry;
import java.util.jar.JarFile;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.XmlSource;

public class JarFileEntryXmlSource extends XmlSource
{
    private final JarFile jarFile;
    private final ZipEntry jarFileEntry;
    
    public JarFileEntryXmlSource(final Origin origin, final JarFile jarFile, final ZipEntry jarFileEntry) {
        super(origin);
        this.jarFile = jarFile;
        this.jarFileEntry = jarFileEntry;
    }
    
    @Override
    public Binding doBind(final Binder binder) {
        InputStream stream;
        try {
            stream = this.jarFile.getInputStream(this.jarFileEntry);
        }
        catch (final IOException e) {
            throw new MappingException(String.format("Unable to open InputStream for jar file entry [%s : %s]", this.jarFile.getName(), this.jarFileEntry.getName()), e, this.getOrigin());
        }
        return InputStreamXmlSource.doBind(binder, stream, this.getOrigin(), true);
    }
}
