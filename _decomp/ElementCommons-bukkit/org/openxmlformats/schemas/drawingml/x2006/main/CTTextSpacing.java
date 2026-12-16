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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTextSpacing extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextspacingef87type");
    
    CTTextSpacingPercent getSpcPct();
    
    boolean isSetSpcPct();
    
    void setSpcPct(final CTTextSpacingPercent p0);
    
    CTTextSpacingPercent addNewSpcPct();
    
    void unsetSpcPct();
    
    CTTextSpacingPoint getSpcPts();
    
    boolean isSetSpcPts();
    
    void setSpcPts(final CTTextSpacingPoint p0);
    
    CTTextSpacingPoint addNewSpcPts();
    
    void unsetSpcPts();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextSpacing newInstance() {
            return (CTTextSpacing)getTypeLoader().newInstance(CTTextSpacing.type, null);
        }
        
        public static CTTextSpacing newInstance(final XmlOptions options) {
            return (CTTextSpacing)getTypeLoader().newInstance(CTTextSpacing.type, options);
        }
        
        public static CTTextSpacing parse(final String xmlAsString) throws XmlException {
            return (CTTextSpacing)getTypeLoader().parse(xmlAsString, CTTextSpacing.type, null);
        }
        
        public static CTTextSpacing parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextSpacing)getTypeLoader().parse(xmlAsString, CTTextSpacing.type, options);
        }
        
        public static CTTextSpacing parse(final File file) throws XmlException, IOException {
            return (CTTextSpacing)getTypeLoader().parse(file, CTTextSpacing.type, null);
        }
        
        public static CTTextSpacing parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacing)getTypeLoader().parse(file, CTTextSpacing.type, options);
        }
        
        public static CTTextSpacing parse(final URL u) throws XmlException, IOException {
            return (CTTextSpacing)getTypeLoader().parse(u, CTTextSpacing.type, null);
        }
        
        public static CTTextSpacing parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacing)getTypeLoader().parse(u, CTTextSpacing.type, options);
        }
        
        public static CTTextSpacing parse(final InputStream is) throws XmlException, IOException {
            return (CTTextSpacing)getTypeLoader().parse(is, CTTextSpacing.type, null);
        }
        
        public static CTTextSpacing parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacing)getTypeLoader().parse(is, CTTextSpacing.type, options);
        }
        
        public static CTTextSpacing parse(final Reader r) throws XmlException, IOException {
            return (CTTextSpacing)getTypeLoader().parse(r, CTTextSpacing.type, null);
        }
        
        public static CTTextSpacing parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextSpacing)getTypeLoader().parse(r, CTTextSpacing.type, options);
        }
        
        public static CTTextSpacing parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextSpacing)getTypeLoader().parse(sr, CTTextSpacing.type, null);
        }
        
        public static CTTextSpacing parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextSpacing)getTypeLoader().parse(sr, CTTextSpacing.type, options);
        }
        
        public static CTTextSpacing parse(final Node node) throws XmlException {
            return (CTTextSpacing)getTypeLoader().parse(node, CTTextSpacing.type, null);
        }
        
        public static CTTextSpacing parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextSpacing)getTypeLoader().parse(node, CTTextSpacing.type, options);
        }
        
        private Factory() {
        }
    }
}
