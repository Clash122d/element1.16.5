// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.ri;

import org.codehaus.stax2.ri.evt.StartElementEventImpl;
import org.codehaus.stax2.evt.DTD2;
import javax.xml.namespace.NamespaceContext;
import javax.xml.stream.events.StartElement;
import org.codehaus.stax2.ri.evt.StartDocumentEventImpl;
import javax.xml.stream.events.StartDocument;
import org.codehaus.stax2.ri.evt.ProcInstrEventImpl;
import javax.xml.stream.events.ProcessingInstruction;
import org.codehaus.stax2.ri.evt.NamespaceEventImpl;
import org.codehaus.stax2.ri.evt.EntityReferenceEventImpl;
import javax.xml.stream.events.EntityReference;
import javax.xml.stream.events.EntityDeclaration;
import javax.xml.stream.events.Namespace;
import org.codehaus.stax2.ri.evt.EndElementEventImpl;
import javax.xml.stream.events.EndElement;
import java.util.Iterator;
import org.codehaus.stax2.ri.evt.EndDocumentEventImpl;
import javax.xml.stream.events.EndDocument;
import org.codehaus.stax2.ri.evt.DTDEventImpl;
import javax.xml.stream.events.DTD;
import org.codehaus.stax2.ri.evt.CommentEventImpl;
import javax.xml.stream.events.Comment;
import org.codehaus.stax2.ri.evt.CharactersEventImpl;
import javax.xml.stream.events.Characters;
import org.codehaus.stax2.ri.evt.AttributeEventImpl;
import javax.xml.stream.events.Attribute;
import javax.xml.namespace.QName;
import javax.xml.stream.Location;
import org.codehaus.stax2.evt.XMLEventFactory2;

public abstract class Stax2EventFactoryImpl extends XMLEventFactory2
{
    protected Location mLocation;
    
    @Override
    public Attribute createAttribute(final QName name, final String value) {
        return new AttributeEventImpl(this.mLocation, name, value, true);
    }
    
    @Override
    public Attribute createAttribute(final String localName, final String value) {
        return new AttributeEventImpl(this.mLocation, localName, null, null, value, true);
    }
    
    @Override
    public Attribute createAttribute(final String prefix, final String nsURI, final String localName, final String value) {
        return new AttributeEventImpl(this.mLocation, localName, nsURI, prefix, value, true);
    }
    
    @Override
    public Characters createCData(final String content) {
        return new CharactersEventImpl(this.mLocation, content, true);
    }
    
    @Override
    public Characters createCharacters(final String content) {
        return new CharactersEventImpl(this.mLocation, content, false);
    }
    
    @Override
    public Comment createComment(final String text) {
        return new CommentEventImpl(this.mLocation, text);
    }
    
    @Override
    public DTD createDTD(final String dtd) {
        return new DTDEventImpl(this.mLocation, dtd);
    }
    
    @Override
    public EndDocument createEndDocument() {
        return new EndDocumentEventImpl(this.mLocation);
    }
    
    @Override
    public EndElement createEndElement(final QName name, final Iterator namespaces) {
        return new EndElementEventImpl(this.mLocation, name, namespaces);
    }
    
    @Override
    public EndElement createEndElement(final String prefix, final String nsURI, final String localName) {
        return this.createEndElement(this.createQName(nsURI, localName, prefix), null);
    }
    
    @Override
    public EndElement createEndElement(final String prefix, final String nsURI, final String localName, final Iterator ns) {
        return this.createEndElement(this.createQName(nsURI, localName, prefix), ns);
    }
    
    @Override
    public EntityReference createEntityReference(final String name, final EntityDeclaration decl) {
        return new EntityReferenceEventImpl(this.mLocation, decl);
    }
    
    @Override
    public Characters createIgnorableSpace(final String content) {
        return CharactersEventImpl.createIgnorableWS(this.mLocation, content);
    }
    
    @Override
    public Namespace createNamespace(final String nsURI) {
        return NamespaceEventImpl.constructDefaultNamespace(this.mLocation, nsURI);
    }
    
    @Override
    public Namespace createNamespace(final String prefix, final String nsURI) {
        return NamespaceEventImpl.constructNamespace(this.mLocation, prefix, nsURI);
    }
    
    @Override
    public ProcessingInstruction createProcessingInstruction(final String target, final String data) {
        return new ProcInstrEventImpl(this.mLocation, target, data);
    }
    
    @Override
    public Characters createSpace(final String content) {
        return CharactersEventImpl.createNonIgnorableWS(this.mLocation, content);
    }
    
    @Override
    public StartDocument createStartDocument() {
        return new StartDocumentEventImpl(this.mLocation);
    }
    
    @Override
    public StartDocument createStartDocument(final String encoding) {
        return new StartDocumentEventImpl(this.mLocation, encoding);
    }
    
    @Override
    public StartDocument createStartDocument(final String encoding, final String version) {
        return new StartDocumentEventImpl(this.mLocation, encoding, version);
    }
    
    @Override
    public StartDocument createStartDocument(final String encoding, final String version, final boolean standalone) {
        return new StartDocumentEventImpl(this.mLocation, encoding, version, true, standalone);
    }
    
    @Override
    public StartElement createStartElement(final QName name, final Iterator attr, final Iterator ns) {
        return this.createStartElement(name, attr, ns, null);
    }
    
    @Override
    public StartElement createStartElement(final String prefix, final String nsURI, final String localName) {
        return this.createStartElement(this.createQName(nsURI, localName, prefix), null, null, null);
    }
    
    @Override
    public StartElement createStartElement(final String prefix, final String nsURI, final String localName, final Iterator attr, final Iterator ns) {
        return this.createStartElement(this.createQName(nsURI, localName, prefix), attr, ns, null);
    }
    
    @Override
    public StartElement createStartElement(final String prefix, final String nsURI, final String localName, final Iterator attr, final Iterator ns, final NamespaceContext nsCtxt) {
        return this.createStartElement(this.createQName(nsURI, localName, prefix), attr, ns, nsCtxt);
    }
    
    @Override
    public void setLocation(final Location loc) {
        this.mLocation = loc;
    }
    
    @Override
    public DTD2 createDTD(final String rootName, final String sysId, final String pubId, final String intSubset) {
        return new DTDEventImpl(this.mLocation, rootName, sysId, pubId, intSubset, null);
    }
    
    @Override
    public DTD2 createDTD(final String rootName, final String sysId, final String pubId, final String intSubset, final Object processedDTD) {
        return new DTDEventImpl(this.mLocation, rootName, sysId, pubId, intSubset, processedDTD);
    }
    
    protected abstract QName createQName(final String p0, final String p1);
    
    protected abstract QName createQName(final String p0, final String p1, final String p2);
    
    protected StartElement createStartElement(final QName name, final Iterator<?> attr, final Iterator<?> ns, final NamespaceContext ctxt) {
        return StartElementEventImpl.construct(this.mLocation, name, attr, ns, ctxt);
    }
}
