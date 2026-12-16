// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface CTEffectStyleList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cteffectstylelistc50ftype");
    
    List<CTEffectStyleItem> getEffectStyleList();
    
    CTEffectStyleItem[] getEffectStyleArray();
    
    CTEffectStyleItem getEffectStyleArray(final int p0);
    
    int sizeOfEffectStyleArray();
    
    void setEffectStyleArray(final CTEffectStyleItem[] p0);
    
    void setEffectStyleArray(final int p0, final CTEffectStyleItem p1);
    
    CTEffectStyleItem insertNewEffectStyle(final int p0);
    
    CTEffectStyleItem addNewEffectStyle();
    
    void removeEffectStyle(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTEffectStyleList newInstance() {
            return (CTEffectStyleList)getTypeLoader().newInstance(CTEffectStyleList.type, null);
        }
        
        public static CTEffectStyleList newInstance(final XmlOptions options) {
            return (CTEffectStyleList)getTypeLoader().newInstance(CTEffectStyleList.type, options);
        }
        
        public static CTEffectStyleList parse(final String xmlAsString) throws XmlException {
            return (CTEffectStyleList)getTypeLoader().parse(xmlAsString, CTEffectStyleList.type, null);
        }
        
        public static CTEffectStyleList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTEffectStyleList)getTypeLoader().parse(xmlAsString, CTEffectStyleList.type, options);
        }
        
        public static CTEffectStyleList parse(final File file) throws XmlException, IOException {
            return (CTEffectStyleList)getTypeLoader().parse(file, CTEffectStyleList.type, null);
        }
        
        public static CTEffectStyleList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectStyleList)getTypeLoader().parse(file, CTEffectStyleList.type, options);
        }
        
        public static CTEffectStyleList parse(final URL u) throws XmlException, IOException {
            return (CTEffectStyleList)getTypeLoader().parse(u, CTEffectStyleList.type, null);
        }
        
        public static CTEffectStyleList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectStyleList)getTypeLoader().parse(u, CTEffectStyleList.type, options);
        }
        
        public static CTEffectStyleList parse(final InputStream is) throws XmlException, IOException {
            return (CTEffectStyleList)getTypeLoader().parse(is, CTEffectStyleList.type, null);
        }
        
        public static CTEffectStyleList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectStyleList)getTypeLoader().parse(is, CTEffectStyleList.type, options);
        }
        
        public static CTEffectStyleList parse(final Reader r) throws XmlException, IOException {
            return (CTEffectStyleList)getTypeLoader().parse(r, CTEffectStyleList.type, null);
        }
        
        public static CTEffectStyleList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTEffectStyleList)getTypeLoader().parse(r, CTEffectStyleList.type, options);
        }
        
        public static CTEffectStyleList parse(final XMLStreamReader sr) throws XmlException {
            return (CTEffectStyleList)getTypeLoader().parse(sr, CTEffectStyleList.type, null);
        }
        
        public static CTEffectStyleList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTEffectStyleList)getTypeLoader().parse(sr, CTEffectStyleList.type, options);
        }
        
        public static CTEffectStyleList parse(final Node node) throws XmlException {
            return (CTEffectStyleList)getTypeLoader().parse(node, CTEffectStyleList.type, null);
        }
        
        public static CTEffectStyleList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTEffectStyleList)getTypeLoader().parse(node, CTEffectStyleList.type, options);
        }
        
        private Factory() {
        }
    }
}
