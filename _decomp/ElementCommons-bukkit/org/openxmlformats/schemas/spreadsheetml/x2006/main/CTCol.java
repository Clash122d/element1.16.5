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
import org.apache.xmlbeans.XmlUnsignedByte;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCol extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcola95ftype");
    
    long getMin();
    
    XmlUnsignedInt xgetMin();
    
    void setMin(final long p0);
    
    void xsetMin(final XmlUnsignedInt p0);
    
    long getMax();
    
    XmlUnsignedInt xgetMax();
    
    void setMax(final long p0);
    
    void xsetMax(final XmlUnsignedInt p0);
    
    double getWidth();
    
    XmlDouble xgetWidth();
    
    boolean isSetWidth();
    
    void setWidth(final double p0);
    
    void xsetWidth(final XmlDouble p0);
    
    void unsetWidth();
    
    long getStyle();
    
    XmlUnsignedInt xgetStyle();
    
    boolean isSetStyle();
    
    void setStyle(final long p0);
    
    void xsetStyle(final XmlUnsignedInt p0);
    
    void unsetStyle();
    
    boolean getHidden();
    
    XmlBoolean xgetHidden();
    
    boolean isSetHidden();
    
    void setHidden(final boolean p0);
    
    void xsetHidden(final XmlBoolean p0);
    
    void unsetHidden();
    
    boolean getBestFit();
    
    XmlBoolean xgetBestFit();
    
    boolean isSetBestFit();
    
    void setBestFit(final boolean p0);
    
    void xsetBestFit(final XmlBoolean p0);
    
    void unsetBestFit();
    
    boolean getCustomWidth();
    
    XmlBoolean xgetCustomWidth();
    
    boolean isSetCustomWidth();
    
    void setCustomWidth(final boolean p0);
    
    void xsetCustomWidth(final XmlBoolean p0);
    
    void unsetCustomWidth();
    
    boolean getPhonetic();
    
    XmlBoolean xgetPhonetic();
    
    boolean isSetPhonetic();
    
    void setPhonetic(final boolean p0);
    
    void xsetPhonetic(final XmlBoolean p0);
    
    void unsetPhonetic();
    
    short getOutlineLevel();
    
    XmlUnsignedByte xgetOutlineLevel();
    
    boolean isSetOutlineLevel();
    
    void setOutlineLevel(final short p0);
    
    void xsetOutlineLevel(final XmlUnsignedByte p0);
    
    void unsetOutlineLevel();
    
    boolean getCollapsed();
    
    XmlBoolean xgetCollapsed();
    
    boolean isSetCollapsed();
    
    void setCollapsed(final boolean p0);
    
    void xsetCollapsed(final XmlBoolean p0);
    
    void unsetCollapsed();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCol newInstance() {
            return (CTCol)getTypeLoader().newInstance(CTCol.type, null);
        }
        
        public static CTCol newInstance(final XmlOptions options) {
            return (CTCol)getTypeLoader().newInstance(CTCol.type, options);
        }
        
        public static CTCol parse(final String xmlAsString) throws XmlException {
            return (CTCol)getTypeLoader().parse(xmlAsString, CTCol.type, null);
        }
        
        public static CTCol parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCol)getTypeLoader().parse(xmlAsString, CTCol.type, options);
        }
        
        public static CTCol parse(final File file) throws XmlException, IOException {
            return (CTCol)getTypeLoader().parse(file, CTCol.type, null);
        }
        
        public static CTCol parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCol)getTypeLoader().parse(file, CTCol.type, options);
        }
        
        public static CTCol parse(final URL u) throws XmlException, IOException {
            return (CTCol)getTypeLoader().parse(u, CTCol.type, null);
        }
        
        public static CTCol parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCol)getTypeLoader().parse(u, CTCol.type, options);
        }
        
        public static CTCol parse(final InputStream is) throws XmlException, IOException {
            return (CTCol)getTypeLoader().parse(is, CTCol.type, null);
        }
        
        public static CTCol parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCol)getTypeLoader().parse(is, CTCol.type, options);
        }
        
        public static CTCol parse(final Reader r) throws XmlException, IOException {
            return (CTCol)getTypeLoader().parse(r, CTCol.type, null);
        }
        
        public static CTCol parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCol)getTypeLoader().parse(r, CTCol.type, options);
        }
        
        public static CTCol parse(final XMLStreamReader sr) throws XmlException {
            return (CTCol)getTypeLoader().parse(sr, CTCol.type, null);
        }
        
        public static CTCol parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCol)getTypeLoader().parse(sr, CTCol.type, options);
        }
        
        public static CTCol parse(final Node node) throws XmlException {
            return (CTCol)getTypeLoader().parse(node, CTCol.type, null);
        }
        
        public static CTCol parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCol)getTypeLoader().parse(node, CTCol.type, options);
        }
        
        private Factory() {
        }
    }
}
