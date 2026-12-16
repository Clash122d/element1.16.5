// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import org.codehaus.stax2.XMLStreamWriter2;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.io.Writer;
import javax.xml.stream.Location;
import org.codehaus.stax2.evt.NotationDeclaration2;

public class NotationDeclarationEventImpl extends BaseEventImpl implements NotationDeclaration2
{
    final String mName;
    final String mPublicId;
    final String mSystemId;
    
    public NotationDeclarationEventImpl(final Location loc, final String name, final String pubId, final String sysId) {
        super(loc);
        this.mName = name;
        this.mPublicId = pubId;
        this.mSystemId = sysId;
    }
    
    @Override
    public String getName() {
        return this.mName;
    }
    
    @Override
    public String getPublicId() {
        return this.mPublicId;
    }
    
    @Override
    public String getSystemId() {
        return this.mSystemId;
    }
    
    @Override
    public String getBaseURI() {
        return "";
    }
    
    @Override
    public int getEventType() {
        return 14;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer w) throws XMLStreamException {
        try {
            w.write("<!NOTATION ");
            w.write(this.mName);
            if (this.mPublicId != null) {
                w.write("PUBLIC \"");
                w.write(this.mPublicId);
                w.write(34);
            }
            else {
                w.write("SYSTEM");
            }
            if (this.mSystemId != null) {
                w.write(" \"");
                w.write(this.mSystemId);
                w.write(34);
            }
            w.write(62);
        }
        catch (final IOException ie) {
            this.throwFromIOE(ie);
        }
    }
    
    @Override
    public void writeUsing(final XMLStreamWriter2 w) throws XMLStreamException {
        throw new XMLStreamException("Can not write notation declarations using an XMLStreamWriter");
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof NotationDeclaration2)) {
            return false;
        }
        final NotationDeclaration2 other = (NotationDeclaration2)o;
        return BaseEventImpl.stringsWithNullsEqual(this.getName(), other.getName()) && BaseEventImpl.stringsWithNullsEqual(this.getPublicId(), other.getPublicId()) && BaseEventImpl.stringsWithNullsEqual(this.getSystemId(), other.getSystemId()) && BaseEventImpl.stringsWithNullsEqual(this.getBaseURI(), other.getBaseURI());
    }
    
    @Override
    public int hashCode() {
        int hash = 0;
        if (this.mName != null) {
            hash ^= this.mName.hashCode();
        }
        if (this.mPublicId != null) {
            hash ^= this.mPublicId.hashCode();
        }
        if (this.mSystemId != null) {
            hash ^= this.mSystemId.hashCode();
        }
        return hash;
    }
}
