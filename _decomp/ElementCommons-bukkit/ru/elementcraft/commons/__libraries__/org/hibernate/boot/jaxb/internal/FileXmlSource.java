// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import java.io.InputStream;
import java.io.FileNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingNotFoundException;
import java.io.FileInputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import java.io.File;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.XmlSource;

public class FileXmlSource extends XmlSource
{
    private final File file;
    
    public FileXmlSource(final Origin origin, final File file) {
        super(origin);
        this.file = file;
    }
    
    @Override
    public Binding doBind(final Binder binder) {
        return doBind(binder, this.file, this.getOrigin());
    }
    
    public static Binding doBind(final Binder binder, final File file, final Origin origin) {
        FileInputStream fis;
        try {
            fis = new FileInputStream(file);
        }
        catch (final FileNotFoundException e) {
            throw new MappingNotFoundException(e, origin);
        }
        return InputStreamXmlSource.doBind(binder, fis, origin, true);
    }
}
