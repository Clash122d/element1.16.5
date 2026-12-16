// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime;

import javax.xml.namespace.QName;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import org.xml.sax.SAXException;
import ru.elementcraft.commons.__libraries__.com.sun.istack.NotNull;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.api.AccessorException;

public abstract class FilterTransducer<T> implements Transducer<T>
{
    protected final Transducer<T> core;
    
    protected FilterTransducer(final Transducer<T> core) {
        this.core = core;
    }
    
    @Override
    public boolean useNamespace() {
        return this.core.useNamespace();
    }
    
    @Override
    public void declareNamespace(final T o, final XMLSerializer w) throws AccessorException {
        this.core.declareNamespace(o, w);
    }
    
    @NotNull
    @Override
    public CharSequence print(@NotNull final T o) throws AccessorException {
        return this.core.print(o);
    }
    
    @Override
    public T parse(final CharSequence lexical) throws AccessorException, SAXException {
        return this.core.parse(lexical);
    }
    
    @Override
    public void writeText(final XMLSerializer w, final T o, final String fieldName) throws IOException, SAXException, XMLStreamException, AccessorException {
        this.core.writeText(w, o, fieldName);
    }
    
    @Override
    public void writeLeafElement(final XMLSerializer w, final Name tagName, final T o, final String fieldName) throws IOException, SAXException, XMLStreamException, AccessorException {
        this.core.writeLeafElement(w, tagName, o, fieldName);
    }
    
    @Override
    public QName getTypeName(final T instance) {
        return null;
    }
}
