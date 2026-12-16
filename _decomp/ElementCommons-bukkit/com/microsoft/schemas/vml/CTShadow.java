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
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STColorType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTShadow extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctshadowdfdetype");
    
    String getId();
    
    XmlString xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlString p0);
    
    void unsetId();
    
    STTrueFalse.Enum getOn();
    
    STTrueFalse xgetOn();
    
    boolean isSetOn();
    
    void setOn(final STTrueFalse.Enum p0);
    
    void xsetOn(final STTrueFalse p0);
    
    void unsetOn();
    
    STShadowType.Enum getType();
    
    STShadowType xgetType();
    
    boolean isSetType();
    
    void setType(final STShadowType.Enum p0);
    
    void xsetType(final STShadowType p0);
    
    void unsetType();
    
    STTrueFalse.Enum getObscured();
    
    STTrueFalse xgetObscured();
    
    boolean isSetObscured();
    
    void setObscured(final STTrueFalse.Enum p0);
    
    void xsetObscured(final STTrueFalse p0);
    
    void unsetObscured();
    
    String getColor();
    
    STColorType xgetColor();
    
    boolean isSetColor();
    
    void setColor(final String p0);
    
    void xsetColor(final STColorType p0);
    
    void unsetColor();
    
    String getOpacity();
    
    XmlString xgetOpacity();
    
    boolean isSetOpacity();
    
    void setOpacity(final String p0);
    
    void xsetOpacity(final XmlString p0);
    
    void unsetOpacity();
    
    String getOffset();
    
    XmlString xgetOffset();
    
    boolean isSetOffset();
    
    void setOffset(final String p0);
    
    void xsetOffset(final XmlString p0);
    
    void unsetOffset();
    
    String getColor2();
    
    STColorType xgetColor2();
    
    boolean isSetColor2();
    
    void setColor2(final String p0);
    
    void xsetColor2(final STColorType p0);
    
    void unsetColor2();
    
    String getOffset2();
    
    XmlString xgetOffset2();
    
    boolean isSetOffset2();
    
    void setOffset2(final String p0);
    
    void xsetOffset2(final XmlString p0);
    
    void unsetOffset2();
    
    String getOrigin();
    
    XmlString xgetOrigin();
    
    boolean isSetOrigin();
    
    void setOrigin(final String p0);
    
    void xsetOrigin(final XmlString p0);
    
    void unsetOrigin();
    
    String getMatrix();
    
    XmlString xgetMatrix();
    
    boolean isSetMatrix();
    
    void setMatrix(final String p0);
    
    void xsetMatrix(final XmlString p0);
    
    void unsetMatrix();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTShadow newInstance() {
            return (CTShadow)getTypeLoader().newInstance(CTShadow.type, null);
        }
        
        public static CTShadow newInstance(final XmlOptions options) {
            return (CTShadow)getTypeLoader().newInstance(CTShadow.type, options);
        }
        
        public static CTShadow parse(final String xmlAsString) throws XmlException {
            return (CTShadow)getTypeLoader().parse(xmlAsString, CTShadow.type, null);
        }
        
        public static CTShadow parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTShadow)getTypeLoader().parse(xmlAsString, CTShadow.type, options);
        }
        
        public static CTShadow parse(final File file) throws XmlException, IOException {
            return (CTShadow)getTypeLoader().parse(file, CTShadow.type, null);
        }
        
        public static CTShadow parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTShadow)getTypeLoader().parse(file, CTShadow.type, options);
        }
        
        public static CTShadow parse(final URL u) throws XmlException, IOException {
            return (CTShadow)getTypeLoader().parse(u, CTShadow.type, null);
        }
        
        public static CTShadow parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTShadow)getTypeLoader().parse(u, CTShadow.type, options);
        }
        
        public static CTShadow parse(final InputStream is) throws XmlException, IOException {
            return (CTShadow)getTypeLoader().parse(is, CTShadow.type, null);
        }
        
        public static CTShadow parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTShadow)getTypeLoader().parse(is, CTShadow.type, options);
        }
        
        public static CTShadow parse(final Reader r) throws XmlException, IOException {
            return (CTShadow)getTypeLoader().parse(r, CTShadow.type, null);
        }
        
        public static CTShadow parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTShadow)getTypeLoader().parse(r, CTShadow.type, options);
        }
        
        public static CTShadow parse(final XMLStreamReader sr) throws XmlException {
            return (CTShadow)getTypeLoader().parse(sr, CTShadow.type, null);
        }
        
        public static CTShadow parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTShadow)getTypeLoader().parse(sr, CTShadow.type, options);
        }
        
        public static CTShadow parse(final Node node) throws XmlException {
            return (CTShadow)getTypeLoader().parse(node, CTShadow.type, null);
        }
        
        public static CTShadow parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTShadow)getTypeLoader().parse(node, CTShadow.type, options);
        }
        
        private Factory() {
        }
    }
}
