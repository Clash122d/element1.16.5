// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.Name;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.XMLSerializer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.DatatypeConverterImpl;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.DefaultTransducedAccessor;

public final class TransducedAccessor_method_Integer<T> extends DefaultTransducedAccessor<T>
{
    @Override
    public String print(final T o) {
        return DatatypeConverterImpl._printInt(((Bean)o).get_int());
    }
    
    @Override
    public void parse(final T o, final CharSequence lexical) {
        ((Bean)o).set_int(DatatypeConverterImpl._parseInt(lexical));
    }
    
    @Override
    public boolean hasValue(final T o) {
        return true;
    }
    
    @Override
    public void writeLeafElement(final XMLSerializer w, final Name tagName, final T o, final String fieldName) throws SAXException, AccessorException, IOException, XMLStreamException {
        w.leafElement(tagName, ((Bean)o).get_int(), fieldName);
    }
}
