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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTblGridCol extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttblgridcolbfectype");
    
    Object getW();
    
    STTwipsMeasure xgetW();
    
    boolean isSetW();
    
    void setW(final Object p0);
    
    void xsetW(final STTwipsMeasure p0);
    
    void unsetW();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblGridCol newInstance() {
            return (CTTblGridCol)getTypeLoader().newInstance(CTTblGridCol.type, null);
        }
        
        public static CTTblGridCol newInstance(final XmlOptions options) {
            return (CTTblGridCol)getTypeLoader().newInstance(CTTblGridCol.type, options);
        }
        
        public static CTTblGridCol parse(final String xmlAsString) throws XmlException {
            return (CTTblGridCol)getTypeLoader().parse(xmlAsString, CTTblGridCol.type, null);
        }
        
        public static CTTblGridCol parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblGridCol)getTypeLoader().parse(xmlAsString, CTTblGridCol.type, options);
        }
        
        public static CTTblGridCol parse(final File file) throws XmlException, IOException {
            return (CTTblGridCol)getTypeLoader().parse(file, CTTblGridCol.type, null);
        }
        
        public static CTTblGridCol parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGridCol)getTypeLoader().parse(file, CTTblGridCol.type, options);
        }
        
        public static CTTblGridCol parse(final URL u) throws XmlException, IOException {
            return (CTTblGridCol)getTypeLoader().parse(u, CTTblGridCol.type, null);
        }
        
        public static CTTblGridCol parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGridCol)getTypeLoader().parse(u, CTTblGridCol.type, options);
        }
        
        public static CTTblGridCol parse(final InputStream is) throws XmlException, IOException {
            return (CTTblGridCol)getTypeLoader().parse(is, CTTblGridCol.type, null);
        }
        
        public static CTTblGridCol parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGridCol)getTypeLoader().parse(is, CTTblGridCol.type, options);
        }
        
        public static CTTblGridCol parse(final Reader r) throws XmlException, IOException {
            return (CTTblGridCol)getTypeLoader().parse(r, CTTblGridCol.type, null);
        }
        
        public static CTTblGridCol parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGridCol)getTypeLoader().parse(r, CTTblGridCol.type, options);
        }
        
        public static CTTblGridCol parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblGridCol)getTypeLoader().parse(sr, CTTblGridCol.type, null);
        }
        
        public static CTTblGridCol parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblGridCol)getTypeLoader().parse(sr, CTTblGridCol.type, options);
        }
        
        public static CTTblGridCol parse(final Node node) throws XmlException {
            return (CTTblGridCol)getTypeLoader().parse(node, CTTblGridCol.type, null);
        }
        
        public static CTTblGridCol parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblGridCol)getTypeLoader().parse(node, CTTblGridCol.type, options);
        }
        
        private Factory() {
        }
    }
}
