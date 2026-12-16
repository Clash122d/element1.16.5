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

public interface CTTextBody extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttextbodya3catype");
    
    CTTextBodyProperties getBodyPr();
    
    void setBodyPr(final CTTextBodyProperties p0);
    
    CTTextBodyProperties addNewBodyPr();
    
    CTTextListStyle getLstStyle();
    
    boolean isSetLstStyle();
    
    void setLstStyle(final CTTextListStyle p0);
    
    CTTextListStyle addNewLstStyle();
    
    void unsetLstStyle();
    
    List<CTTextParagraph> getPList();
    
    CTTextParagraph[] getPArray();
    
    CTTextParagraph getPArray(final int p0);
    
    int sizeOfPArray();
    
    void setPArray(final CTTextParagraph[] p0);
    
    void setPArray(final int p0, final CTTextParagraph p1);
    
    CTTextParagraph insertNewP(final int p0);
    
    CTTextParagraph addNewP();
    
    void removeP(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTextBody newInstance() {
            return (CTTextBody)getTypeLoader().newInstance(CTTextBody.type, null);
        }
        
        public static CTTextBody newInstance(final XmlOptions options) {
            return (CTTextBody)getTypeLoader().newInstance(CTTextBody.type, options);
        }
        
        public static CTTextBody parse(final String xmlAsString) throws XmlException {
            return (CTTextBody)getTypeLoader().parse(xmlAsString, CTTextBody.type, null);
        }
        
        public static CTTextBody parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTextBody)getTypeLoader().parse(xmlAsString, CTTextBody.type, options);
        }
        
        public static CTTextBody parse(final File file) throws XmlException, IOException {
            return (CTTextBody)getTypeLoader().parse(file, CTTextBody.type, null);
        }
        
        public static CTTextBody parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBody)getTypeLoader().parse(file, CTTextBody.type, options);
        }
        
        public static CTTextBody parse(final URL u) throws XmlException, IOException {
            return (CTTextBody)getTypeLoader().parse(u, CTTextBody.type, null);
        }
        
        public static CTTextBody parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBody)getTypeLoader().parse(u, CTTextBody.type, options);
        }
        
        public static CTTextBody parse(final InputStream is) throws XmlException, IOException {
            return (CTTextBody)getTypeLoader().parse(is, CTTextBody.type, null);
        }
        
        public static CTTextBody parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBody)getTypeLoader().parse(is, CTTextBody.type, options);
        }
        
        public static CTTextBody parse(final Reader r) throws XmlException, IOException {
            return (CTTextBody)getTypeLoader().parse(r, CTTextBody.type, null);
        }
        
        public static CTTextBody parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTextBody)getTypeLoader().parse(r, CTTextBody.type, options);
        }
        
        public static CTTextBody parse(final XMLStreamReader sr) throws XmlException {
            return (CTTextBody)getTypeLoader().parse(sr, CTTextBody.type, null);
        }
        
        public static CTTextBody parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTextBody)getTypeLoader().parse(sr, CTTextBody.type, options);
        }
        
        public static CTTextBody parse(final Node node) throws XmlException {
            return (CTTextBody)getTypeLoader().parse(node, CTTextBody.type, null);
        }
        
        public static CTTextBody parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTextBody)getTypeLoader().parse(node, CTTextBody.type, options);
        }
        
        private Factory() {
        }
    }
}
