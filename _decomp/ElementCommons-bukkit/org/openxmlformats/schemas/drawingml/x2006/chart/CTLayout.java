// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart;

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
import org.apache.xmlbeans.XmlObject;

public interface CTLayout extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlayout3192type");
    
    CTManualLayout getManualLayout();
    
    boolean isSetManualLayout();
    
    void setManualLayout(final CTManualLayout p0);
    
    CTManualLayout addNewManualLayout();
    
    void unsetManualLayout();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLayout newInstance() {
            return (CTLayout)getTypeLoader().newInstance(CTLayout.type, null);
        }
        
        public static CTLayout newInstance(final XmlOptions options) {
            return (CTLayout)getTypeLoader().newInstance(CTLayout.type, options);
        }
        
        public static CTLayout parse(final String xmlAsString) throws XmlException {
            return (CTLayout)getTypeLoader().parse(xmlAsString, CTLayout.type, null);
        }
        
        public static CTLayout parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLayout)getTypeLoader().parse(xmlAsString, CTLayout.type, options);
        }
        
        public static CTLayout parse(final File file) throws XmlException, IOException {
            return (CTLayout)getTypeLoader().parse(file, CTLayout.type, null);
        }
        
        public static CTLayout parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLayout)getTypeLoader().parse(file, CTLayout.type, options);
        }
        
        public static CTLayout parse(final URL u) throws XmlException, IOException {
            return (CTLayout)getTypeLoader().parse(u, CTLayout.type, null);
        }
        
        public static CTLayout parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLayout)getTypeLoader().parse(u, CTLayout.type, options);
        }
        
        public static CTLayout parse(final InputStream is) throws XmlException, IOException {
            return (CTLayout)getTypeLoader().parse(is, CTLayout.type, null);
        }
        
        public static CTLayout parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLayout)getTypeLoader().parse(is, CTLayout.type, options);
        }
        
        public static CTLayout parse(final Reader r) throws XmlException, IOException {
            return (CTLayout)getTypeLoader().parse(r, CTLayout.type, null);
        }
        
        public static CTLayout parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLayout)getTypeLoader().parse(r, CTLayout.type, options);
        }
        
        public static CTLayout parse(final XMLStreamReader sr) throws XmlException {
            return (CTLayout)getTypeLoader().parse(sr, CTLayout.type, null);
        }
        
        public static CTLayout parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLayout)getTypeLoader().parse(sr, CTLayout.type, options);
        }
        
        public static CTLayout parse(final Node node) throws XmlException {
            return (CTLayout)getTypeLoader().parse(node, CTLayout.type, null);
        }
        
        public static CTLayout parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLayout)getTypeLoader().parse(node, CTLayout.type, options);
        }
        
        private Factory() {
        }
    }
}
