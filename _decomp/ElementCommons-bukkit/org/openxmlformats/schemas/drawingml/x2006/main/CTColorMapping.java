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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTColorMapping extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcolormapping5bc6type");
    
    CTOfficeArtExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTOfficeArtExtensionList p0);
    
    CTOfficeArtExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    STColorSchemeIndex.Enum getBg1();
    
    STColorSchemeIndex xgetBg1();
    
    void setBg1(final STColorSchemeIndex.Enum p0);
    
    void xsetBg1(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getTx1();
    
    STColorSchemeIndex xgetTx1();
    
    void setTx1(final STColorSchemeIndex.Enum p0);
    
    void xsetTx1(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getBg2();
    
    STColorSchemeIndex xgetBg2();
    
    void setBg2(final STColorSchemeIndex.Enum p0);
    
    void xsetBg2(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getTx2();
    
    STColorSchemeIndex xgetTx2();
    
    void setTx2(final STColorSchemeIndex.Enum p0);
    
    void xsetTx2(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getAccent1();
    
    STColorSchemeIndex xgetAccent1();
    
    void setAccent1(final STColorSchemeIndex.Enum p0);
    
    void xsetAccent1(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getAccent2();
    
    STColorSchemeIndex xgetAccent2();
    
    void setAccent2(final STColorSchemeIndex.Enum p0);
    
    void xsetAccent2(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getAccent3();
    
    STColorSchemeIndex xgetAccent3();
    
    void setAccent3(final STColorSchemeIndex.Enum p0);
    
    void xsetAccent3(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getAccent4();
    
    STColorSchemeIndex xgetAccent4();
    
    void setAccent4(final STColorSchemeIndex.Enum p0);
    
    void xsetAccent4(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getAccent5();
    
    STColorSchemeIndex xgetAccent5();
    
    void setAccent5(final STColorSchemeIndex.Enum p0);
    
    void xsetAccent5(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getAccent6();
    
    STColorSchemeIndex xgetAccent6();
    
    void setAccent6(final STColorSchemeIndex.Enum p0);
    
    void xsetAccent6(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getHlink();
    
    STColorSchemeIndex xgetHlink();
    
    void setHlink(final STColorSchemeIndex.Enum p0);
    
    void xsetHlink(final STColorSchemeIndex p0);
    
    STColorSchemeIndex.Enum getFolHlink();
    
    STColorSchemeIndex xgetFolHlink();
    
    void setFolHlink(final STColorSchemeIndex.Enum p0);
    
    void xsetFolHlink(final STColorSchemeIndex p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTColorMapping newInstance() {
            return (CTColorMapping)getTypeLoader().newInstance(CTColorMapping.type, null);
        }
        
        public static CTColorMapping newInstance(final XmlOptions options) {
            return (CTColorMapping)getTypeLoader().newInstance(CTColorMapping.type, options);
        }
        
        public static CTColorMapping parse(final String xmlAsString) throws XmlException {
            return (CTColorMapping)getTypeLoader().parse(xmlAsString, CTColorMapping.type, null);
        }
        
        public static CTColorMapping parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTColorMapping)getTypeLoader().parse(xmlAsString, CTColorMapping.type, options);
        }
        
        public static CTColorMapping parse(final File file) throws XmlException, IOException {
            return (CTColorMapping)getTypeLoader().parse(file, CTColorMapping.type, null);
        }
        
        public static CTColorMapping parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTColorMapping)getTypeLoader().parse(file, CTColorMapping.type, options);
        }
        
        public static CTColorMapping parse(final URL u) throws XmlException, IOException {
            return (CTColorMapping)getTypeLoader().parse(u, CTColorMapping.type, null);
        }
        
        public static CTColorMapping parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTColorMapping)getTypeLoader().parse(u, CTColorMapping.type, options);
        }
        
        public static CTColorMapping parse(final InputStream is) throws XmlException, IOException {
            return (CTColorMapping)getTypeLoader().parse(is, CTColorMapping.type, null);
        }
        
        public static CTColorMapping parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTColorMapping)getTypeLoader().parse(is, CTColorMapping.type, options);
        }
        
        public static CTColorMapping parse(final Reader r) throws XmlException, IOException {
            return (CTColorMapping)getTypeLoader().parse(r, CTColorMapping.type, null);
        }
        
        public static CTColorMapping parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTColorMapping)getTypeLoader().parse(r, CTColorMapping.type, options);
        }
        
        public static CTColorMapping parse(final XMLStreamReader sr) throws XmlException {
            return (CTColorMapping)getTypeLoader().parse(sr, CTColorMapping.type, null);
        }
        
        public static CTColorMapping parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTColorMapping)getTypeLoader().parse(sr, CTColorMapping.type, options);
        }
        
        public static CTColorMapping parse(final Node node) throws XmlException {
            return (CTColorMapping)getTypeLoader().parse(node, CTColorMapping.type, null);
        }
        
        public static CTColorMapping parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTColorMapping)getTypeLoader().parse(node, CTColorMapping.type, options);
        }
        
        private Factory() {
        }
    }
}
