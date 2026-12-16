// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main;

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

public interface TextType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("texttyped2ectype");
    
    List<CpType> getCpList();
    
    CpType[] getCpArray();
    
    CpType getCpArray(final int p0);
    
    int sizeOfCpArray();
    
    void setCpArray(final CpType[] p0);
    
    void setCpArray(final int p0, final CpType p1);
    
    CpType insertNewCp(final int p0);
    
    CpType addNewCp();
    
    void removeCp(final int p0);
    
    List<PpType> getPpList();
    
    PpType[] getPpArray();
    
    PpType getPpArray(final int p0);
    
    int sizeOfPpArray();
    
    void setPpArray(final PpType[] p0);
    
    void setPpArray(final int p0, final PpType p1);
    
    PpType insertNewPp(final int p0);
    
    PpType addNewPp();
    
    void removePp(final int p0);
    
    List<TpType> getTpList();
    
    TpType[] getTpArray();
    
    TpType getTpArray(final int p0);
    
    int sizeOfTpArray();
    
    void setTpArray(final TpType[] p0);
    
    void setTpArray(final int p0, final TpType p1);
    
    TpType insertNewTp(final int p0);
    
    TpType addNewTp();
    
    void removeTp(final int p0);
    
    List<FldType> getFldList();
    
    FldType[] getFldArray();
    
    FldType getFldArray(final int p0);
    
    int sizeOfFldArray();
    
    void setFldArray(final FldType[] p0);
    
    void setFldArray(final int p0, final FldType p1);
    
    FldType insertNewFld(final int p0);
    
    FldType addNewFld();
    
    void removeFld(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static TextType newInstance() {
            return (TextType)getTypeLoader().newInstance(TextType.type, null);
        }
        
        public static TextType newInstance(final XmlOptions options) {
            return (TextType)getTypeLoader().newInstance(TextType.type, options);
        }
        
        public static TextType parse(final String xmlAsString) throws XmlException {
            return (TextType)getTypeLoader().parse(xmlAsString, TextType.type, null);
        }
        
        public static TextType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TextType)getTypeLoader().parse(xmlAsString, TextType.type, options);
        }
        
        public static TextType parse(final File file) throws XmlException, IOException {
            return (TextType)getTypeLoader().parse(file, TextType.type, null);
        }
        
        public static TextType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TextType)getTypeLoader().parse(file, TextType.type, options);
        }
        
        public static TextType parse(final URL u) throws XmlException, IOException {
            return (TextType)getTypeLoader().parse(u, TextType.type, null);
        }
        
        public static TextType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TextType)getTypeLoader().parse(u, TextType.type, options);
        }
        
        public static TextType parse(final InputStream is) throws XmlException, IOException {
            return (TextType)getTypeLoader().parse(is, TextType.type, null);
        }
        
        public static TextType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TextType)getTypeLoader().parse(is, TextType.type, options);
        }
        
        public static TextType parse(final Reader r) throws XmlException, IOException {
            return (TextType)getTypeLoader().parse(r, TextType.type, null);
        }
        
        public static TextType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TextType)getTypeLoader().parse(r, TextType.type, options);
        }
        
        public static TextType parse(final XMLStreamReader sr) throws XmlException {
            return (TextType)getTypeLoader().parse(sr, TextType.type, null);
        }
        
        public static TextType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TextType)getTypeLoader().parse(sr, TextType.type, options);
        }
        
        public static TextType parse(final Node node) throws XmlException {
            return (TextType)getTypeLoader().parse(node, TextType.type, null);
        }
        
        public static TextType parse(final Node node, final XmlOptions options) throws XmlException {
            return (TextType)getTypeLoader().parse(node, TextType.type, options);
        }
        
        private Factory() {
        }
    }
}
