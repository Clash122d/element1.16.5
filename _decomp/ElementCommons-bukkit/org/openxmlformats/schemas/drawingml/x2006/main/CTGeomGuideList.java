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

public interface CTGeomGuideList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctgeomguidelist364ftype");
    
    List<CTGeomGuide> getGdList();
    
    CTGeomGuide[] getGdArray();
    
    CTGeomGuide getGdArray(final int p0);
    
    int sizeOfGdArray();
    
    void setGdArray(final CTGeomGuide[] p0);
    
    void setGdArray(final int p0, final CTGeomGuide p1);
    
    CTGeomGuide insertNewGd(final int p0);
    
    CTGeomGuide addNewGd();
    
    void removeGd(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTGeomGuideList newInstance() {
            return (CTGeomGuideList)getTypeLoader().newInstance(CTGeomGuideList.type, null);
        }
        
        public static CTGeomGuideList newInstance(final XmlOptions options) {
            return (CTGeomGuideList)getTypeLoader().newInstance(CTGeomGuideList.type, options);
        }
        
        public static CTGeomGuideList parse(final String xmlAsString) throws XmlException {
            return (CTGeomGuideList)getTypeLoader().parse(xmlAsString, CTGeomGuideList.type, null);
        }
        
        public static CTGeomGuideList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTGeomGuideList)getTypeLoader().parse(xmlAsString, CTGeomGuideList.type, options);
        }
        
        public static CTGeomGuideList parse(final File file) throws XmlException, IOException {
            return (CTGeomGuideList)getTypeLoader().parse(file, CTGeomGuideList.type, null);
        }
        
        public static CTGeomGuideList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomGuideList)getTypeLoader().parse(file, CTGeomGuideList.type, options);
        }
        
        public static CTGeomGuideList parse(final URL u) throws XmlException, IOException {
            return (CTGeomGuideList)getTypeLoader().parse(u, CTGeomGuideList.type, null);
        }
        
        public static CTGeomGuideList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomGuideList)getTypeLoader().parse(u, CTGeomGuideList.type, options);
        }
        
        public static CTGeomGuideList parse(final InputStream is) throws XmlException, IOException {
            return (CTGeomGuideList)getTypeLoader().parse(is, CTGeomGuideList.type, null);
        }
        
        public static CTGeomGuideList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomGuideList)getTypeLoader().parse(is, CTGeomGuideList.type, options);
        }
        
        public static CTGeomGuideList parse(final Reader r) throws XmlException, IOException {
            return (CTGeomGuideList)getTypeLoader().parse(r, CTGeomGuideList.type, null);
        }
        
        public static CTGeomGuideList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTGeomGuideList)getTypeLoader().parse(r, CTGeomGuideList.type, options);
        }
        
        public static CTGeomGuideList parse(final XMLStreamReader sr) throws XmlException {
            return (CTGeomGuideList)getTypeLoader().parse(sr, CTGeomGuideList.type, null);
        }
        
        public static CTGeomGuideList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTGeomGuideList)getTypeLoader().parse(sr, CTGeomGuideList.type, options);
        }
        
        public static CTGeomGuideList parse(final Node node) throws XmlException {
            return (CTGeomGuideList)getTypeLoader().parse(node, CTGeomGuideList.type, null);
        }
        
        public static CTGeomGuideList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTGeomGuideList)getTypeLoader().parse(node, CTGeomGuideList.type, options);
        }
        
        private Factory() {
        }
    }
}
