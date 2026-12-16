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
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPane extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpaneaab1type");
    
    double getXSplit();
    
    XmlDouble xgetXSplit();
    
    boolean isSetXSplit();
    
    void setXSplit(final double p0);
    
    void xsetXSplit(final XmlDouble p0);
    
    void unsetXSplit();
    
    double getYSplit();
    
    XmlDouble xgetYSplit();
    
    boolean isSetYSplit();
    
    void setYSplit(final double p0);
    
    void xsetYSplit(final XmlDouble p0);
    
    void unsetYSplit();
    
    String getTopLeftCell();
    
    STCellRef xgetTopLeftCell();
    
    boolean isSetTopLeftCell();
    
    void setTopLeftCell(final String p0);
    
    void xsetTopLeftCell(final STCellRef p0);
    
    void unsetTopLeftCell();
    
    STPane.Enum getActivePane();
    
    STPane xgetActivePane();
    
    boolean isSetActivePane();
    
    void setActivePane(final STPane.Enum p0);
    
    void xsetActivePane(final STPane p0);
    
    void unsetActivePane();
    
    STPaneState.Enum getState();
    
    STPaneState xgetState();
    
    boolean isSetState();
    
    void setState(final STPaneState.Enum p0);
    
    void xsetState(final STPaneState p0);
    
    void unsetState();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPane newInstance() {
            return (CTPane)getTypeLoader().newInstance(CTPane.type, null);
        }
        
        public static CTPane newInstance(final XmlOptions options) {
            return (CTPane)getTypeLoader().newInstance(CTPane.type, options);
        }
        
        public static CTPane parse(final String xmlAsString) throws XmlException {
            return (CTPane)getTypeLoader().parse(xmlAsString, CTPane.type, null);
        }
        
        public static CTPane parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPane)getTypeLoader().parse(xmlAsString, CTPane.type, options);
        }
        
        public static CTPane parse(final File file) throws XmlException, IOException {
            return (CTPane)getTypeLoader().parse(file, CTPane.type, null);
        }
        
        public static CTPane parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPane)getTypeLoader().parse(file, CTPane.type, options);
        }
        
        public static CTPane parse(final URL u) throws XmlException, IOException {
            return (CTPane)getTypeLoader().parse(u, CTPane.type, null);
        }
        
        public static CTPane parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPane)getTypeLoader().parse(u, CTPane.type, options);
        }
        
        public static CTPane parse(final InputStream is) throws XmlException, IOException {
            return (CTPane)getTypeLoader().parse(is, CTPane.type, null);
        }
        
        public static CTPane parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPane)getTypeLoader().parse(is, CTPane.type, options);
        }
        
        public static CTPane parse(final Reader r) throws XmlException, IOException {
            return (CTPane)getTypeLoader().parse(r, CTPane.type, null);
        }
        
        public static CTPane parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPane)getTypeLoader().parse(r, CTPane.type, options);
        }
        
        public static CTPane parse(final XMLStreamReader sr) throws XmlException {
            return (CTPane)getTypeLoader().parse(sr, CTPane.type, null);
        }
        
        public static CTPane parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPane)getTypeLoader().parse(sr, CTPane.type, options);
        }
        
        public static CTPane parse(final Node node) throws XmlException {
            return (CTPane)getTypeLoader().parse(node, CTPane.type, null);
        }
        
        public static CTPane parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPane)getTypeLoader().parse(node, CTPane.type, options);
        }
        
        private Factory() {
        }
    }
}
