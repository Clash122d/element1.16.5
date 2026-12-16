// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.DatatypeConverterImpl;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.DefaultTransducedAccessor;

public final class TransducedAccessor_method_Double<T> extends DefaultTransducedAccessor<T>
{
    @Override
    public String print(final T o) {
        return DatatypeConverterImpl._printDouble(((Bean)o).get_double());
    }
    
    @Override
    public void parse(final T o, final CharSequence lexical) {
        ((Bean)o).set_double(DatatypeConverterImpl._parseDouble(lexical));
    }
    
    @Override
    public boolean hasValue(final T o) {
        return true;
    }
}
