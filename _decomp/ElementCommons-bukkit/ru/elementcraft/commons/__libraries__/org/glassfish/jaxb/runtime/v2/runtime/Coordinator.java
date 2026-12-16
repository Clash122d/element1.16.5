// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEvent;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.helpers.ValidationEventImpl;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventLocator;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.ClassFactory;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventHandler;
import org.xml.sax.ErrorHandler;

public abstract class Coordinator implements ErrorHandler, ValidationEventHandler
{
    private final HashMap<Class<? extends XmlAdapter>, XmlAdapter> adapters;
    private static final ThreadLocal<Coordinator> activeTable;
    private Coordinator old;
    
    protected Coordinator() {
        this.adapters = new HashMap<Class<? extends XmlAdapter>, XmlAdapter>();
    }
    
    public final XmlAdapter putAdapter(final Class<? extends XmlAdapter> c, final XmlAdapter a) {
        if (a == null) {
            return this.adapters.remove(c);
        }
        return this.adapters.put(c, a);
    }
    
    public final <T extends XmlAdapter> T getAdapter(final Class<T> key) {
        T v = key.cast(this.adapters.get(key));
        if (v == null) {
            v = ClassFactory.create(key);
            this.putAdapter(key, v);
        }
        return v;
    }
    
    public <T extends XmlAdapter> boolean containsAdapter(final Class<T> type) {
        return this.adapters.containsKey(type);
    }
    
    protected final void pushCoordinator() {
        this.old = Coordinator.activeTable.get();
        Coordinator.activeTable.set(this);
    }
    
    protected final void popCoordinator() {
        if (this.old != null) {
            Coordinator.activeTable.set(this.old);
        }
        else {
            Coordinator.activeTable.remove();
        }
        this.old = null;
    }
    
    public static Coordinator _getInstance() {
        return Coordinator.activeTable.get();
    }
    
    protected abstract ValidationEventLocator getLocation();
    
    @Override
    public final void error(final SAXParseException exception) throws SAXException {
        this.propagateEvent(1, exception);
    }
    
    @Override
    public final void warning(final SAXParseException exception) throws SAXException {
        this.propagateEvent(0, exception);
    }
    
    @Override
    public final void fatalError(final SAXParseException exception) throws SAXException {
        this.propagateEvent(2, exception);
    }
    
    private void propagateEvent(final int severity, final SAXParseException saxException) throws SAXException {
        final ValidationEventImpl ve = new ValidationEventImpl(severity, saxException.getMessage(), this.getLocation());
        final Exception e = saxException.getException();
        if (e != null) {
            ve.setLinkedException(e);
        }
        else {
            ve.setLinkedException(saxException);
        }
        final boolean result = this.handleEvent(ve);
        if (!result) {
            throw saxException;
        }
    }
    
    static {
        activeTable = new ThreadLocal<Coordinator>();
    }
}
