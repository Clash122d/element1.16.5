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
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import java.math.BigInteger;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCellAlignment extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcellalignmentb580type");
    
    STHorizontalAlignment.Enum getHorizontal();
    
    STHorizontalAlignment xgetHorizontal();
    
    boolean isSetHorizontal();
    
    void setHorizontal(final STHorizontalAlignment.Enum p0);
    
    void xsetHorizontal(final STHorizontalAlignment p0);
    
    void unsetHorizontal();
    
    STVerticalAlignment.Enum getVertical();
    
    STVerticalAlignment xgetVertical();
    
    boolean isSetVertical();
    
    void setVertical(final STVerticalAlignment.Enum p0);
    
    void xsetVertical(final STVerticalAlignment p0);
    
    void unsetVertical();
    
    BigInteger getTextRotation();
    
    STTextRotation xgetTextRotation();
    
    boolean isSetTextRotation();
    
    void setTextRotation(final BigInteger p0);
    
    void xsetTextRotation(final STTextRotation p0);
    
    void unsetTextRotation();
    
    boolean getWrapText();
    
    XmlBoolean xgetWrapText();
    
    boolean isSetWrapText();
    
    void setWrapText(final boolean p0);
    
    void xsetWrapText(final XmlBoolean p0);
    
    void unsetWrapText();
    
    long getIndent();
    
    XmlUnsignedInt xgetIndent();
    
    boolean isSetIndent();
    
    void setIndent(final long p0);
    
    void xsetIndent(final XmlUnsignedInt p0);
    
    void unsetIndent();
    
    int getRelativeIndent();
    
    XmlInt xgetRelativeIndent();
    
    boolean isSetRelativeIndent();
    
    void setRelativeIndent(final int p0);
    
    void xsetRelativeIndent(final XmlInt p0);
    
    void unsetRelativeIndent();
    
    boolean getJustifyLastLine();
    
    XmlBoolean xgetJustifyLastLine();
    
    boolean isSetJustifyLastLine();
    
    void setJustifyLastLine(final boolean p0);
    
    void xsetJustifyLastLine(final XmlBoolean p0);
    
    void unsetJustifyLastLine();
    
    boolean getShrinkToFit();
    
    XmlBoolean xgetShrinkToFit();
    
    boolean isSetShrinkToFit();
    
    void setShrinkToFit(final boolean p0);
    
    void xsetShrinkToFit(final XmlBoolean p0);
    
    void unsetShrinkToFit();
    
    long getReadingOrder();
    
    XmlUnsignedInt xgetReadingOrder();
    
    boolean isSetReadingOrder();
    
    void setReadingOrder(final long p0);
    
    void xsetReadingOrder(final XmlUnsignedInt p0);
    
    void unsetReadingOrder();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCellAlignment newInstance() {
            return (CTCellAlignment)getTypeLoader().newInstance(CTCellAlignment.type, null);
        }
        
        public static CTCellAlignment newInstance(final XmlOptions options) {
            return (CTCellAlignment)getTypeLoader().newInstance(CTCellAlignment.type, options);
        }
        
        public static CTCellAlignment parse(final String xmlAsString) throws XmlException {
            return (CTCellAlignment)getTypeLoader().parse(xmlAsString, CTCellAlignment.type, null);
        }
        
        public static CTCellAlignment parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCellAlignment)getTypeLoader().parse(xmlAsString, CTCellAlignment.type, options);
        }
        
        public static CTCellAlignment parse(final File file) throws XmlException, IOException {
            return (CTCellAlignment)getTypeLoader().parse(file, CTCellAlignment.type, null);
        }
        
        public static CTCellAlignment parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCellAlignment)getTypeLoader().parse(file, CTCellAlignment.type, options);
        }
        
        public static CTCellAlignment parse(final URL u) throws XmlException, IOException {
            return (CTCellAlignment)getTypeLoader().parse(u, CTCellAlignment.type, null);
        }
        
        public static CTCellAlignment parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCellAlignment)getTypeLoader().parse(u, CTCellAlignment.type, options);
        }
        
        public static CTCellAlignment parse(final InputStream is) throws XmlException, IOException {
            return (CTCellAlignment)getTypeLoader().parse(is, CTCellAlignment.type, null);
        }
        
        public static CTCellAlignment parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCellAlignment)getTypeLoader().parse(is, CTCellAlignment.type, options);
        }
        
        public static CTCellAlignment parse(final Reader r) throws XmlException, IOException {
            return (CTCellAlignment)getTypeLoader().parse(r, CTCellAlignment.type, null);
        }
        
        public static CTCellAlignment parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCellAlignment)getTypeLoader().parse(r, CTCellAlignment.type, options);
        }
        
        public static CTCellAlignment parse(final XMLStreamReader sr) throws XmlException {
            return (CTCellAlignment)getTypeLoader().parse(sr, CTCellAlignment.type, null);
        }
        
        public static CTCellAlignment parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCellAlignment)getTypeLoader().parse(sr, CTCellAlignment.type, options);
        }
        
        public static CTCellAlignment parse(final Node node) throws XmlException {
            return (CTCellAlignment)getTypeLoader().parse(node, CTCellAlignment.type, null);
        }
        
        public static CTCellAlignment parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCellAlignment)getTypeLoader().parse(node, CTCellAlignment.type, options);
        }
        
        private Factory() {
        }
    }
}
