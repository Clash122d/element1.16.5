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
import org.apache.xmlbeans.XmlString;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CellType extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("celltyped857type");
    
    List<RefByType> getRefByList();
    
    RefByType[] getRefByArray();
    
    RefByType getRefByArray(final int p0);
    
    int sizeOfRefByArray();
    
    void setRefByArray(final RefByType[] p0);
    
    void setRefByArray(final int p0, final RefByType p1);
    
    RefByType insertNewRefBy(final int p0);
    
    RefByType addNewRefBy();
    
    void removeRefBy(final int p0);
    
    String getN();
    
    XmlString xgetN();
    
    void setN(final String p0);
    
    void xsetN(final XmlString p0);
    
    String getU();
    
    XmlString xgetU();
    
    boolean isSetU();
    
    void setU(final String p0);
    
    void xsetU(final XmlString p0);
    
    void unsetU();
    
    String getE();
    
    XmlString xgetE();
    
    boolean isSetE();
    
    void setE(final String p0);
    
    void xsetE(final XmlString p0);
    
    void unsetE();
    
    String getF();
    
    XmlString xgetF();
    
    boolean isSetF();
    
    void setF(final String p0);
    
    void xsetF(final XmlString p0);
    
    void unsetF();
    
    String getV();
    
    XmlString xgetV();
    
    boolean isSetV();
    
    void setV(final String p0);
    
    void xsetV(final XmlString p0);
    
    void unsetV();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CellType newInstance() {
            return (CellType)getTypeLoader().newInstance(CellType.type, null);
        }
        
        public static CellType newInstance(final XmlOptions options) {
            return (CellType)getTypeLoader().newInstance(CellType.type, options);
        }
        
        public static CellType parse(final String xmlAsString) throws XmlException {
            return (CellType)getTypeLoader().parse(xmlAsString, CellType.type, null);
        }
        
        public static CellType parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CellType)getTypeLoader().parse(xmlAsString, CellType.type, options);
        }
        
        public static CellType parse(final File file) throws XmlException, IOException {
            return (CellType)getTypeLoader().parse(file, CellType.type, null);
        }
        
        public static CellType parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CellType)getTypeLoader().parse(file, CellType.type, options);
        }
        
        public static CellType parse(final URL u) throws XmlException, IOException {
            return (CellType)getTypeLoader().parse(u, CellType.type, null);
        }
        
        public static CellType parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CellType)getTypeLoader().parse(u, CellType.type, options);
        }
        
        public static CellType parse(final InputStream is) throws XmlException, IOException {
            return (CellType)getTypeLoader().parse(is, CellType.type, null);
        }
        
        public static CellType parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CellType)getTypeLoader().parse(is, CellType.type, options);
        }
        
        public static CellType parse(final Reader r) throws XmlException, IOException {
            return (CellType)getTypeLoader().parse(r, CellType.type, null);
        }
        
        public static CellType parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CellType)getTypeLoader().parse(r, CellType.type, options);
        }
        
        public static CellType parse(final XMLStreamReader sr) throws XmlException {
            return (CellType)getTypeLoader().parse(sr, CellType.type, null);
        }
        
        public static CellType parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CellType)getTypeLoader().parse(sr, CellType.type, options);
        }
        
        public static CellType parse(final Node node) throws XmlException {
            return (CellType)getTypeLoader().parse(node, CellType.type, null);
        }
        
        public static CellType parse(final Node node, final XmlOptions options) throws XmlException {
            return (CellType)getTypeLoader().parse(node, CellType.type, options);
        }
        
        private Factory() {
        }
    }
}
