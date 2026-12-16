// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import java.io.StringWriter;
import org.codehaus.stax2.XMLStreamWriter2;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.io.Writer;
import javax.xml.stream.Location;
import javax.xml.stream.events.EntityDeclaration;

public class EntityDeclarationEventImpl extends BaseEventImpl implements EntityDeclaration
{
    protected final String mName;
    
    public EntityDeclarationEventImpl(final Location loc, final String name) {
        super(loc);
        this.mName = name;
    }
    
    @Override
    public String getBaseURI() {
        return "";
    }
    
    @Override
    public String getName() {
        return this.mName;
    }
    
    @Override
    public String getNotationName() {
        return null;
    }
    
    @Override
    public String getPublicId() {
        return null;
    }
    
    @Override
    public String getReplacementText() {
        return null;
    }
    
    @Override
    public String getSystemId() {
        return null;
    }
    
    @Override
    public int getEventType() {
        return 15;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer w) throws XMLStreamException {
        try {
            w.write("<!ENTITY ");
            w.write(this.getName());
            w.write(" \"");
            final String content = this.getReplacementText();
            if (content != null) {
                w.write(content);
            }
            w.write("\">");
        }
        catch (final IOException ie) {
            this.throwFromIOE(ie);
        }
    }
    
    @Override
    public void writeUsing(final XMLStreamWriter2 w) throws XMLStreamException {
        final StringWriter strw = new StringWriter();
        this.writeAsEncodedUnicode(strw);
        w.writeRaw(strw.toString());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof EntityDeclaration)) {
            return false;
        }
        final EntityDeclaration other = (EntityDeclaration)o;
        return BaseEventImpl.stringsWithNullsEqual(this.getName(), other.getName()) && BaseEventImpl.stringsWithNullsEqual(this.getBaseURI(), other.getBaseURI()) && BaseEventImpl.stringsWithNullsEqual(this.getNotationName(), other.getNotationName()) && BaseEventImpl.stringsWithNullsEqual(this.getPublicId(), other.getPublicId()) && BaseEventImpl.stringsWithNullsEqual(this.getReplacementText(), other.getReplacementText()) && BaseEventImpl.stringsWithNullsEqual(this.getSystemId(), other.getSystemId());
    }
    
    @Override
    public int hashCode() {
        return this.mName.hashCode();
    }
}
