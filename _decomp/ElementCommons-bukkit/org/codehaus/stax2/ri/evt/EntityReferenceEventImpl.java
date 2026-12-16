// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import org.codehaus.stax2.XMLStreamWriter2;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.io.Writer;
import javax.xml.stream.Location;
import javax.xml.stream.events.EntityDeclaration;
import javax.xml.stream.events.EntityReference;

public class EntityReferenceEventImpl extends BaseEventImpl implements EntityReference
{
    protected final EntityDeclaration mDecl;
    
    public EntityReferenceEventImpl(final Location loc, final EntityDeclaration decl) {
        super(loc);
        this.mDecl = decl;
    }
    
    public EntityReferenceEventImpl(final Location loc, final String name) {
        super(loc);
        this.mDecl = new EntityDeclarationEventImpl(loc, name);
    }
    
    @Override
    public EntityDeclaration getDeclaration() {
        return this.mDecl;
    }
    
    @Override
    public String getName() {
        return this.mDecl.getName();
    }
    
    @Override
    public int getEventType() {
        return 9;
    }
    
    @Override
    public boolean isEntityReference() {
        return true;
    }
    
    @Override
    public void writeAsEncodedUnicode(final Writer w) throws XMLStreamException {
        try {
            w.write(38);
            w.write(this.getName());
            w.write(59);
        }
        catch (final IOException ie) {
            this.throwFromIOE(ie);
        }
    }
    
    @Override
    public void writeUsing(final XMLStreamWriter2 w) throws XMLStreamException {
        w.writeEntityRef(this.getName());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof EntityReference)) {
            return false;
        }
        final EntityReference other = (EntityReference)o;
        return this.getName().equals(other.getName());
    }
    
    @Override
    public int hashCode() {
        return this.getName().hashCode();
    }
}
