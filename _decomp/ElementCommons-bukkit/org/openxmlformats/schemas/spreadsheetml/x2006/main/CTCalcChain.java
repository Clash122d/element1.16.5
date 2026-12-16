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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCalcChain extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcalcchain5a0btype");
    
    List<CTCalcCell> getCList();
    
    CTCalcCell[] getCArray();
    
    CTCalcCell getCArray(final int p0);
    
    int sizeOfCArray();
    
    void setCArray(final CTCalcCell[] p0);
    
    void setCArray(final int p0, final CTCalcCell p1);
    
    CTCalcCell insertNewC(final int p0);
    
    CTCalcCell addNewC();
    
    void removeC(final int p0);
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCalcChain newInstance() {
            return (CTCalcChain)getTypeLoader().newInstance(CTCalcChain.type, null);
        }
        
        public static CTCalcChain newInstance(final XmlOptions options) {
            return (CTCalcChain)getTypeLoader().newInstance(CTCalcChain.type, options);
        }
        
        public static CTCalcChain parse(final String xmlAsString) throws XmlException {
            return (CTCalcChain)getTypeLoader().parse(xmlAsString, CTCalcChain.type, null);
        }
        
        public static CTCalcChain parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCalcChain)getTypeLoader().parse(xmlAsString, CTCalcChain.type, options);
        }
        
        public static CTCalcChain parse(final File file) throws XmlException, IOException {
            return (CTCalcChain)getTypeLoader().parse(file, CTCalcChain.type, null);
        }
        
        public static CTCalcChain parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcChain)getTypeLoader().parse(file, CTCalcChain.type, options);
        }
        
        public static CTCalcChain parse(final URL u) throws XmlException, IOException {
            return (CTCalcChain)getTypeLoader().parse(u, CTCalcChain.type, null);
        }
        
        public static CTCalcChain parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcChain)getTypeLoader().parse(u, CTCalcChain.type, options);
        }
        
        public static CTCalcChain parse(final InputStream is) throws XmlException, IOException {
            return (CTCalcChain)getTypeLoader().parse(is, CTCalcChain.type, null);
        }
        
        public static CTCalcChain parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcChain)getTypeLoader().parse(is, CTCalcChain.type, options);
        }
        
        public static CTCalcChain parse(final Reader r) throws XmlException, IOException {
            return (CTCalcChain)getTypeLoader().parse(r, CTCalcChain.type, null);
        }
        
        public static CTCalcChain parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcChain)getTypeLoader().parse(r, CTCalcChain.type, options);
        }
        
        public static CTCalcChain parse(final XMLStreamReader sr) throws XmlException {
            return (CTCalcChain)getTypeLoader().parse(sr, CTCalcChain.type, null);
        }
        
        public static CTCalcChain parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCalcChain)getTypeLoader().parse(sr, CTCalcChain.type, options);
        }
        
        public static CTCalcChain parse(final Node node) throws XmlException {
            return (CTCalcChain)getTypeLoader().parse(node, CTCalcChain.type, null);
        }
        
        public static CTCalcChain parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCalcChain)getTypeLoader().parse(node, CTCalcChain.type, options);
        }
        
        private Factory() {
        }
    }
}
