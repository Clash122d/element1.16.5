// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import java.util.Iterator;
import java.io.IOException;
import org.codehaus.stax2.XMLStreamWriter2;
import javax.xml.stream.XMLStreamException;
import java.io.Writer;
import javax.xml.namespace.QName;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.EndElement;
import javax.xml.stream.events.Characters;
import javax.xml.stream.Location;
import org.codehaus.stax2.evt.XMLEvent2;

public abstract class BaseEventImpl implements XMLEvent2
{
    @Deprecated
    protected final Location mLocation;
    
    protected BaseEventImpl(final Location loc) {
        this.mLocation = loc;
    }
    
    @Override
    public Characters asCharacters() {
        return (Characters)this;
    }
    
    @Override
    public EndElement asEndElement() {
        return (EndElement)this;
    }
    
    @Override
    public StartElement asStartElement() {
        return (StartElement)this;
    }
    
    @Override
    public abstract int getEventType();
    
    @Override
    public Location getLocation() {
        return this.mLocation;
    }
    
    @Override
    public QName getSchemaType() {
        return null;
    }
    
    @Override
    public boolean isAttribute() {
        return false;
    }
    
    @Override
    public boolean isCharacters() {
        return false;
    }
    
    @Override
    public boolean isEndDocument() {
        return false;
    }
    
    @Override
    public boolean isEndElement() {
        return false;
    }
    
    @Override
    public boolean isEntityReference() {
        return false;
    }
    
    @Override
    public boolean isNamespace() {
        return false;
    }
    
    @Override
    public boolean isProcessingInstruction() {
        return false;
    }
    
    @Override
    public boolean isStartDocument() {
        return false;
    }
    
    @Override
    public boolean isStartElement() {
        return false;
    }
    
    @Override
    public abstract void writeAsEncodedUnicode(final Writer p0) throws XMLStreamException;
    
    @Override
    public abstract void writeUsing(final XMLStreamWriter2 p0) throws XMLStreamException;
    
    @Override
    public abstract boolean equals(final Object p0);
    
    @Override
    public abstract int hashCode();
    
    @Override
    public String toString() {
        return "[Stax Event #" + this.getEventType() + "]";
    }
    
    protected void throwFromIOE(final IOException ioe) throws XMLStreamException {
        throw new XMLStreamException(ioe.getMessage(), ioe);
    }
    
    protected static boolean stringsWithNullsEqual(final String s1, final String s2) {
        if (s1 == null || s1.length() == 0) {
            return s2 == null || s2.length() == 0;
        }
        return s2 != null && s1.equals(s2);
    }
    
    protected static boolean iteratedEquals(final Iterator<?> it1, final Iterator<?> it2) {
        if (it1 == null || it2 == null) {
            return it1 == it2;
        }
        while (it1.hasNext()) {
            if (!it2.hasNext()) {
                return false;
            }
            final Object o1 = it1.next();
            final Object o2 = it2.next();
            if (!o1.equals(o2)) {
                return false;
            }
        }
        return true;
    }
    
    protected static int addHash(final Iterator<?> it, final int baseHash) {
        int hash = baseHash;
        if (it != null) {
            while (it.hasNext()) {
                hash ^= it.next().hashCode();
            }
        }
        return hash;
    }
}
