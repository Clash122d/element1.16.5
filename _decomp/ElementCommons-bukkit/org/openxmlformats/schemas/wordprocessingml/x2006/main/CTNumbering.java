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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNumbering extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnumberingfdf9type");
    
    List<CTNumPicBullet> getNumPicBulletList();
    
    CTNumPicBullet[] getNumPicBulletArray();
    
    CTNumPicBullet getNumPicBulletArray(final int p0);
    
    int sizeOfNumPicBulletArray();
    
    void setNumPicBulletArray(final CTNumPicBullet[] p0);
    
    void setNumPicBulletArray(final int p0, final CTNumPicBullet p1);
    
    CTNumPicBullet insertNewNumPicBullet(final int p0);
    
    CTNumPicBullet addNewNumPicBullet();
    
    void removeNumPicBullet(final int p0);
    
    List<CTAbstractNum> getAbstractNumList();
    
    CTAbstractNum[] getAbstractNumArray();
    
    CTAbstractNum getAbstractNumArray(final int p0);
    
    int sizeOfAbstractNumArray();
    
    void setAbstractNumArray(final CTAbstractNum[] p0);
    
    void setAbstractNumArray(final int p0, final CTAbstractNum p1);
    
    CTAbstractNum insertNewAbstractNum(final int p0);
    
    CTAbstractNum addNewAbstractNum();
    
    void removeAbstractNum(final int p0);
    
    List<CTNum> getNumList();
    
    CTNum[] getNumArray();
    
    CTNum getNumArray(final int p0);
    
    int sizeOfNumArray();
    
    void setNumArray(final CTNum[] p0);
    
    void setNumArray(final int p0, final CTNum p1);
    
    CTNum insertNewNum(final int p0);
    
    CTNum addNewNum();
    
    void removeNum(final int p0);
    
    CTDecimalNumber getNumIdMacAtCleanup();
    
    boolean isSetNumIdMacAtCleanup();
    
    void setNumIdMacAtCleanup(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewNumIdMacAtCleanup();
    
    void unsetNumIdMacAtCleanup();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNumbering newInstance() {
            return (CTNumbering)getTypeLoader().newInstance(CTNumbering.type, null);
        }
        
        public static CTNumbering newInstance(final XmlOptions options) {
            return (CTNumbering)getTypeLoader().newInstance(CTNumbering.type, options);
        }
        
        public static CTNumbering parse(final String xmlAsString) throws XmlException {
            return (CTNumbering)getTypeLoader().parse(xmlAsString, CTNumbering.type, null);
        }
        
        public static CTNumbering parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNumbering)getTypeLoader().parse(xmlAsString, CTNumbering.type, options);
        }
        
        public static CTNumbering parse(final File file) throws XmlException, IOException {
            return (CTNumbering)getTypeLoader().parse(file, CTNumbering.type, null);
        }
        
        public static CTNumbering parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNumbering)getTypeLoader().parse(file, CTNumbering.type, options);
        }
        
        public static CTNumbering parse(final URL u) throws XmlException, IOException {
            return (CTNumbering)getTypeLoader().parse(u, CTNumbering.type, null);
        }
        
        public static CTNumbering parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNumbering)getTypeLoader().parse(u, CTNumbering.type, options);
        }
        
        public static CTNumbering parse(final InputStream is) throws XmlException, IOException {
            return (CTNumbering)getTypeLoader().parse(is, CTNumbering.type, null);
        }
        
        public static CTNumbering parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNumbering)getTypeLoader().parse(is, CTNumbering.type, options);
        }
        
        public static CTNumbering parse(final Reader r) throws XmlException, IOException {
            return (CTNumbering)getTypeLoader().parse(r, CTNumbering.type, null);
        }
        
        public static CTNumbering parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNumbering)getTypeLoader().parse(r, CTNumbering.type, options);
        }
        
        public static CTNumbering parse(final XMLStreamReader sr) throws XmlException {
            return (CTNumbering)getTypeLoader().parse(sr, CTNumbering.type, null);
        }
        
        public static CTNumbering parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNumbering)getTypeLoader().parse(sr, CTNumbering.type, options);
        }
        
        public static CTNumbering parse(final Node node) throws XmlException {
            return (CTNumbering)getTypeLoader().parse(node, CTNumbering.type, null);
        }
        
        public static CTNumbering parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNumbering)getTypeLoader().parse(node, CTNumbering.type, options);
        }
        
        private Factory() {
        }
    }
}
