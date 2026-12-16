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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTItem extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctitemc69ctype");
    
    String getN();
    
    STXstring xgetN();
    
    boolean isSetN();
    
    void setN(final String p0);
    
    void xsetN(final STXstring p0);
    
    void unsetN();
    
    STItemType.Enum getT();
    
    STItemType xgetT();
    
    boolean isSetT();
    
    void setT(final STItemType.Enum p0);
    
    void xsetT(final STItemType p0);
    
    void unsetT();
    
    boolean getH();
    
    XmlBoolean xgetH();
    
    boolean isSetH();
    
    void setH(final boolean p0);
    
    void xsetH(final XmlBoolean p0);
    
    void unsetH();
    
    boolean getS();
    
    XmlBoolean xgetS();
    
    boolean isSetS();
    
    void setS(final boolean p0);
    
    void xsetS(final XmlBoolean p0);
    
    void unsetS();
    
    boolean getSd();
    
    XmlBoolean xgetSd();
    
    boolean isSetSd();
    
    void setSd(final boolean p0);
    
    void xsetSd(final XmlBoolean p0);
    
    void unsetSd();
    
    boolean getF();
    
    XmlBoolean xgetF();
    
    boolean isSetF();
    
    void setF(final boolean p0);
    
    void xsetF(final XmlBoolean p0);
    
    void unsetF();
    
    boolean getM();
    
    XmlBoolean xgetM();
    
    boolean isSetM();
    
    void setM(final boolean p0);
    
    void xsetM(final XmlBoolean p0);
    
    void unsetM();
    
    boolean getC();
    
    XmlBoolean xgetC();
    
    boolean isSetC();
    
    void setC(final boolean p0);
    
    void xsetC(final XmlBoolean p0);
    
    void unsetC();
    
    long getX();
    
    XmlUnsignedInt xgetX();
    
    boolean isSetX();
    
    void setX(final long p0);
    
    void xsetX(final XmlUnsignedInt p0);
    
    void unsetX();
    
    boolean getD();
    
    XmlBoolean xgetD();
    
    boolean isSetD();
    
    void setD(final boolean p0);
    
    void xsetD(final XmlBoolean p0);
    
    void unsetD();
    
    boolean getE();
    
    XmlBoolean xgetE();
    
    boolean isSetE();
    
    void setE(final boolean p0);
    
    void xsetE(final XmlBoolean p0);
    
    void unsetE();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTItem newInstance() {
            return (CTItem)getTypeLoader().newInstance(CTItem.type, null);
        }
        
        public static CTItem newInstance(final XmlOptions options) {
            return (CTItem)getTypeLoader().newInstance(CTItem.type, options);
        }
        
        public static CTItem parse(final String xmlAsString) throws XmlException {
            return (CTItem)getTypeLoader().parse(xmlAsString, CTItem.type, null);
        }
        
        public static CTItem parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTItem)getTypeLoader().parse(xmlAsString, CTItem.type, options);
        }
        
        public static CTItem parse(final File file) throws XmlException, IOException {
            return (CTItem)getTypeLoader().parse(file, CTItem.type, null);
        }
        
        public static CTItem parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTItem)getTypeLoader().parse(file, CTItem.type, options);
        }
        
        public static CTItem parse(final URL u) throws XmlException, IOException {
            return (CTItem)getTypeLoader().parse(u, CTItem.type, null);
        }
        
        public static CTItem parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTItem)getTypeLoader().parse(u, CTItem.type, options);
        }
        
        public static CTItem parse(final InputStream is) throws XmlException, IOException {
            return (CTItem)getTypeLoader().parse(is, CTItem.type, null);
        }
        
        public static CTItem parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTItem)getTypeLoader().parse(is, CTItem.type, options);
        }
        
        public static CTItem parse(final Reader r) throws XmlException, IOException {
            return (CTItem)getTypeLoader().parse(r, CTItem.type, null);
        }
        
        public static CTItem parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTItem)getTypeLoader().parse(r, CTItem.type, options);
        }
        
        public static CTItem parse(final XMLStreamReader sr) throws XmlException {
            return (CTItem)getTypeLoader().parse(sr, CTItem.type, null);
        }
        
        public static CTItem parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTItem)getTypeLoader().parse(sr, CTItem.type, options);
        }
        
        public static CTItem parse(final Node node) throws XmlException {
            return (CTItem)getTypeLoader().parse(node, CTItem.type, null);
        }
        
        public static CTItem parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTItem)getTypeLoader().parse(node, CTItem.type, options);
        }
        
        private Factory() {
        }
    }
}
