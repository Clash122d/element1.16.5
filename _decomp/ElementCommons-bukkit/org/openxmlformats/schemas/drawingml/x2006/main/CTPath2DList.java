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

public interface CTPath2DList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctpath2dlistb010type");
    
    List<CTPath2D> getPathList();
    
    CTPath2D[] getPathArray();
    
    CTPath2D getPathArray(final int p0);
    
    int sizeOfPathArray();
    
    void setPathArray(final CTPath2D[] p0);
    
    void setPathArray(final int p0, final CTPath2D p1);
    
    CTPath2D insertNewPath(final int p0);
    
    CTPath2D addNewPath();
    
    void removePath(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTPath2DList newInstance() {
            return (CTPath2DList)getTypeLoader().newInstance(CTPath2DList.type, null);
        }
        
        public static CTPath2DList newInstance(final XmlOptions options) {
            return (CTPath2DList)getTypeLoader().newInstance(CTPath2DList.type, options);
        }
        
        public static CTPath2DList parse(final String xmlAsString) throws XmlException {
            return (CTPath2DList)getTypeLoader().parse(xmlAsString, CTPath2DList.type, null);
        }
        
        public static CTPath2DList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTPath2DList)getTypeLoader().parse(xmlAsString, CTPath2DList.type, options);
        }
        
        public static CTPath2DList parse(final File file) throws XmlException, IOException {
            return (CTPath2DList)getTypeLoader().parse(file, CTPath2DList.type, null);
        }
        
        public static CTPath2DList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DList)getTypeLoader().parse(file, CTPath2DList.type, options);
        }
        
        public static CTPath2DList parse(final URL u) throws XmlException, IOException {
            return (CTPath2DList)getTypeLoader().parse(u, CTPath2DList.type, null);
        }
        
        public static CTPath2DList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DList)getTypeLoader().parse(u, CTPath2DList.type, options);
        }
        
        public static CTPath2DList parse(final InputStream is) throws XmlException, IOException {
            return (CTPath2DList)getTypeLoader().parse(is, CTPath2DList.type, null);
        }
        
        public static CTPath2DList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DList)getTypeLoader().parse(is, CTPath2DList.type, options);
        }
        
        public static CTPath2DList parse(final Reader r) throws XmlException, IOException {
            return (CTPath2DList)getTypeLoader().parse(r, CTPath2DList.type, null);
        }
        
        public static CTPath2DList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTPath2DList)getTypeLoader().parse(r, CTPath2DList.type, options);
        }
        
        public static CTPath2DList parse(final XMLStreamReader sr) throws XmlException {
            return (CTPath2DList)getTypeLoader().parse(sr, CTPath2DList.type, null);
        }
        
        public static CTPath2DList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTPath2DList)getTypeLoader().parse(sr, CTPath2DList.type, options);
        }
        
        public static CTPath2DList parse(final Node node) throws XmlException {
            return (CTPath2DList)getTypeLoader().parse(node, CTPath2DList.type, null);
        }
        
        public static CTPath2DList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTPath2DList)getTypeLoader().parse(node, CTPath2DList.type, options);
        }
        
        private Factory() {
        }
    }
}
