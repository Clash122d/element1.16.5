// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml;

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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTextPath extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextpath14f0type");
    
    String getId();
    
    XmlString xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlString p0);
    
    void unsetId();
    
    String getStyle();
    
    XmlString xgetStyle();
    
    boolean isSetStyle();
    
    void setStyle(final String p0);
    
    void xsetStyle(final XmlString p0);
    
    void unsetStyle();
    
    STTrueFalse.Enum getOn();
    
    STTrueFalse xgetOn();
    
    boolean isSetOn();
    
    void setOn(final STTrueFalse.Enum p0);
    
    void xsetOn(final STTrueFalse p0);
    
    void unsetOn();
    
    STTrueFalse.Enum getFitshape();
    
    STTrueFalse xgetFitshape();
    
    boolean isSetFitshape();
    
    void setFitshape(final STTrueFalse.Enum p0);
    
    void xsetFitshape(final STTrueFalse p0);
    
    void unsetFitshape();
    
    STTrueFalse.Enum getFitpath();
    
    STTrueFalse xgetFitpath();
    
    boolean isSetFitpath();
    
    void setFitpath(final STTrueFalse.Enum p0);
    
    void xsetFitpath(final STTrueFalse p0);
    
    void unsetFitpath();
    
    STTrueFalse.Enum getTrim();
    
    STTrueFalse xgetTrim();
    
    boolean isSetTrim();
    
    void setTrim(final STTrueFalse.Enum p0);
    
    void xsetTrim(final STTrueFalse p0);
    
    void unsetTrim();
    
    STTrueFalse.Enum getXscale();
    
    STTrueFalse xgetXscale();
    
    boolean isSetXscale();
    
    void setXscale(final STTrueFalse.Enum p0);
    
    void xsetXscale(final STTrueFalse p0);
    
    void unsetXscale();
    
    String getString();
    
    XmlString xgetString();
    
    boolean isSetString();
    
    void setString(final String p0);
    
    void xsetString(final XmlString p0);
    
    void unsetString();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextPath newInstance() {
            return (CTTextPath)getTypeLoader().newInstance(CTTextPath.type, null);
        }
        
        public static CTTextPath newInstance(final XmlOptions options) {
            return (CTTextPath)getTypeLoader().newInstance(CTTextPath.type, options);
        }
        
        public static CTTextPath parse(final String xmlAsString) throws XmlException {
            return (CTTextPath)getTypeLoader().parse(xmlAsString, CTTextPath.type, null);
        }
        
        public static CTTextPath parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextPath)getTypeLoader().parse(xmlAsString, CTTextPath.type, options);
        }
        
        public static CTTextPath parse(final File file) throws XmlException, IOException {
            return (CTTextPath)getTypeLoader().parse(file, CTTextPath.type, null);
        }
        
        public static CTTextPath parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextPath)getTypeLoader().parse(file, CTTextPath.type, options);
        }
        
        public static CTTextPath parse(final URL u) throws XmlException, IOException {
            return (CTTextPath)getTypeLoader().parse(u, CTTextPath.type, null);
        }
        
        public static CTTextPath parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextPath)getTypeLoader().parse(u, CTTextPath.type, options);
        }
        
        public static CTTextPath parse(final InputStream is) throws XmlException, IOException {
            return (CTTextPath)getTypeLoader().parse(is, CTTextPath.type, null);
        }
        
        public static CTTextPath parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextPath)getTypeLoader().parse(is, CTTextPath.type, options);
        }
        
        public static CTTextPath parse(final Reader r) throws XmlException, IOException {
            return (CTTextPath)getTypeLoader().parse(r, CTTextPath.type, null);
        }
        
        public static CTTextPath parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextPath)getTypeLoader().parse(r, CTTextPath.type, options);
        }
        
        public static CTTextPath parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextPath)getTypeLoader().parse(sr, CTTextPath.type, null);
        }
        
        public static CTTextPath parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextPath)getTypeLoader().parse(sr, CTTextPath.type, options);
        }
        
        public static CTTextPath parse(final Node node) throws XmlException {
            return (CTTextPath)getTypeLoader().parse(node, CTTextPath.type, null);
        }
        
        public static CTTextPath parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextPath)getTypeLoader().parse(node, CTTextPath.type, options);
        }
        
        private Factory() {
        }
    }
}
