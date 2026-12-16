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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTObject extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctobject47c9type");
    
    CTDrawing getDrawing();
    
    boolean isSetDrawing();
    
    void setDrawing(final CTDrawing p0);
    
    CTDrawing addNewDrawing();
    
    void unsetDrawing();
    
    CTControl getControl();
    
    boolean isSetControl();
    
    void setControl(final CTControl p0);
    
    CTControl addNewControl();
    
    void unsetControl();
    
    CTObjectLink getObjectLink();
    
    boolean isSetObjectLink();
    
    void setObjectLink(final CTObjectLink p0);
    
    CTObjectLink addNewObjectLink();
    
    void unsetObjectLink();
    
    CTObjectEmbed getObjectEmbed();
    
    boolean isSetObjectEmbed();
    
    void setObjectEmbed(final CTObjectEmbed p0);
    
    CTObjectEmbed addNewObjectEmbed();
    
    void unsetObjectEmbed();
    
    CTRel getMovie();
    
    boolean isSetMovie();
    
    void setMovie(final CTRel p0);
    
    CTRel addNewMovie();
    
    void unsetMovie();
    
    Object getDxaOrig();
    
    STTwipsMeasure xgetDxaOrig();
    
    boolean isSetDxaOrig();
    
    void setDxaOrig(final Object p0);
    
    void xsetDxaOrig(final STTwipsMeasure p0);
    
    void unsetDxaOrig();
    
    Object getDyaOrig();
    
    STTwipsMeasure xgetDyaOrig();
    
    boolean isSetDyaOrig();
    
    void setDyaOrig(final Object p0);
    
    void xsetDyaOrig(final STTwipsMeasure p0);
    
    void unsetDyaOrig();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTObject newInstance() {
            return (CTObject)getTypeLoader().newInstance(CTObject.type, null);
        }
        
        public static CTObject newInstance(final XmlOptions options) {
            return (CTObject)getTypeLoader().newInstance(CTObject.type, options);
        }
        
        public static CTObject parse(final String xmlAsString) throws XmlException {
            return (CTObject)getTypeLoader().parse(xmlAsString, CTObject.type, null);
        }
        
        public static CTObject parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTObject)getTypeLoader().parse(xmlAsString, CTObject.type, options);
        }
        
        public static CTObject parse(final File file) throws XmlException, IOException {
            return (CTObject)getTypeLoader().parse(file, CTObject.type, null);
        }
        
        public static CTObject parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTObject)getTypeLoader().parse(file, CTObject.type, options);
        }
        
        public static CTObject parse(final URL u) throws XmlException, IOException {
            return (CTObject)getTypeLoader().parse(u, CTObject.type, null);
        }
        
        public static CTObject parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTObject)getTypeLoader().parse(u, CTObject.type, options);
        }
        
        public static CTObject parse(final InputStream is) throws XmlException, IOException {
            return (CTObject)getTypeLoader().parse(is, CTObject.type, null);
        }
        
        public static CTObject parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTObject)getTypeLoader().parse(is, CTObject.type, options);
        }
        
        public static CTObject parse(final Reader r) throws XmlException, IOException {
            return (CTObject)getTypeLoader().parse(r, CTObject.type, null);
        }
        
        public static CTObject parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTObject)getTypeLoader().parse(r, CTObject.type, options);
        }
        
        public static CTObject parse(final XMLStreamReader sr) throws XmlException {
            return (CTObject)getTypeLoader().parse(sr, CTObject.type, null);
        }
        
        public static CTObject parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTObject)getTypeLoader().parse(sr, CTObject.type, options);
        }
        
        public static CTObject parse(final Node node) throws XmlException {
            return (CTObject)getTypeLoader().parse(node, CTObject.type, null);
        }
        
        public static CTObject parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTObject)getTypeLoader().parse(node, CTObject.type, options);
        }
        
        private Factory() {
        }
    }
}
