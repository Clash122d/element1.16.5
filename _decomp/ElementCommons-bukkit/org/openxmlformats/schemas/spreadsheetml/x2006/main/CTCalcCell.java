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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCalcCell extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcalccellb960type");
    
    String getR();
    
    STCellRef xgetR();
    
    boolean isSetR();
    
    void setR(final String p0);
    
    void xsetR(final STCellRef p0);
    
    void unsetR();
    
    String getRef();
    
    STCellRef xgetRef();
    
    boolean isSetRef();
    
    void setRef(final String p0);
    
    void xsetRef(final STCellRef p0);
    
    void unsetRef();
    
    int getI();
    
    XmlInt xgetI();
    
    boolean isSetI();
    
    void setI(final int p0);
    
    void xsetI(final XmlInt p0);
    
    void unsetI();
    
    boolean getS();
    
    XmlBoolean xgetS();
    
    boolean isSetS();
    
    void setS(final boolean p0);
    
    void xsetS(final XmlBoolean p0);
    
    void unsetS();
    
    boolean getL();
    
    XmlBoolean xgetL();
    
    boolean isSetL();
    
    void setL(final boolean p0);
    
    void xsetL(final XmlBoolean p0);
    
    void unsetL();
    
    boolean getT();
    
    XmlBoolean xgetT();
    
    boolean isSetT();
    
    void setT(final boolean p0);
    
    void xsetT(final XmlBoolean p0);
    
    void unsetT();
    
    boolean getA();
    
    XmlBoolean xgetA();
    
    boolean isSetA();
    
    void setA(final boolean p0);
    
    void xsetA(final XmlBoolean p0);
    
    void unsetA();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCalcCell newInstance() {
            return (CTCalcCell)getTypeLoader().newInstance(CTCalcCell.type, null);
        }
        
        public static CTCalcCell newInstance(final XmlOptions options) {
            return (CTCalcCell)getTypeLoader().newInstance(CTCalcCell.type, options);
        }
        
        public static CTCalcCell parse(final String xmlAsString) throws XmlException {
            return (CTCalcCell)getTypeLoader().parse(xmlAsString, CTCalcCell.type, null);
        }
        
        public static CTCalcCell parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCalcCell)getTypeLoader().parse(xmlAsString, CTCalcCell.type, options);
        }
        
        public static CTCalcCell parse(final File file) throws XmlException, IOException {
            return (CTCalcCell)getTypeLoader().parse(file, CTCalcCell.type, null);
        }
        
        public static CTCalcCell parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcCell)getTypeLoader().parse(file, CTCalcCell.type, options);
        }
        
        public static CTCalcCell parse(final URL u) throws XmlException, IOException {
            return (CTCalcCell)getTypeLoader().parse(u, CTCalcCell.type, null);
        }
        
        public static CTCalcCell parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcCell)getTypeLoader().parse(u, CTCalcCell.type, options);
        }
        
        public static CTCalcCell parse(final InputStream is) throws XmlException, IOException {
            return (CTCalcCell)getTypeLoader().parse(is, CTCalcCell.type, null);
        }
        
        public static CTCalcCell parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcCell)getTypeLoader().parse(is, CTCalcCell.type, options);
        }
        
        public static CTCalcCell parse(final Reader r) throws XmlException, IOException {
            return (CTCalcCell)getTypeLoader().parse(r, CTCalcCell.type, null);
        }
        
        public static CTCalcCell parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcCell)getTypeLoader().parse(r, CTCalcCell.type, options);
        }
        
        public static CTCalcCell parse(final XMLStreamReader sr) throws XmlException {
            return (CTCalcCell)getTypeLoader().parse(sr, CTCalcCell.type, null);
        }
        
        public static CTCalcCell parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCalcCell)getTypeLoader().parse(sr, CTCalcCell.type, options);
        }
        
        public static CTCalcCell parse(final Node node) throws XmlException {
            return (CTCalcCell)getTypeLoader().parse(node, CTCalcCell.type, null);
        }
        
        public static CTCalcCell parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCalcCell)getTypeLoader().parse(node, CTCalcCell.type, options);
        }
        
        private Factory() {
        }
    }
}
