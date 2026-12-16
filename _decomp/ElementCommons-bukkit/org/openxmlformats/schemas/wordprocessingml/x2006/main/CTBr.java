// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTBr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctbr7dd8type");
    
    STBrType.Enum getType();
    
    STBrType xgetType();
    
    boolean isSetType();
    
    void setType(final STBrType.Enum p0);
    
    void xsetType(final STBrType p0);
    
    void unsetType();
    
    STBrClear.Enum getClear();
    
    STBrClear xgetClear();
    
    boolean isSetClear();
    
    void setClear(final STBrClear.Enum p0);
    
    void xsetClear(final STBrClear p0);
    
    void unsetClear();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTBr newInstance() {
            return (CTBr)getTypeLoader().newInstance(CTBr.type, null);
        }
        
        public static CTBr newInstance(final XmlOptions options) {
            return (CTBr)getTypeLoader().newInstance(CTBr.type, options);
        }
        
        public static CTBr parse(final String xmlAsString) throws XmlException {
            return (CTBr)getTypeLoader().parse(xmlAsString, CTBr.type, null);
        }
        
        public static CTBr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTBr)getTypeLoader().parse(xmlAsString, CTBr.type, options);
        }
        
        public static CTBr parse(final File file) throws XmlException, IOException {
            return (CTBr)getTypeLoader().parse(file, CTBr.type, null);
        }
        
        public static CTBr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTBr)getTypeLoader().parse(file, CTBr.type, options);
        }
        
        public static CTBr parse(final URL u) throws XmlException, IOException {
            return (CTBr)getTypeLoader().parse(u, CTBr.type, null);
        }
        
        public static CTBr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTBr)getTypeLoader().parse(u, CTBr.type, options);
        }
        
        public static CTBr parse(final InputStream is) throws XmlException, IOException {
            return (CTBr)getTypeLoader().parse(is, CTBr.type, null);
        }
        
        public static CTBr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTBr)getTypeLoader().parse(is, CTBr.type, options);
        }
        
        public static CTBr parse(final Reader r) throws XmlException, IOException {
            return (CTBr)getTypeLoader().parse(r, CTBr.type, null);
        }
        
        public static CTBr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTBr)getTypeLoader().parse(r, CTBr.type, options);
        }
        
        public static CTBr parse(final XMLStreamReader sr) throws XmlException {
            return (CTBr)getTypeLoader().parse(sr, CTBr.type, null);
        }
        
        public static CTBr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTBr)getTypeLoader().parse(sr, CTBr.type, options);
        }
        
        public static CTBr parse(final Node node) throws XmlException {
            return (CTBr)getTypeLoader().parse(node, CTBr.type, null);
        }
        
        public static CTBr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTBr)getTypeLoader().parse(node, CTBr.type, options);
        }
        
        private Factory() {
        }
    }
}
