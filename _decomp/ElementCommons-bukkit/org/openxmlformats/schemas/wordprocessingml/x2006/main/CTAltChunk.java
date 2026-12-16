// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTAltChunk extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctaltchunk5c24type");
    
    CTAltChunkPr getAltChunkPr();
    
    boolean isSetAltChunkPr();
    
    void setAltChunkPr(final CTAltChunkPr p0);
    
    CTAltChunkPr addNewAltChunkPr();
    
    void unsetAltChunkPr();
    
    String getId();
    
    STRelationshipId xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final STRelationshipId p0);
    
    void unsetId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAltChunk newInstance() {
            return (CTAltChunk)getTypeLoader().newInstance(CTAltChunk.type, null);
        }
        
        public static CTAltChunk newInstance(final XmlOptions options) {
            return (CTAltChunk)getTypeLoader().newInstance(CTAltChunk.type, options);
        }
        
        public static CTAltChunk parse(final String xmlAsString) throws XmlException {
            return (CTAltChunk)getTypeLoader().parse(xmlAsString, CTAltChunk.type, null);
        }
        
        public static CTAltChunk parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAltChunk)getTypeLoader().parse(xmlAsString, CTAltChunk.type, options);
        }
        
        public static CTAltChunk parse(final File file) throws XmlException, IOException {
            return (CTAltChunk)getTypeLoader().parse(file, CTAltChunk.type, null);
        }
        
        public static CTAltChunk parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAltChunk)getTypeLoader().parse(file, CTAltChunk.type, options);
        }
        
        public static CTAltChunk parse(final URL u) throws XmlException, IOException {
            return (CTAltChunk)getTypeLoader().parse(u, CTAltChunk.type, null);
        }
        
        public static CTAltChunk parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAltChunk)getTypeLoader().parse(u, CTAltChunk.type, options);
        }
        
        public static CTAltChunk parse(final InputStream is) throws XmlException, IOException {
            return (CTAltChunk)getTypeLoader().parse(is, CTAltChunk.type, null);
        }
        
        public static CTAltChunk parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAltChunk)getTypeLoader().parse(is, CTAltChunk.type, options);
        }
        
        public static CTAltChunk parse(final Reader r) throws XmlException, IOException {
            return (CTAltChunk)getTypeLoader().parse(r, CTAltChunk.type, null);
        }
        
        public static CTAltChunk parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAltChunk)getTypeLoader().parse(r, CTAltChunk.type, options);
        }
        
        public static CTAltChunk parse(final XMLStreamReader sr) throws XmlException {
            return (CTAltChunk)getTypeLoader().parse(sr, CTAltChunk.type, null);
        }
        
        public static CTAltChunk parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAltChunk)getTypeLoader().parse(sr, CTAltChunk.type, options);
        }
        
        public static CTAltChunk parse(final Node node) throws XmlException {
            return (CTAltChunk)getTypeLoader().parse(node, CTAltChunk.type, null);
        }
        
        public static CTAltChunk parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAltChunk)getTypeLoader().parse(node, CTAltChunk.type, options);
        }
        
        private Factory() {
        }
    }
}
