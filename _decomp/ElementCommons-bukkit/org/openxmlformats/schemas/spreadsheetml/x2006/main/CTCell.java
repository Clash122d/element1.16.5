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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCell extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcell842btype");
    
    CTCellFormula getF();
    
    boolean isSetF();
    
    void setF(final CTCellFormula p0);
    
    CTCellFormula addNewF();
    
    void unsetF();
    
    String getV();
    
    STXstring xgetV();
    
    boolean isSetV();
    
    void setV(final String p0);
    
    void xsetV(final STXstring p0);
    
    void unsetV();
    
    CTRst getIs();
    
    boolean isSetIs();
    
    void setIs(final CTRst p0);
    
    CTRst addNewIs();
    
    void unsetIs();
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    String getR();
    
    STCellRef xgetR();
    
    boolean isSetR();
    
    void setR(final String p0);
    
    void xsetR(final STCellRef p0);
    
    void unsetR();
    
    long getS();
    
    XmlUnsignedInt xgetS();
    
    boolean isSetS();
    
    void setS(final long p0);
    
    void xsetS(final XmlUnsignedInt p0);
    
    void unsetS();
    
    STCellType.Enum getT();
    
    STCellType xgetT();
    
    boolean isSetT();
    
    void setT(final STCellType.Enum p0);
    
    void xsetT(final STCellType p0);
    
    void unsetT();
    
    long getCm();
    
    XmlUnsignedInt xgetCm();
    
    boolean isSetCm();
    
    void setCm(final long p0);
    
    void xsetCm(final XmlUnsignedInt p0);
    
    void unsetCm();
    
    long getVm();
    
    XmlUnsignedInt xgetVm();
    
    boolean isSetVm();
    
    void setVm(final long p0);
    
    void xsetVm(final XmlUnsignedInt p0);
    
    void unsetVm();
    
    boolean getPh();
    
    XmlBoolean xgetPh();
    
    boolean isSetPh();
    
    void setPh(final boolean p0);
    
    void xsetPh(final XmlBoolean p0);
    
    void unsetPh();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCell newInstance() {
            return (CTCell)getTypeLoader().newInstance(CTCell.type, null);
        }
        
        public static CTCell newInstance(final XmlOptions options) {
            return (CTCell)getTypeLoader().newInstance(CTCell.type, options);
        }
        
        public static CTCell parse(final String xmlAsString) throws XmlException {
            return (CTCell)getTypeLoader().parse(xmlAsString, CTCell.type, null);
        }
        
        public static CTCell parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCell)getTypeLoader().parse(xmlAsString, CTCell.type, options);
        }
        
        public static CTCell parse(final File file) throws XmlException, IOException {
            return (CTCell)getTypeLoader().parse(file, CTCell.type, null);
        }
        
        public static CTCell parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCell)getTypeLoader().parse(file, CTCell.type, options);
        }
        
        public static CTCell parse(final URL u) throws XmlException, IOException {
            return (CTCell)getTypeLoader().parse(u, CTCell.type, null);
        }
        
        public static CTCell parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCell)getTypeLoader().parse(u, CTCell.type, options);
        }
        
        public static CTCell parse(final InputStream is) throws XmlException, IOException {
            return (CTCell)getTypeLoader().parse(is, CTCell.type, null);
        }
        
        public static CTCell parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCell)getTypeLoader().parse(is, CTCell.type, options);
        }
        
        public static CTCell parse(final Reader r) throws XmlException, IOException {
            return (CTCell)getTypeLoader().parse(r, CTCell.type, null);
        }
        
        public static CTCell parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCell)getTypeLoader().parse(r, CTCell.type, options);
        }
        
        public static CTCell parse(final XMLStreamReader sr) throws XmlException {
            return (CTCell)getTypeLoader().parse(sr, CTCell.type, null);
        }
        
        public static CTCell parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCell)getTypeLoader().parse(sr, CTCell.type, options);
        }
        
        public static CTCell parse(final Node node) throws XmlException {
            return (CTCell)getTypeLoader().parse(node, CTCell.type, null);
        }
        
        public static CTCell parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCell)getTypeLoader().parse(node, CTCell.type, options);
        }
        
        private Factory() {
        }
    }
}
