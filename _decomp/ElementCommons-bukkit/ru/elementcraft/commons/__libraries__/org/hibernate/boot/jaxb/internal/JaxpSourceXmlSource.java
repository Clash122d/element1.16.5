// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binding;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.Binder;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.Origin;
import javax.xml.transform.Source;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.spi.XmlSource;

public class JaxpSourceXmlSource extends XmlSource
{
    private final Source jaxpSource;
    
    public JaxpSourceXmlSource(final Origin origin, final Source jaxpSource) {
        super(origin);
        this.jaxpSource = jaxpSource;
    }
    
    @Override
    public Binding doBind(final Binder binder) {
        return binder.bind(this.jaxpSource, this.getOrigin());
    }
}
