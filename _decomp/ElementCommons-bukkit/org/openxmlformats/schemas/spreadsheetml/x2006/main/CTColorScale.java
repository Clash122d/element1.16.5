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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTColorScale extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcolorscale1a70type");
    
    List<CTCfvo> getCfvoList();
    
    CTCfvo[] getCfvoArray();
    
    CTCfvo getCfvoArray(final int p0);
    
    int sizeOfCfvoArray();
    
    void setCfvoArray(final CTCfvo[] p0);
    
    void setCfvoArray(final int p0, final CTCfvo p1);
    
    CTCfvo insertNewCfvo(final int p0);
    
    CTCfvo addNewCfvo();
    
    void removeCfvo(final int p0);
    
    List<CTColor> getColorList();
    
    CTColor[] getColorArray();
    
    CTColor getColorArray(final int p0);
    
    int sizeOfColorArray();
    
    void setColorArray(final CTColor[] p0);
    
    void setColorArray(final int p0, final CTColor p1);
    
    CTColor insertNewColor(final int p0);
    
    CTColor addNewColor();
    
    void removeColor(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTColorScale newInstance() {
            return (CTColorScale)getTypeLoader().newInstance(CTColorScale.type, null);
        }
        
        public static CTColorScale newInstance(final XmlOptions options) {
            return (CTColorScale)getTypeLoader().newInstance(CTColorScale.type, options);
        }
        
        public static CTColorScale parse(final String xmlAsString) throws XmlException {
            return (CTColorScale)getTypeLoader().parse(xmlAsString, CTColorScale.type, null);
        }
        
        public static CTColorScale parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTColorScale)getTypeLoader().parse(xmlAsString, CTColorScale.type, options);
        }
        
        public static CTColorScale parse(final File file) throws XmlException, IOException {
            return (CTColorScale)getTypeLoader().parse(file, CTColorScale.type, null);
        }
        
        public static CTColorScale parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTColorScale)getTypeLoader().parse(file, CTColorScale.type, options);
        }
        
        public static CTColorScale parse(final URL u) throws XmlException, IOException {
            return (CTColorScale)getTypeLoader().parse(u, CTColorScale.type, null);
        }
        
        public static CTColorScale parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTColorScale)getTypeLoader().parse(u, CTColorScale.type, options);
        }
        
        public static CTColorScale parse(final InputStream is) throws XmlException, IOException {
            return (CTColorScale)getTypeLoader().parse(is, CTColorScale.type, null);
        }
        
        public static CTColorScale parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTColorScale)getTypeLoader().parse(is, CTColorScale.type, options);
        }
        
        public static CTColorScale parse(final Reader r) throws XmlException, IOException {
            return (CTColorScale)getTypeLoader().parse(r, CTColorScale.type, null);
        }
        
        public static CTColorScale parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTColorScale)getTypeLoader().parse(r, CTColorScale.type, options);
        }
        
        public static CTColorScale parse(final XMLStreamReader sr) throws XmlException {
            return (CTColorScale)getTypeLoader().parse(sr, CTColorScale.type, null);
        }
        
        public static CTColorScale parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTColorScale)getTypeLoader().parse(sr, CTColorScale.type, options);
        }
        
        public static CTColorScale parse(final Node node) throws XmlException {
            return (CTColorScale)getTypeLoader().parse(node, CTColorScale.type, null);
        }
        
        public static CTColorScale parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTColorScale)getTypeLoader().parse(node, CTColorScale.type, options);
        }
        
        private Factory() {
        }
    }
}
