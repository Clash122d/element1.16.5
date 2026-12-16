// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.math;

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

public interface CTOMathPara extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctomathpara8825type");
    
    CTOMathParaPr getOMathParaPr();
    
    boolean isSetOMathParaPr();
    
    void setOMathParaPr(final CTOMathParaPr p0);
    
    CTOMathParaPr addNewOMathParaPr();
    
    void unsetOMathParaPr();
    
    List<CTOMath> getOMathList();
    
    CTOMath[] getOMathArray();
    
    CTOMath getOMathArray(final int p0);
    
    int sizeOfOMathArray();
    
    void setOMathArray(final CTOMath[] p0);
    
    void setOMathArray(final int p0, final CTOMath p1);
    
    CTOMath insertNewOMath(final int p0);
    
    CTOMath addNewOMath();
    
    void removeOMath(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTOMathPara newInstance() {
            return (CTOMathPara)getTypeLoader().newInstance(CTOMathPara.type, null);
        }
        
        public static CTOMathPara newInstance(final XmlOptions options) {
            return (CTOMathPara)getTypeLoader().newInstance(CTOMathPara.type, options);
        }
        
        public static CTOMathPara parse(final String xmlAsString) throws XmlException {
            return (CTOMathPara)getTypeLoader().parse(xmlAsString, CTOMathPara.type, null);
        }
        
        public static CTOMathPara parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTOMathPara)getTypeLoader().parse(xmlAsString, CTOMathPara.type, options);
        }
        
        public static CTOMathPara parse(final File file) throws XmlException, IOException {
            return (CTOMathPara)getTypeLoader().parse(file, CTOMathPara.type, null);
        }
        
        public static CTOMathPara parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTOMathPara)getTypeLoader().parse(file, CTOMathPara.type, options);
        }
        
        public static CTOMathPara parse(final URL u) throws XmlException, IOException {
            return (CTOMathPara)getTypeLoader().parse(u, CTOMathPara.type, null);
        }
        
        public static CTOMathPara parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTOMathPara)getTypeLoader().parse(u, CTOMathPara.type, options);
        }
        
        public static CTOMathPara parse(final InputStream is) throws XmlException, IOException {
            return (CTOMathPara)getTypeLoader().parse(is, CTOMathPara.type, null);
        }
        
        public static CTOMathPara parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTOMathPara)getTypeLoader().parse(is, CTOMathPara.type, options);
        }
        
        public static CTOMathPara parse(final Reader r) throws XmlException, IOException {
            return (CTOMathPara)getTypeLoader().parse(r, CTOMathPara.type, null);
        }
        
        public static CTOMathPara parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTOMathPara)getTypeLoader().parse(r, CTOMathPara.type, options);
        }
        
        public static CTOMathPara parse(final XMLStreamReader sr) throws XmlException {
            return (CTOMathPara)getTypeLoader().parse(sr, CTOMathPara.type, null);
        }
        
        public static CTOMathPara parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTOMathPara)getTypeLoader().parse(sr, CTOMathPara.type, options);
        }
        
        public static CTOMathPara parse(final Node node) throws XmlException {
            return (CTOMathPara)getTypeLoader().parse(node, CTOMathPara.type, null);
        }
        
        public static CTOMathPara parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTOMathPara)getTypeLoader().parse(node, CTOMathPara.type, options);
        }
        
        private Factory() {
        }
    }
}
