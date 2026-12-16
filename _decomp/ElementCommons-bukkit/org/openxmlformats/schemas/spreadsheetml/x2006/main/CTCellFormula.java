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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;

public interface CTCellFormula extends STFormula
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcellformula3583type");
    
    STCellFormulaType.Enum getT();
    
    STCellFormulaType xgetT();
    
    boolean isSetT();
    
    void setT(final STCellFormulaType.Enum p0);
    
    void xsetT(final STCellFormulaType p0);
    
    void unsetT();
    
    boolean getAca();
    
    XmlBoolean xgetAca();
    
    boolean isSetAca();
    
    void setAca(final boolean p0);
    
    void xsetAca(final XmlBoolean p0);
    
    void unsetAca();
    
    String getRef();
    
    STRef xgetRef();
    
    boolean isSetRef();
    
    void setRef(final String p0);
    
    void xsetRef(final STRef p0);
    
    void unsetRef();
    
    boolean getDt2D();
    
    XmlBoolean xgetDt2D();
    
    boolean isSetDt2D();
    
    void setDt2D(final boolean p0);
    
    void xsetDt2D(final XmlBoolean p0);
    
    void unsetDt2D();
    
    boolean getDtr();
    
    XmlBoolean xgetDtr();
    
    boolean isSetDtr();
    
    void setDtr(final boolean p0);
    
    void xsetDtr(final XmlBoolean p0);
    
    void unsetDtr();
    
    boolean getDel1();
    
    XmlBoolean xgetDel1();
    
    boolean isSetDel1();
    
    void setDel1(final boolean p0);
    
    void xsetDel1(final XmlBoolean p0);
    
    void unsetDel1();
    
    boolean getDel2();
    
    XmlBoolean xgetDel2();
    
    boolean isSetDel2();
    
    void setDel2(final boolean p0);
    
    void xsetDel2(final XmlBoolean p0);
    
    void unsetDel2();
    
    String getR1();
    
    STCellRef xgetR1();
    
    boolean isSetR1();
    
    void setR1(final String p0);
    
    void xsetR1(final STCellRef p0);
    
    void unsetR1();
    
    String getR2();
    
    STCellRef xgetR2();
    
    boolean isSetR2();
    
    void setR2(final String p0);
    
    void xsetR2(final STCellRef p0);
    
    void unsetR2();
    
    boolean getCa();
    
    XmlBoolean xgetCa();
    
    boolean isSetCa();
    
    void setCa(final boolean p0);
    
    void xsetCa(final XmlBoolean p0);
    
    void unsetCa();
    
    long getSi();
    
    XmlUnsignedInt xgetSi();
    
    boolean isSetSi();
    
    void setSi(final long p0);
    
    void xsetSi(final XmlUnsignedInt p0);
    
    void unsetSi();
    
    boolean getBx();
    
    XmlBoolean xgetBx();
    
    boolean isSetBx();
    
    void setBx(final boolean p0);
    
    void xsetBx(final XmlBoolean p0);
    
    void unsetBx();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCellFormula newInstance() {
            return (CTCellFormula)getTypeLoader().newInstance(CTCellFormula.type, null);
        }
        
        public static CTCellFormula newInstance(final XmlOptions options) {
            return (CTCellFormula)getTypeLoader().newInstance(CTCellFormula.type, options);
        }
        
        public static CTCellFormula parse(final String xmlAsString) throws XmlException {
            return (CTCellFormula)getTypeLoader().parse(xmlAsString, CTCellFormula.type, null);
        }
        
        public static CTCellFormula parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCellFormula)getTypeLoader().parse(xmlAsString, CTCellFormula.type, options);
        }
        
        public static CTCellFormula parse(final File file) throws XmlException, IOException {
            return (CTCellFormula)getTypeLoader().parse(file, CTCellFormula.type, null);
        }
        
        public static CTCellFormula parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCellFormula)getTypeLoader().parse(file, CTCellFormula.type, options);
        }
        
        public static CTCellFormula parse(final URL u) throws XmlException, IOException {
            return (CTCellFormula)getTypeLoader().parse(u, CTCellFormula.type, null);
        }
        
        public static CTCellFormula parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCellFormula)getTypeLoader().parse(u, CTCellFormula.type, options);
        }
        
        public static CTCellFormula parse(final InputStream is) throws XmlException, IOException {
            return (CTCellFormula)getTypeLoader().parse(is, CTCellFormula.type, null);
        }
        
        public static CTCellFormula parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCellFormula)getTypeLoader().parse(is, CTCellFormula.type, options);
        }
        
        public static CTCellFormula parse(final Reader r) throws XmlException, IOException {
            return (CTCellFormula)getTypeLoader().parse(r, CTCellFormula.type, null);
        }
        
        public static CTCellFormula parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCellFormula)getTypeLoader().parse(r, CTCellFormula.type, options);
        }
        
        public static CTCellFormula parse(final XMLStreamReader sr) throws XmlException {
            return (CTCellFormula)getTypeLoader().parse(sr, CTCellFormula.type, null);
        }
        
        public static CTCellFormula parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCellFormula)getTypeLoader().parse(sr, CTCellFormula.type, options);
        }
        
        public static CTCellFormula parse(final Node node) throws XmlException {
            return (CTCellFormula)getTypeLoader().parse(node, CTCellFormula.type, null);
        }
        
        public static CTCellFormula parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCellFormula)getTypeLoader().parse(node, CTCellFormula.type, options);
        }
        
        private Factory() {
        }
    }
}
