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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTNumLvl extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnumlvl416ctype");
    
    CTDecimalNumber getStartOverride();
    
    boolean isSetStartOverride();
    
    void setStartOverride(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewStartOverride();
    
    void unsetStartOverride();
    
    CTLvl getLvl();
    
    boolean isSetLvl();
    
    void setLvl(final CTLvl p0);
    
    CTLvl addNewLvl();
    
    void unsetLvl();
    
    BigInteger getIlvl();
    
    STDecimalNumber xgetIlvl();
    
    void setIlvl(final BigInteger p0);
    
    void xsetIlvl(final STDecimalNumber p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNumLvl newInstance() {
            return (CTNumLvl)getTypeLoader().newInstance(CTNumLvl.type, null);
        }
        
        public static CTNumLvl newInstance(final XmlOptions options) {
            return (CTNumLvl)getTypeLoader().newInstance(CTNumLvl.type, options);
        }
        
        public static CTNumLvl parse(final String xmlAsString) throws XmlException {
            return (CTNumLvl)getTypeLoader().parse(xmlAsString, CTNumLvl.type, null);
        }
        
        public static CTNumLvl parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNumLvl)getTypeLoader().parse(xmlAsString, CTNumLvl.type, options);
        }
        
        public static CTNumLvl parse(final File file) throws XmlException, IOException {
            return (CTNumLvl)getTypeLoader().parse(file, CTNumLvl.type, null);
        }
        
        public static CTNumLvl parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNumLvl)getTypeLoader().parse(file, CTNumLvl.type, options);
        }
        
        public static CTNumLvl parse(final URL u) throws XmlException, IOException {
            return (CTNumLvl)getTypeLoader().parse(u, CTNumLvl.type, null);
        }
        
        public static CTNumLvl parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNumLvl)getTypeLoader().parse(u, CTNumLvl.type, options);
        }
        
        public static CTNumLvl parse(final InputStream is) throws XmlException, IOException {
            return (CTNumLvl)getTypeLoader().parse(is, CTNumLvl.type, null);
        }
        
        public static CTNumLvl parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNumLvl)getTypeLoader().parse(is, CTNumLvl.type, options);
        }
        
        public static CTNumLvl parse(final Reader r) throws XmlException, IOException {
            return (CTNumLvl)getTypeLoader().parse(r, CTNumLvl.type, null);
        }
        
        public static CTNumLvl parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNumLvl)getTypeLoader().parse(r, CTNumLvl.type, options);
        }
        
        public static CTNumLvl parse(final XMLStreamReader sr) throws XmlException {
            return (CTNumLvl)getTypeLoader().parse(sr, CTNumLvl.type, null);
        }
        
        public static CTNumLvl parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNumLvl)getTypeLoader().parse(sr, CTNumLvl.type, options);
        }
        
        public static CTNumLvl parse(final Node node) throws XmlException {
            return (CTNumLvl)getTypeLoader().parse(node, CTNumLvl.type, null);
        }
        
        public static CTNumLvl parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNumLvl)getTypeLoader().parse(node, CTNumLvl.type, options);
        }
        
        private Factory() {
        }
    }
}
