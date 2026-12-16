// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.archive.spi.InputStreamAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.XmlSource;

public class InputStreamAccessXmlSource extends XmlSource
{
    private final InputStreamAccess inputStreamAccess;
    
    public InputStreamAccessXmlSource(final Origin origin, final InputStreamAccess inputStreamAccess) {
        super(origin);
        this.inputStreamAccess = inputStreamAccess;
    }
    
    @Override
    public Binding doBind(final Binder binder) {
        return doBind(binder, this.inputStreamAccess, this.getOrigin());
    }
    
    public static Binding doBind(final Binder binder, final InputStreamAccess inputStreamAccess, final Origin origin) {
        return inputStreamAccess.fromStream(inputStream -> binder.bind(inputStream, origin));
    }
}
