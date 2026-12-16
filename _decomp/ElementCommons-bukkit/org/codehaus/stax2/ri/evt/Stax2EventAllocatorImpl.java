// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri.evt;

import javax.xml.namespace.QName;
import java.util.List;
import javax.xml.namespace.NamespaceContext;
import java.util.Iterator;
import org.codehaus.stax2.ri.EmptyIterator;
import javax.xml.stream.events.Namespace;
import javax.xml.stream.events.Attribute;
import java.util.ArrayList;
import javax.xml.stream.events.StartElement;
import org.codehaus.stax2.DTDInfo;
import org.codehaus.stax2.XMLStreamReader2;
import javax.xml.stream.events.DTD;
import javax.xml.stream.events.EntityReference;
import javax.xml.stream.util.XMLEventConsumer;
import javax.xml.stream.Location;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.XMLEvent;
import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.util.XMLEventAllocator;

public class Stax2EventAllocatorImpl implements XMLEventAllocator, XMLStreamConstants
{
    @Override
    public XMLEvent allocate(final XMLStreamReader r) throws XMLStreamException {
        final Location loc = this.getLocation(r);
        switch (r.getEventType()) {
            case 12: {
                return new CharactersEventImpl(loc, r.getText(), true);
            }
            case 4: {
                return new CharactersEventImpl(loc, r.getText(), false);
            }
            case 5: {
                return new CommentEventImpl(loc, r.getText());
            }
            case 11: {
                return this.createDTD(r, loc);
            }
            case 8: {
                return new EndDocumentEventImpl(loc);
            }
            case 2: {
                return new EndElementEventImpl(loc, r);
            }
            case 3: {
                return new ProcInstrEventImpl(loc, r.getPITarget(), r.getPIData());
            }
            case 6: {
                final CharactersEventImpl ch = new CharactersEventImpl(loc, r.getText(), false);
                ch.setWhitespaceStatus(true);
                return ch;
            }
            case 7: {
                return new StartDocumentEventImpl(loc, r);
            }
            case 1: {
                return this.createStartElement(r, loc);
            }
            case 9: {
                return this.createEntityReference(r, loc);
            }
            default: {
                throw new XMLStreamException("Unrecognized event type " + r.getEventType() + ".");
            }
        }
    }
    
    @Override
    public void allocate(final XMLStreamReader r, final XMLEventConsumer consumer) throws XMLStreamException {
        consumer.add(this.allocate(r));
    }
    
    @Override
    public XMLEventAllocator newInstance() {
        return new Stax2EventAllocatorImpl();
    }
    
    protected Location getLocation(final XMLStreamReader r) {
        return r.getLocation();
    }
    
    protected EntityReference createEntityReference(final XMLStreamReader r, final Location loc) throws XMLStreamException {
        return new EntityReferenceEventImpl(loc, r.getLocalName());
    }
    
    protected DTD createDTD(final XMLStreamReader r, final Location loc) throws XMLStreamException {
        if (r instanceof XMLStreamReader2) {
            final XMLStreamReader2 sr2 = (XMLStreamReader2)r;
            final DTDInfo dtd = sr2.getDTDInfo();
            return new DTDEventImpl(loc, dtd.getDTDRootName(), dtd.getDTDSystemId(), dtd.getDTDPublicId(), dtd.getDTDInternalSubset(), dtd.getProcessedDTD());
        }
        return new DTDEventImpl(loc, null, r.getText());
    }
    
    protected StartElement createStartElement(final XMLStreamReader r, final Location loc) throws XMLStreamException {
        NamespaceContext nsCtxt = null;
        if (r instanceof XMLStreamReader2) {
            nsCtxt = ((XMLStreamReader2)r).getNonTransientNamespaceContext();
        }
        final int attrCount = r.getAttributeCount();
        List<Attribute> attrs;
        if (attrCount < 1) {
            attrs = null;
        }
        else {
            attrs = new ArrayList<Attribute>(attrCount);
            for (int i = 0; i < attrCount; ++i) {
                final QName aname = r.getAttributeName(i);
                attrs.add(new AttributeEventImpl(loc, aname, r.getAttributeValue(i), r.isAttributeSpecified(i)));
            }
        }
        final int nsCount = r.getNamespaceCount();
        List<Namespace> ns;
        if (nsCount < 1) {
            ns = null;
        }
        else {
            ns = new ArrayList<Namespace>(nsCount);
            for (int j = 0; j < nsCount; ++j) {
                ns.add(NamespaceEventImpl.constructNamespace(loc, r.getNamespacePrefix(j), r.getNamespaceURI(j)));
            }
        }
        return StartElementEventImpl.construct(loc, r.getName(), (attrs == null) ? EmptyIterator.getInstance() : attrs.iterator(), (ns == null) ? EmptyIterator.getInstance() : ns.iterator(), nsCtxt);
    }
}
