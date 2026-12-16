// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTColorScheme extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcolorscheme0e99type");
    
    CTColor getDk1();
    
    void setDk1(final CTColor p0);
    
    CTColor addNewDk1();
    
    CTColor getLt1();
    
    void setLt1(final CTColor p0);
    
    CTColor addNewLt1();
    
    CTColor getDk2();
    
    void setDk2(final CTColor p0);
    
    CTColor addNewDk2();
    
    CTColor getLt2();
    
    void setLt2(final CTColor p0);
    
    CTColor addNewLt2();
    
    CTColor getAccent1();
    
    void setAccent1(final CTColor p0);
    
    CTColor addNewAccent1();
    
    CTColor getAccent2();
    
    void setAccent2(final CTColor p0);
    
    CTColor addNewAccent2();
    
    CTColor getAccent3();
    
    void setAccent3(final CTColor p0);
    
    CTColor addNewAccent3();
    
    CTColor getAccent4();
    
    void setAccent4(final CTColor p0);
    
    CTColor addNewAccent4();
    
    CTColor getAccent5();
    
    void setAccent5(final CTColor p0);
    
    CTColor addNewAccent5();
    
    CTColor getAccent6();
    
    void setAccent6(final CTColor p0);
    
    CTColor addNewAccent6();
    
    CTColor getHlink();
    
    void setHlink(final CTColor p0);
    
    CTColor addNewHlink();
    
    CTColor getFolHlink();
    
    void setFolHlink(final CTColor p0);
    
    CTColor addNewFolHlink();
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getName();
    
    XmlString xgetName();
    
    void setName(final String p0);
    
    void xsetName(final XmlString p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTColorScheme newInstance() {
            return (CTColorScheme)getTypeLoader().newInstance(CTColorScheme.type, null);
        }
        
        public static CTColorScheme newInstance(final XmlOptions options) {
            return (CTColorScheme)getTypeLoader().newInstance(CTColorScheme.type, options);
        }
        
        public static CTColorScheme parse(final String xmlAsString) throws XmlException {
            return (CTColorScheme)getTypeLoader().parse(xmlAsString, CTColorScheme.type, null);
        }
        
        public static CTColorScheme parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTColorScheme)getTypeLoader().parse(xmlAsString, CTColorScheme.type, options);
        }
        
        public static CTColorScheme parse(final File file) throws XmlException, IOException {
            return (CTColorScheme)getTypeLoader().parse(file, CTColorScheme.type, null);
        }
        
        public static CTColorScheme parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTColorScheme)getTypeLoader().parse(file, CTColorScheme.type, options);
        }
        
        public static CTColorScheme parse(final URL u) throws XmlException, IOException {
            return (CTColorScheme)getTypeLoader().parse(u, CTColorScheme.type, null);
        }
        
        public static CTColorScheme parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTColorScheme)getTypeLoader().parse(u, CTColorScheme.type, options);
        }
        
        public static CTColorScheme parse(final InputStream is) throws XmlException, IOException {
            return (CTColorScheme)getTypeLoader().parse(is, CTColorScheme.type, null);
        }
        
        public static CTColorScheme parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTColorScheme)getTypeLoader().parse(is, CTColorScheme.type, options);
        }
        
        public static CTColorScheme parse(final Reader r) throws XmlException, IOException {
            return (CTColorScheme)getTypeLoader().parse(r, CTColorScheme.type, null);
        }
        
        public static CTColorScheme parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTColorScheme)getTypeLoader().parse(r, CTColorScheme.type, options);
        }
        
        public static CTColorScheme parse(final XMLStreamReader sr) throws XmlException {
            return (CTColorScheme)getTypeLoader().parse(sr, CTColorScheme.type, null);
        }
        
        public static CTColorScheme parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTColorScheme)getTypeLoader().parse(sr, CTColorScheme.type, options);
        }
        
        public static CTColorScheme parse(final Node node) throws XmlException {
            return (CTColorScheme)getTypeLoader().parse(node, CTColorScheme.type, null);
        }
        
        public static CTColorScheme parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTColorScheme)getTypeLoader().parse(node, CTColorScheme.type, options);
        }
        
        private Factory() {
        }
    }
}
