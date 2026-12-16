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
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTLegendEntry extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlegendentrya8e1type");
    
    CTUnsignedInt getIdx();
    
    void setIdx(final CTUnsignedInt p0);
    
    CTUnsignedInt addNewIdx();
    
    CTBoolean getDelete();
    
    boolean isSetDelete();
    
    void setDelete(final CTBoolean p0);
    
    CTBoolean addNewDelete();
    
    void unsetDelete();
    
    CTTextBody getTxPr();
    
    boolean isSetTxPr();
    
    void setTxPr(final CTTextBody p0);
    
    CTTextBody addNewTxPr();
    
    void unsetTxPr();
    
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
        
        public static CTLegendEntry newInstance() {
            return (CTLegendEntry)getTypeLoader().newInstance(CTLegendEntry.type, null);
        }
        
        public static CTLegendEntry newInstance(final XmlOptions options) {
            return (CTLegendEntry)getTypeLoader().newInstance(CTLegendEntry.type, options);
        }
        
        public static CTLegendEntry parse(final String xmlAsString) throws XmlException {
            return (CTLegendEntry)getTypeLoader().parse(xmlAsString, CTLegendEntry.type, null);
        }
        
        public static CTLegendEntry parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLegendEntry)getTypeLoader().parse(xmlAsString, CTLegendEntry.type, options);
        }
        
        public static CTLegendEntry parse(final File file) throws XmlException, IOException {
            return (CTLegendEntry)getTypeLoader().parse(file, CTLegendEntry.type, null);
        }
        
        public static CTLegendEntry parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLegendEntry)getTypeLoader().parse(file, CTLegendEntry.type, options);
        }
        
        public static CTLegendEntry parse(final URL u) throws XmlException, IOException {
            return (CTLegendEntry)getTypeLoader().parse(u, CTLegendEntry.type, null);
        }
        
        public static CTLegendEntry parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLegendEntry)getTypeLoader().parse(u, CTLegendEntry.type, options);
        }
        
        public static CTLegendEntry parse(final InputStream is) throws XmlException, IOException {
            return (CTLegendEntry)getTypeLoader().parse(is, CTLegendEntry.type, null);
        }
        
        public static CTLegendEntry parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLegendEntry)getTypeLoader().parse(is, CTLegendEntry.type, options);
        }
        
        public static CTLegendEntry parse(final Reader r) throws XmlException, IOException {
            return (CTLegendEntry)getTypeLoader().parse(r, CTLegendEntry.type, null);
        }
        
        public static CTLegendEntry parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLegendEntry)getTypeLoader().parse(r, CTLegendEntry.type, options);
        }
        
        public static CTLegendEntry parse(final XMLStreamReader sr) throws XmlException {
            return (CTLegendEntry)getTypeLoader().parse(sr, CTLegendEntry.type, null);
        }
        
        public static CTLegendEntry parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLegendEntry)getTypeLoader().parse(sr, CTLegendEntry.type, options);
        }
        
        public static CTLegendEntry parse(final Node node) throws XmlException {
            return (CTLegendEntry)getTypeLoader().parse(node, CTLegendEntry.type, null);
        }
        
        public static CTLegendEntry parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLegendEntry)getTypeLoader().parse(node, CTLegendEntry.type, options);
        }
        
        private Factory() {
        }
    }
}
