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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTPageBreak extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpagebreakeb4ftype");
    
    List<CTBreak> getBrkList();
    
    CTBreak[] getBrkArray();
    
    CTBreak getBrkArray(final int p0);
    
    int sizeOfBrkArray();
    
    void setBrkArray(final CTBreak[] p0);
    
    void setBrkArray(final int p0, final CTBreak p1);
    
    CTBreak insertNewBrk(final int p0);
    
    CTBreak addNewBrk();
    
    void removeBrk(final int p0);
    
    long getCount();
    
    XmlUnsignedInt xgetCount();
    
    boolean isSetCount();
    
    void setCount(final long p0);
    
    void xsetCount(final XmlUnsignedInt p0);
    
    void unsetCount();
    
    long getManualBreakCount();
    
    XmlUnsignedInt xgetManualBreakCount();
    
    boolean isSetManualBreakCount();
    
    void setManualBreakCount(final long p0);
    
    void xsetManualBreakCount(final XmlUnsignedInt p0);
    
    void unsetManualBreakCount();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPageBreak newInstance() {
            return (CTPageBreak)getTypeLoader().newInstance(CTPageBreak.type, null);
        }
        
        public static CTPageBreak newInstance(final XmlOptions options) {
            return (CTPageBreak)getTypeLoader().newInstance(CTPageBreak.type, options);
        }
        
        public static CTPageBreak parse(final String xmlAsString) throws XmlException {
            return (CTPageBreak)getTypeLoader().parse(xmlAsString, CTPageBreak.type, null);
        }
        
        public static CTPageBreak parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPageBreak)getTypeLoader().parse(xmlAsString, CTPageBreak.type, options);
        }
        
        public static CTPageBreak parse(final File file) throws XmlException, IOException {
            return (CTPageBreak)getTypeLoader().parse(file, CTPageBreak.type, null);
        }
        
        public static CTPageBreak parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPageBreak)getTypeLoader().parse(file, CTPageBreak.type, options);
        }
        
        public static CTPageBreak parse(final URL u) throws XmlException, IOException {
            return (CTPageBreak)getTypeLoader().parse(u, CTPageBreak.type, null);
        }
        
        public static CTPageBreak parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPageBreak)getTypeLoader().parse(u, CTPageBreak.type, options);
        }
        
        public static CTPageBreak parse(final InputStream is) throws XmlException, IOException {
            return (CTPageBreak)getTypeLoader().parse(is, CTPageBreak.type, null);
        }
        
        public static CTPageBreak parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPageBreak)getTypeLoader().parse(is, CTPageBreak.type, options);
        }
        
        public static CTPageBreak parse(final Reader r) throws XmlException, IOException {
            return (CTPageBreak)getTypeLoader().parse(r, CTPageBreak.type, null);
        }
        
        public static CTPageBreak parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPageBreak)getTypeLoader().parse(r, CTPageBreak.type, options);
        }
        
        public static CTPageBreak parse(final XMLStreamReader sr) throws XmlException {
            return (CTPageBreak)getTypeLoader().parse(sr, CTPageBreak.type, null);
        }
        
        public static CTPageBreak parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPageBreak)getTypeLoader().parse(sr, CTPageBreak.type, options);
        }
        
        public static CTPageBreak parse(final Node node) throws XmlException {
            return (CTPageBreak)getTypeLoader().parse(node, CTPageBreak.type, null);
        }
        
        public static CTPageBreak parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPageBreak)getTypeLoader().parse(node, CTPageBreak.type, options);
        }
        
        private Factory() {
        }
    }
}
