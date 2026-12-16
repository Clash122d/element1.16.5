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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTAbstractNum extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctabstractnum588etype");
    
    CTLongHexNumber getNsid();
    
    boolean isSetNsid();
    
    void setNsid(final CTLongHexNumber p0);
    
    CTLongHexNumber addNewNsid();
    
    void unsetNsid();
    
    CTMultiLevelType getMultiLevelType();
    
    boolean isSetMultiLevelType();
    
    void setMultiLevelType(final CTMultiLevelType p0);
    
    CTMultiLevelType addNewMultiLevelType();
    
    void unsetMultiLevelType();
    
    CTLongHexNumber getTmpl();
    
    boolean isSetTmpl();
    
    void setTmpl(final CTLongHexNumber p0);
    
    CTLongHexNumber addNewTmpl();
    
    void unsetTmpl();
    
    CTString getName();
    
    boolean isSetName();
    
    void setName(final CTString p0);
    
    CTString addNewName();
    
    void unsetName();
    
    CTString getStyleLink();
    
    boolean isSetStyleLink();
    
    void setStyleLink(final CTString p0);
    
    CTString addNewStyleLink();
    
    void unsetStyleLink();
    
    CTString getNumStyleLink();
    
    boolean isSetNumStyleLink();
    
    void setNumStyleLink(final CTString p0);
    
    CTString addNewNumStyleLink();
    
    void unsetNumStyleLink();
    
    List<CTLvl> getLvlList();
    
    CTLvl[] getLvlArray();
    
    CTLvl getLvlArray(final int p0);
    
    int sizeOfLvlArray();
    
    void setLvlArray(final CTLvl[] p0);
    
    void setLvlArray(final int p0, final CTLvl p1);
    
    CTLvl insertNewLvl(final int p0);
    
    CTLvl addNewLvl();
    
    void removeLvl(final int p0);
    
    BigInteger getAbstractNumId();
    
    STDecimalNumber xgetAbstractNumId();
    
    void setAbstractNumId(final BigInteger p0);
    
    void xsetAbstractNumId(final STDecimalNumber p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTAbstractNum newInstance() {
            return (CTAbstractNum)getTypeLoader().newInstance(CTAbstractNum.type, null);
        }
        
        public static CTAbstractNum newInstance(final XmlOptions options) {
            return (CTAbstractNum)getTypeLoader().newInstance(CTAbstractNum.type, options);
        }
        
        public static CTAbstractNum parse(final String xmlAsString) throws XmlException {
            return (CTAbstractNum)getTypeLoader().parse(xmlAsString, CTAbstractNum.type, null);
        }
        
        public static CTAbstractNum parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTAbstractNum)getTypeLoader().parse(xmlAsString, CTAbstractNum.type, options);
        }
        
        public static CTAbstractNum parse(final File file) throws XmlException, IOException {
            return (CTAbstractNum)getTypeLoader().parse(file, CTAbstractNum.type, null);
        }
        
        public static CTAbstractNum parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTAbstractNum)getTypeLoader().parse(file, CTAbstractNum.type, options);
        }
        
        public static CTAbstractNum parse(final URL u) throws XmlException, IOException {
            return (CTAbstractNum)getTypeLoader().parse(u, CTAbstractNum.type, null);
        }
        
        public static CTAbstractNum parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTAbstractNum)getTypeLoader().parse(u, CTAbstractNum.type, options);
        }
        
        public static CTAbstractNum parse(final InputStream is) throws XmlException, IOException {
            return (CTAbstractNum)getTypeLoader().parse(is, CTAbstractNum.type, null);
        }
        
        public static CTAbstractNum parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTAbstractNum)getTypeLoader().parse(is, CTAbstractNum.type, options);
        }
        
        public static CTAbstractNum parse(final Reader r) throws XmlException, IOException {
            return (CTAbstractNum)getTypeLoader().parse(r, CTAbstractNum.type, null);
        }
        
        public static CTAbstractNum parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTAbstractNum)getTypeLoader().parse(r, CTAbstractNum.type, options);
        }
        
        public static CTAbstractNum parse(final XMLStreamReader sr) throws XmlException {
            return (CTAbstractNum)getTypeLoader().parse(sr, CTAbstractNum.type, null);
        }
        
        public static CTAbstractNum parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTAbstractNum)getTypeLoader().parse(sr, CTAbstractNum.type, options);
        }
        
        public static CTAbstractNum parse(final Node node) throws XmlException {
            return (CTAbstractNum)getTypeLoader().parse(node, CTAbstractNum.type, null);
        }
        
        public static CTAbstractNum parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTAbstractNum)getTypeLoader().parse(node, CTAbstractNum.type, options);
        }
        
        private Factory() {
        }
    }
}
