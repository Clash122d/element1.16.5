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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCellProtection extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcellprotectionf524type");
    
    boolean getLocked();
    
    XmlBoolean xgetLocked();
    
    boolean isSetLocked();
    
    void setLocked(final boolean p0);
    
    void xsetLocked(final XmlBoolean p0);
    
    void unsetLocked();
    
    boolean getHidden();
    
    XmlBoolean xgetHidden();
    
    boolean isSetHidden();
    
    void setHidden(final boolean p0);
    
    void xsetHidden(final XmlBoolean p0);
    
    void unsetHidden();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCellProtection newInstance() {
            return (CTCellProtection)getTypeLoader().newInstance(CTCellProtection.type, null);
        }
        
        public static CTCellProtection newInstance(final XmlOptions options) {
            return (CTCellProtection)getTypeLoader().newInstance(CTCellProtection.type, options);
        }
        
        public static CTCellProtection parse(final String xmlAsString) throws XmlException {
            return (CTCellProtection)getTypeLoader().parse(xmlAsString, CTCellProtection.type, null);
        }
        
        public static CTCellProtection parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCellProtection)getTypeLoader().parse(xmlAsString, CTCellProtection.type, options);
        }
        
        public static CTCellProtection parse(final File file) throws XmlException, IOException {
            return (CTCellProtection)getTypeLoader().parse(file, CTCellProtection.type, null);
        }
        
        public static CTCellProtection parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCellProtection)getTypeLoader().parse(file, CTCellProtection.type, options);
        }
        
        public static CTCellProtection parse(final URL u) throws XmlException, IOException {
            return (CTCellProtection)getTypeLoader().parse(u, CTCellProtection.type, null);
        }
        
        public static CTCellProtection parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCellProtection)getTypeLoader().parse(u, CTCellProtection.type, options);
        }
        
        public static CTCellProtection parse(final InputStream is) throws XmlException, IOException {
            return (CTCellProtection)getTypeLoader().parse(is, CTCellProtection.type, null);
        }
        
        public static CTCellProtection parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCellProtection)getTypeLoader().parse(is, CTCellProtection.type, options);
        }
        
        public static CTCellProtection parse(final Reader r) throws XmlException, IOException {
            return (CTCellProtection)getTypeLoader().parse(r, CTCellProtection.type, null);
        }
        
        public static CTCellProtection parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCellProtection)getTypeLoader().parse(r, CTCellProtection.type, options);
        }
        
        public static CTCellProtection parse(final XMLStreamReader sr) throws XmlException {
            return (CTCellProtection)getTypeLoader().parse(sr, CTCellProtection.type, null);
        }
        
        public static CTCellProtection parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCellProtection)getTypeLoader().parse(sr, CTCellProtection.type, options);
        }
        
        public static CTCellProtection parse(final Node node) throws XmlException {
            return (CTCellProtection)getTypeLoader().parse(node, CTCellProtection.type, null);
        }
        
        public static CTCellProtection parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCellProtection)getTypeLoader().parse(node, CTCellProtection.type, options);
        }
        
        private Factory() {
        }
    }
}
