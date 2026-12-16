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

public interface CTNum extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctnume94ctype");
    
    CTDecimalNumber getAbstractNumId();
    
    void setAbstractNumId(final CTDecimalNumber p0);
    
    CTDecimalNumber addNewAbstractNumId();
    
    List<CTNumLvl> getLvlOverrideList();
    
    CTNumLvl[] getLvlOverrideArray();
    
    CTNumLvl getLvlOverrideArray(final int p0);
    
    int sizeOfLvlOverrideArray();
    
    void setLvlOverrideArray(final CTNumLvl[] p0);
    
    void setLvlOverrideArray(final int p0, final CTNumLvl p1);
    
    CTNumLvl insertNewLvlOverride(final int p0);
    
    CTNumLvl addNewLvlOverride();
    
    void removeLvlOverride(final int p0);
    
    BigInteger getNumId();
    
    STDecimalNumber xgetNumId();
    
    void setNumId(final BigInteger p0);
    
    void xsetNumId(final STDecimalNumber p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTNum newInstance() {
            return (CTNum)getTypeLoader().newInstance(CTNum.type, null);
        }
        
        public static CTNum newInstance(final XmlOptions options) {
            return (CTNum)getTypeLoader().newInstance(CTNum.type, options);
        }
        
        public static CTNum parse(final String xmlAsString) throws XmlException {
            return (CTNum)getTypeLoader().parse(xmlAsString, CTNum.type, null);
        }
        
        public static CTNum parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTNum)getTypeLoader().parse(xmlAsString, CTNum.type, options);
        }
        
        public static CTNum parse(final File file) throws XmlException, IOException {
            return (CTNum)getTypeLoader().parse(file, CTNum.type, null);
        }
        
        public static CTNum parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTNum)getTypeLoader().parse(file, CTNum.type, options);
        }
        
        public static CTNum parse(final URL u) throws XmlException, IOException {
            return (CTNum)getTypeLoader().parse(u, CTNum.type, null);
        }
        
        public static CTNum parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTNum)getTypeLoader().parse(u, CTNum.type, options);
        }
        
        public static CTNum parse(final InputStream is) throws XmlException, IOException {
            return (CTNum)getTypeLoader().parse(is, CTNum.type, null);
        }
        
        public static CTNum parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTNum)getTypeLoader().parse(is, CTNum.type, options);
        }
        
        public static CTNum parse(final Reader r) throws XmlException, IOException {
            return (CTNum)getTypeLoader().parse(r, CTNum.type, null);
        }
        
        public static CTNum parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTNum)getTypeLoader().parse(r, CTNum.type, options);
        }
        
        public static CTNum parse(final XMLStreamReader sr) throws XmlException {
            return (CTNum)getTypeLoader().parse(sr, CTNum.type, null);
        }
        
        public static CTNum parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTNum)getTypeLoader().parse(sr, CTNum.type, options);
        }
        
        public static CTNum parse(final Node node) throws XmlException {
            return (CTNum)getTypeLoader().parse(node, CTNum.type, null);
        }
        
        public static CTNum parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTNum)getTypeLoader().parse(node, CTNum.type, options);
        }
        
        private Factory() {
        }
    }
}
