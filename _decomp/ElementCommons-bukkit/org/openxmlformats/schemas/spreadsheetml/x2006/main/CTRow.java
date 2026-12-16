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
import org.apache.xmlbeans.XmlUnsignedByte;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTRow extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrowdd39type");
    
    List<CTCell> getCList();
    
    CTCell[] getCArray();
    
    CTCell getCArray(final int p0);
    
    int sizeOfCArray();
    
    void setCArray(final CTCell[] p0);
    
    void setCArray(final int p0, final CTCell p1);
    
    CTCell insertNewC(final int p0);
    
    CTCell addNewC();
    
    void removeC(final int p0);
    
    CTExtensionList getExtLst();
    
    boolean isSetExtLst();
    
    void setExtLst(final CTExtensionList p0);
    
    CTExtensionList addNewExtLst();
    
    void unsetExtLst();
    
    long getR();
    
    XmlUnsignedInt xgetR();
    
    boolean isSetR();
    
    void setR(final long p0);
    
    void xsetR(final XmlUnsignedInt p0);
    
    void unsetR();
    
    List getSpans();
    
    STCellSpans xgetSpans();
    
    boolean isSetSpans();
    
    void setSpans(final List p0);
    
    void xsetSpans(final STCellSpans p0);
    
    void unsetSpans();
    
    long getS();
    
    XmlUnsignedInt xgetS();
    
    boolean isSetS();
    
    void setS(final long p0);
    
    void xsetS(final XmlUnsignedInt p0);
    
    void unsetS();
    
    boolean getCustomFormat();
    
    XmlBoolean xgetCustomFormat();
    
    boolean isSetCustomFormat();
    
    void setCustomFormat(final boolean p0);
    
    void xsetCustomFormat(final XmlBoolean p0);
    
    void unsetCustomFormat();
    
    double getHt();
    
    XmlDouble xgetHt();
    
    boolean isSetHt();
    
    void setHt(final double p0);
    
    void xsetHt(final XmlDouble p0);
    
    void unsetHt();
    
    boolean getHidden();
    
    XmlBoolean xgetHidden();
    
    boolean isSetHidden();
    
    void setHidden(final boolean p0);
    
    void xsetHidden(final XmlBoolean p0);
    
    void unsetHidden();
    
    boolean getCustomHeight();
    
    XmlBoolean xgetCustomHeight();
    
    boolean isSetCustomHeight();
    
    void setCustomHeight(final boolean p0);
    
    void xsetCustomHeight(final XmlBoolean p0);
    
    void unsetCustomHeight();
    
    short getOutlineLevel();
    
    XmlUnsignedByte xgetOutlineLevel();
    
    boolean isSetOutlineLevel();
    
    void setOutlineLevel(final short p0);
    
    void xsetOutlineLevel(final XmlUnsignedByte p0);
    
    void unsetOutlineLevel();
    
    boolean getCollapsed();
    
    XmlBoolean xgetCollapsed();
    
    boolean isSetCollapsed();
    
    void setCollapsed(final boolean p0);
    
    void xsetCollapsed(final XmlBoolean p0);
    
    void unsetCollapsed();
    
    boolean getThickTop();
    
    XmlBoolean xgetThickTop();
    
    boolean isSetThickTop();
    
    void setThickTop(final boolean p0);
    
    void xsetThickTop(final XmlBoolean p0);
    
    void unsetThickTop();
    
    boolean getThickBot();
    
    XmlBoolean xgetThickBot();
    
    boolean isSetThickBot();
    
    void setThickBot(final boolean p0);
    
    void xsetThickBot(final XmlBoolean p0);
    
    void unsetThickBot();
    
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
        
        public static CTRow newInstance() {
            return (CTRow)getTypeLoader().newInstance(CTRow.type, null);
        }
        
        public static CTRow newInstance(final XmlOptions options) {
            return (CTRow)getTypeLoader().newInstance(CTRow.type, options);
        }
        
        public static CTRow parse(final String xmlAsString) throws XmlException {
            return (CTRow)getTypeLoader().parse(xmlAsString, CTRow.type, null);
        }
        
        public static CTRow parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRow)getTypeLoader().parse(xmlAsString, CTRow.type, options);
        }
        
        public static CTRow parse(final File file) throws XmlException, IOException {
            return (CTRow)getTypeLoader().parse(file, CTRow.type, null);
        }
        
        public static CTRow parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRow)getTypeLoader().parse(file, CTRow.type, options);
        }
        
        public static CTRow parse(final URL u) throws XmlException, IOException {
            return (CTRow)getTypeLoader().parse(u, CTRow.type, null);
        }
        
        public static CTRow parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRow)getTypeLoader().parse(u, CTRow.type, options);
        }
        
        public static CTRow parse(final InputStream is) throws XmlException, IOException {
            return (CTRow)getTypeLoader().parse(is, CTRow.type, null);
        }
        
        public static CTRow parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRow)getTypeLoader().parse(is, CTRow.type, options);
        }
        
        public static CTRow parse(final Reader r) throws XmlException, IOException {
            return (CTRow)getTypeLoader().parse(r, CTRow.type, null);
        }
        
        public static CTRow parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRow)getTypeLoader().parse(r, CTRow.type, options);
        }
        
        public static CTRow parse(final XMLStreamReader sr) throws XmlException {
            return (CTRow)getTypeLoader().parse(sr, CTRow.type, null);
        }
        
        public static CTRow parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRow)getTypeLoader().parse(sr, CTRow.type, options);
        }
        
        public static CTRow parse(final Node node) throws XmlException {
            return (CTRow)getTypeLoader().parse(node, CTRow.type, null);
        }
        
        public static CTRow parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRow)getTypeLoader().parse(node, CTRow.type, options);
        }
        
        private Factory() {
        }
    }
}
