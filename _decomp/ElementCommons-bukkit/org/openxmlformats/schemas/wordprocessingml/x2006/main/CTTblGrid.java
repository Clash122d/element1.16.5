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
import org.apache.xmlbeans.SchemaType;

public interface CTTblGrid extends CTTblGridBase
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttblgrid2eeetype");
    
    CTTblGridChange getTblGridChange();
    
    boolean isSetTblGridChange();
    
    void setTblGridChange(final CTTblGridChange p0);
    
    CTTblGridChange addNewTblGridChange();
    
    void unsetTblGridChange();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTblGrid newInstance() {
            return (CTTblGrid)getTypeLoader().newInstance(CTTblGrid.type, null);
        }
        
        public static CTTblGrid newInstance(final XmlOptions options) {
            return (CTTblGrid)getTypeLoader().newInstance(CTTblGrid.type, options);
        }
        
        public static CTTblGrid parse(final String xmlAsString) throws XmlException {
            return (CTTblGrid)getTypeLoader().parse(xmlAsString, CTTblGrid.type, null);
        }
        
        public static CTTblGrid parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTblGrid)getTypeLoader().parse(xmlAsString, CTTblGrid.type, options);
        }
        
        public static CTTblGrid parse(final File file) throws XmlException, IOException {
            return (CTTblGrid)getTypeLoader().parse(file, CTTblGrid.type, null);
        }
        
        public static CTTblGrid parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGrid)getTypeLoader().parse(file, CTTblGrid.type, options);
        }
        
        public static CTTblGrid parse(final URL u) throws XmlException, IOException {
            return (CTTblGrid)getTypeLoader().parse(u, CTTblGrid.type, null);
        }
        
        public static CTTblGrid parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGrid)getTypeLoader().parse(u, CTTblGrid.type, options);
        }
        
        public static CTTblGrid parse(final InputStream is) throws XmlException, IOException {
            return (CTTblGrid)getTypeLoader().parse(is, CTTblGrid.type, null);
        }
        
        public static CTTblGrid parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGrid)getTypeLoader().parse(is, CTTblGrid.type, options);
        }
        
        public static CTTblGrid parse(final Reader r) throws XmlException, IOException {
            return (CTTblGrid)getTypeLoader().parse(r, CTTblGrid.type, null);
        }
        
        public static CTTblGrid parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTblGrid)getTypeLoader().parse(r, CTTblGrid.type, options);
        }
        
        public static CTTblGrid parse(final XMLStreamReader sr) throws XmlException {
            return (CTTblGrid)getTypeLoader().parse(sr, CTTblGrid.type, null);
        }
        
        public static CTTblGrid parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTblGrid)getTypeLoader().parse(sr, CTTblGrid.type, options);
        }
        
        public static CTTblGrid parse(final Node node) throws XmlException {
            return (CTTblGrid)getTypeLoader().parse(node, CTTblGrid.type, null);
        }
        
        public static CTTblGrid parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTblGrid)getTypeLoader().parse(node, CTTblGrid.type, options);
        }
        
        private Factory() {
        }
    }
}
