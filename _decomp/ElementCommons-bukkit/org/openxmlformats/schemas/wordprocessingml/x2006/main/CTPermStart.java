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
import java.math.BigInteger;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SchemaType;

public interface CTPermStart extends CTPerm
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpermstart0140type");
    
    STEdGrp.Enum getEdGrp();
    
    STEdGrp xgetEdGrp();
    
    boolean isSetEdGrp();
    
    void setEdGrp(final STEdGrp.Enum p0);
    
    void xsetEdGrp(final STEdGrp p0);
    
    void unsetEdGrp();
    
    String getEd();
    
    STString xgetEd();
    
    boolean isSetEd();
    
    void setEd(final String p0);
    
    void xsetEd(final STString p0);
    
    void unsetEd();
    
    BigInteger getColFirst();
    
    STDecimalNumber xgetColFirst();
    
    boolean isSetColFirst();
    
    void setColFirst(final BigInteger p0);
    
    void xsetColFirst(final STDecimalNumber p0);
    
    void unsetColFirst();
    
    BigInteger getColLast();
    
    STDecimalNumber xgetColLast();
    
    boolean isSetColLast();
    
    void setColLast(final BigInteger p0);
    
    void xsetColLast(final STDecimalNumber p0);
    
    void unsetColLast();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPermStart newInstance() {
            return (CTPermStart)getTypeLoader().newInstance(CTPermStart.type, null);
        }
        
        public static CTPermStart newInstance(final XmlOptions options) {
            return (CTPermStart)getTypeLoader().newInstance(CTPermStart.type, options);
        }
        
        public static CTPermStart parse(final String xmlAsString) throws XmlException {
            return (CTPermStart)getTypeLoader().parse(xmlAsString, CTPermStart.type, null);
        }
        
        public static CTPermStart parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPermStart)getTypeLoader().parse(xmlAsString, CTPermStart.type, options);
        }
        
        public static CTPermStart parse(final File file) throws XmlException, IOException {
            return (CTPermStart)getTypeLoader().parse(file, CTPermStart.type, null);
        }
        
        public static CTPermStart parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPermStart)getTypeLoader().parse(file, CTPermStart.type, options);
        }
        
        public static CTPermStart parse(final URL u) throws XmlException, IOException {
            return (CTPermStart)getTypeLoader().parse(u, CTPermStart.type, null);
        }
        
        public static CTPermStart parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPermStart)getTypeLoader().parse(u, CTPermStart.type, options);
        }
        
        public static CTPermStart parse(final InputStream is) throws XmlException, IOException {
            return (CTPermStart)getTypeLoader().parse(is, CTPermStart.type, null);
        }
        
        public static CTPermStart parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPermStart)getTypeLoader().parse(is, CTPermStart.type, options);
        }
        
        public static CTPermStart parse(final Reader r) throws XmlException, IOException {
            return (CTPermStart)getTypeLoader().parse(r, CTPermStart.type, null);
        }
        
        public static CTPermStart parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPermStart)getTypeLoader().parse(r, CTPermStart.type, options);
        }
        
        public static CTPermStart parse(final XMLStreamReader sr) throws XmlException {
            return (CTPermStart)getTypeLoader().parse(sr, CTPermStart.type, null);
        }
        
        public static CTPermStart parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPermStart)getTypeLoader().parse(sr, CTPermStart.type, options);
        }
        
        public static CTPermStart parse(final Node node) throws XmlException {
            return (CTPermStart)getTypeLoader().parse(node, CTPermStart.type, null);
        }
        
        public static CTPermStart parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPermStart)getTypeLoader().parse(node, CTPermStart.type, options);
        }
        
        private Factory() {
        }
    }
}
