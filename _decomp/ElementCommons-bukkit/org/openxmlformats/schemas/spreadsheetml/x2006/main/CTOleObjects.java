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
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTOleObjects extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctoleobjects1455type");
    
    List<CTOleObject> getOleObjectList();
    
    CTOleObject[] getOleObjectArray();
    
    CTOleObject getOleObjectArray(final int p0);
    
    int sizeOfOleObjectArray();
    
    void setOleObjectArray(final CTOleObject[] p0);
    
    void setOleObjectArray(final int p0, final CTOleObject p1);
    
    CTOleObject insertNewOleObject(final int p0);
    
    CTOleObject addNewOleObject();
    
    void removeOleObject(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOleObjects newInstance() {
            return (CTOleObjects)getTypeLoader().newInstance(CTOleObjects.type, null);
        }
        
        public static CTOleObjects newInstance(final XmlOptions options) {
            return (CTOleObjects)getTypeLoader().newInstance(CTOleObjects.type, options);
        }
        
        public static CTOleObjects parse(final String xmlAsString) throws XmlException {
            return (CTOleObjects)getTypeLoader().parse(xmlAsString, CTOleObjects.type, null);
        }
        
        public static CTOleObjects parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOleObjects)getTypeLoader().parse(xmlAsString, CTOleObjects.type, options);
        }
        
        public static CTOleObjects parse(final File file) throws XmlException, IOException {
            return (CTOleObjects)getTypeLoader().parse(file, CTOleObjects.type, null);
        }
        
        public static CTOleObjects parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOleObjects)getTypeLoader().parse(file, CTOleObjects.type, options);
        }
        
        public static CTOleObjects parse(final URL u) throws XmlException, IOException {
            return (CTOleObjects)getTypeLoader().parse(u, CTOleObjects.type, null);
        }
        
        public static CTOleObjects parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOleObjects)getTypeLoader().parse(u, CTOleObjects.type, options);
        }
        
        public static CTOleObjects parse(final InputStream is) throws XmlException, IOException {
            return (CTOleObjects)getTypeLoader().parse(is, CTOleObjects.type, null);
        }
        
        public static CTOleObjects parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOleObjects)getTypeLoader().parse(is, CTOleObjects.type, options);
        }
        
        public static CTOleObjects parse(final Reader r) throws XmlException, IOException {
            return (CTOleObjects)getTypeLoader().parse(r, CTOleObjects.type, null);
        }
        
        public static CTOleObjects parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOleObjects)getTypeLoader().parse(r, CTOleObjects.type, options);
        }
        
        public static CTOleObjects parse(final XMLStreamReader sr) throws XmlException {
            return (CTOleObjects)getTypeLoader().parse(sr, CTOleObjects.type, null);
        }
        
        public static CTOleObjects parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOleObjects)getTypeLoader().parse(sr, CTOleObjects.type, options);
        }
        
        public static CTOleObjects parse(final Node node) throws XmlException {
            return (CTOleObjects)getTypeLoader().parse(node, CTOleObjects.type, null);
        }
        
        public static CTOleObjects parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOleObjects)getTypeLoader().parse(node, CTOleObjects.type, options);
        }
        
        private Factory() {
        }
    }
}
