// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTableGrid extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttablegrid69a5type");
    
    List<CTTableCol> getGridColList();
    
    CTTableCol[] getGridColArray();
    
    CTTableCol getGridColArray(final int p0);
    
    int sizeOfGridColArray();
    
    void setGridColArray(final CTTableCol[] p0);
    
    void setGridColArray(final int p0, final CTTableCol p1);
    
    CTTableCol insertNewGridCol(final int p0);
    
    CTTableCol addNewGridCol();
    
    void removeGridCol(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTableGrid newInstance() {
            return (CTTableGrid)getTypeLoader().newInstance(CTTableGrid.type, null);
        }
        
        public static CTTableGrid newInstance(final XmlOptions options) {
            return (CTTableGrid)getTypeLoader().newInstance(CTTableGrid.type, options);
        }
        
        public static CTTableGrid parse(final String xmlAsString) throws XmlException {
            return (CTTableGrid)getTypeLoader().parse(xmlAsString, CTTableGrid.type, null);
        }
        
        public static CTTableGrid parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTableGrid)getTypeLoader().parse(xmlAsString, CTTableGrid.type, options);
        }
        
        public static CTTableGrid parse(final File file) throws XmlException, IOException {
            return (CTTableGrid)getTypeLoader().parse(file, CTTableGrid.type, null);
        }
        
        public static CTTableGrid parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTableGrid)getTypeLoader().parse(file, CTTableGrid.type, options);
        }
        
        public static CTTableGrid parse(final URL u) throws XmlException, IOException {
            return (CTTableGrid)getTypeLoader().parse(u, CTTableGrid.type, null);
        }
        
        public static CTTableGrid parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTableGrid)getTypeLoader().parse(u, CTTableGrid.type, options);
        }
        
        public static CTTableGrid parse(final InputStream is) throws XmlException, IOException {
            return (CTTableGrid)getTypeLoader().parse(is, CTTableGrid.type, null);
        }
        
        public static CTTableGrid parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTableGrid)getTypeLoader().parse(is, CTTableGrid.type, options);
        }
        
        public static CTTableGrid parse(final Reader r) throws XmlException, IOException {
            return (CTTableGrid)getTypeLoader().parse(r, CTTableGrid.type, null);
        }
        
        public static CTTableGrid parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTableGrid)getTypeLoader().parse(r, CTTableGrid.type, options);
        }
        
        public static CTTableGrid parse(final XMLStreamReader sr) throws XmlException {
            return (CTTableGrid)getTypeLoader().parse(sr, CTTableGrid.type, null);
        }
        
        public static CTTableGrid parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTableGrid)getTypeLoader().parse(sr, CTTableGrid.type, options);
        }
        
        public static CTTableGrid parse(final Node node) throws XmlException {
            return (CTTableGrid)getTypeLoader().parse(node, CTTableGrid.type, null);
        }
        
        public static CTTableGrid parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTableGrid)getTypeLoader().parse(node, CTTableGrid.type, options);
        }
        
        private Factory() {
        }
    }
}
