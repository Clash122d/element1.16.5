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

public interface CTLineStyleList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlinestylelist510ctype");
    
    List<CTLineProperties> getLnList();
    
    CTLineProperties[] getLnArray();
    
    CTLineProperties getLnArray(final int p0);
    
    int sizeOfLnArray();
    
    void setLnArray(final CTLineProperties[] p0);
    
    void setLnArray(final int p0, final CTLineProperties p1);
    
    CTLineProperties insertNewLn(final int p0);
    
    CTLineProperties addNewLn();
    
    void removeLn(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLineStyleList newInstance() {
            return (CTLineStyleList)getTypeLoader().newInstance(CTLineStyleList.type, null);
        }
        
        public static CTLineStyleList newInstance(final XmlOptions options) {
            return (CTLineStyleList)getTypeLoader().newInstance(CTLineStyleList.type, options);
        }
        
        public static CTLineStyleList parse(final String xmlAsString) throws XmlException {
            return (CTLineStyleList)getTypeLoader().parse(xmlAsString, CTLineStyleList.type, null);
        }
        
        public static CTLineStyleList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLineStyleList)getTypeLoader().parse(xmlAsString, CTLineStyleList.type, options);
        }
        
        public static CTLineStyleList parse(final File file) throws XmlException, IOException {
            return (CTLineStyleList)getTypeLoader().parse(file, CTLineStyleList.type, null);
        }
        
        public static CTLineStyleList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLineStyleList)getTypeLoader().parse(file, CTLineStyleList.type, options);
        }
        
        public static CTLineStyleList parse(final URL u) throws XmlException, IOException {
            return (CTLineStyleList)getTypeLoader().parse(u, CTLineStyleList.type, null);
        }
        
        public static CTLineStyleList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLineStyleList)getTypeLoader().parse(u, CTLineStyleList.type, options);
        }
        
        public static CTLineStyleList parse(final InputStream is) throws XmlException, IOException {
            return (CTLineStyleList)getTypeLoader().parse(is, CTLineStyleList.type, null);
        }
        
        public static CTLineStyleList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLineStyleList)getTypeLoader().parse(is, CTLineStyleList.type, options);
        }
        
        public static CTLineStyleList parse(final Reader r) throws XmlException, IOException {
            return (CTLineStyleList)getTypeLoader().parse(r, CTLineStyleList.type, null);
        }
        
        public static CTLineStyleList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLineStyleList)getTypeLoader().parse(r, CTLineStyleList.type, options);
        }
        
        public static CTLineStyleList parse(final XMLStreamReader sr) throws XmlException {
            return (CTLineStyleList)getTypeLoader().parse(sr, CTLineStyleList.type, null);
        }
        
        public static CTLineStyleList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLineStyleList)getTypeLoader().parse(sr, CTLineStyleList.type, options);
        }
        
        public static CTLineStyleList parse(final Node node) throws XmlException {
            return (CTLineStyleList)getTypeLoader().parse(node, CTLineStyleList.type, null);
        }
        
        public static CTLineStyleList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLineStyleList)getTypeLoader().parse(node, CTLineStyleList.type, options);
        }
        
        private Factory() {
        }
    }
}
