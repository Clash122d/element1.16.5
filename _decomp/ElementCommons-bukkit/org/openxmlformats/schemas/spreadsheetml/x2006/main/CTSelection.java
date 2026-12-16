// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTSelection extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctselectionca2btype");
    
    STPane.Enum getPane();
    
    STPane xgetPane();
    
    boolean isSetPane();
    
    void setPane(final STPane.Enum p0);
    
    void xsetPane(final STPane p0);
    
    void unsetPane();
    
    String getActiveCell();
    
    STCellRef xgetActiveCell();
    
    boolean isSetActiveCell();
    
    void setActiveCell(final String p0);
    
    void xsetActiveCell(final STCellRef p0);
    
    void unsetActiveCell();
    
    long getActiveCellId();
    
    XmlUnsignedInt xgetActiveCellId();
    
    boolean isSetActiveCellId();
    
    void setActiveCellId(final long p0);
    
    void xsetActiveCellId(final XmlUnsignedInt p0);
    
    void unsetActiveCellId();
    
    List getSqref();
    
    STSqref xgetSqref();
    
    boolean isSetSqref();
    
    void setSqref(final List p0);
    
    void xsetSqref(final STSqref p0);
    
    void unsetSqref();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTSelection newInstance() {
            return (CTSelection)getTypeLoader().newInstance(CTSelection.type, null);
        }
        
        public static CTSelection newInstance(final XmlOptions options) {
            return (CTSelection)getTypeLoader().newInstance(CTSelection.type, options);
        }
        
        public static CTSelection parse(final String xmlAsString) throws XmlException {
            return (CTSelection)getTypeLoader().parse(xmlAsString, CTSelection.type, null);
        }
        
        public static CTSelection parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTSelection)getTypeLoader().parse(xmlAsString, CTSelection.type, options);
        }
        
        public static CTSelection parse(final File file) throws XmlException, IOException {
            return (CTSelection)getTypeLoader().parse(file, CTSelection.type, null);
        }
        
        public static CTSelection parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTSelection)getTypeLoader().parse(file, CTSelection.type, options);
        }
        
        public static CTSelection parse(final URL u) throws XmlException, IOException {
            return (CTSelection)getTypeLoader().parse(u, CTSelection.type, null);
        }
        
        public static CTSelection parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTSelection)getTypeLoader().parse(u, CTSelection.type, options);
        }
        
        public static CTSelection parse(final InputStream is) throws XmlException, IOException {
            return (CTSelection)getTypeLoader().parse(is, CTSelection.type, null);
        }
        
        public static CTSelection parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTSelection)getTypeLoader().parse(is, CTSelection.type, options);
        }
        
        public static CTSelection parse(final Reader r) throws XmlException, IOException {
            return (CTSelection)getTypeLoader().parse(r, CTSelection.type, null);
        }
        
        public static CTSelection parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTSelection)getTypeLoader().parse(r, CTSelection.type, options);
        }
        
        public static CTSelection parse(final XMLStreamReader sr) throws XmlException {
            return (CTSelection)getTypeLoader().parse(sr, CTSelection.type, null);
        }
        
        public static CTSelection parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTSelection)getTypeLoader().parse(sr, CTSelection.type, options);
        }
        
        public static CTSelection parse(final Node node) throws XmlException {
            return (CTSelection)getTypeLoader().parse(node, CTSelection.type, null);
        }
        
        public static CTSelection parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTSelection)getTypeLoader().parse(node, CTSelection.type, options);
        }
        
        private Factory() {
        }
    }
}
