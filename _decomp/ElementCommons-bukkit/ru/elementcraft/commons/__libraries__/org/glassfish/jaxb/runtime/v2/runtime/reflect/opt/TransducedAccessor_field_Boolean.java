// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.opt;

import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.DatatypeConverterImpl;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.reflect.DefaultTransducedAccessor;

public final class TransducedAccessor_field_Boolean<T> extends DefaultTransducedAccessor<T>
{
    @Override
    public String print(final T o) {
        return DatatypeConverterImpl._printBoolean(((Bean)o).f_boolean);
    }
    
    @Override
    public void parse(final T o, final CharSequence lexical) {
        final Boolean b = DatatypeConverterImpl._parseBoolean(lexical);
        if (b != null) {
            ((Bean)o).f_boolean = b;
        }
    }
    
    @Override
    public boolean hasValue(final Object o) {
        return true;
    }
}
