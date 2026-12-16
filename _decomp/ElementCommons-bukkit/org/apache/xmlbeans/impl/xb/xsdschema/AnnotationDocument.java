// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdschema;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLSCHEMA.TypeSystemHolder;
import org.apache.xmlbeans.XmlID;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface AnnotationDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("annotationb034doctype");
    
    Annotation getAnnotation();
    
    void setAnnotation(final Annotation p0);
    
    Annotation addNewAnnotation();
    
    public interface Annotation extends OpenAttrs
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("annotation5abfelemtype");
        
        List<AppinfoDocument.Appinfo> getAppinfoList();
        
        AppinfoDocument.Appinfo[] getAppinfoArray();
        
        AppinfoDocument.Appinfo getAppinfoArray(final int p0);
        
        int sizeOfAppinfoArray();
        
        void setAppinfoArray(final AppinfoDocument.Appinfo[] p0);
        
        void setAppinfoArray(final int p0, final AppinfoDocument.Appinfo p1);
        
        AppinfoDocument.Appinfo insertNewAppinfo(final int p0);
        
        AppinfoDocument.Appinfo addNewAppinfo();
        
        void removeAppinfo(final int p0);
        
        List<DocumentationDocument.Documentation> getDocumentationList();
        
        DocumentationDocument.Documentation[] getDocumentationArray();
        
        DocumentationDocument.Documentation getDocumentationArray(final int p0);
        
        int sizeOfDocumentationArray();
        
        void setDocumentationArray(final DocumentationDocument.Documentation[] p0);
        
        void setDocumentationArray(final int p0, final DocumentationDocument.Documentation p1);
        
        DocumentationDocument.Documentation insertNewDocumentation(final int p0);
        
        DocumentationDocument.Documentation addNewDocumentation();
        
        void removeDocumentation(final int p0);
        
        String getId();
        
        XmlID xgetId();
        
        boolean isSetId();
        
        void setId(final String p0);
        
        void xsetId(final XmlID p0);
        
        void unsetId();
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Annotation newInstance() {
                return (Annotation)getTypeLoader().newInstance(Annotation.type, null);
            }
            
            public static Annotation newInstance(final XmlOptions options) {
                return (Annotation)getTypeLoader().newInstance(Annotation.type, options);
            }
            
            private Factory() {
            }
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static AnnotationDocument newInstance() {
            return (AnnotationDocument)getTypeLoader().newInstance(AnnotationDocument.type, null);
        }
        
        public static AnnotationDocument newInstance(final XmlOptions options) {
            return (AnnotationDocument)getTypeLoader().newInstance(AnnotationDocument.type, options);
        }
        
        public static AnnotationDocument parse(final String xmlAsString) throws XmlException {
            return (AnnotationDocument)getTypeLoader().parse(xmlAsString, AnnotationDocument.type, null);
        }
        
        public static AnnotationDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (AnnotationDocument)getTypeLoader().parse(xmlAsString, AnnotationDocument.type, options);
        }
        
        public static AnnotationDocument parse(final File file) throws XmlException, IOException {
            return (AnnotationDocument)getTypeLoader().parse(file, AnnotationDocument.type, null);
        }
        
        public static AnnotationDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (AnnotationDocument)getTypeLoader().parse(file, AnnotationDocument.type, options);
        }
        
        public static AnnotationDocument parse(final URL u) throws XmlException, IOException {
            return (AnnotationDocument)getTypeLoader().parse(u, AnnotationDocument.type, null);
        }
        
        public static AnnotationDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (AnnotationDocument)getTypeLoader().parse(u, AnnotationDocument.type, options);
        }
        
        public static AnnotationDocument parse(final InputStream is) throws XmlException, IOException {
            return (AnnotationDocument)getTypeLoader().parse(is, AnnotationDocument.type, null);
        }
        
        public static AnnotationDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (AnnotationDocument)getTypeLoader().parse(is, AnnotationDocument.type, options);
        }
        
        public static AnnotationDocument parse(final Reader r) throws XmlException, IOException {
            return (AnnotationDocument)getTypeLoader().parse(r, AnnotationDocument.type, null);
        }
        
        public static AnnotationDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (AnnotationDocument)getTypeLoader().parse(r, AnnotationDocument.type, options);
        }
        
        public static AnnotationDocument parse(final XMLStreamReader sr) throws XmlException {
            return (AnnotationDocument)getTypeLoader().parse(sr, AnnotationDocument.type, null);
        }
        
        public static AnnotationDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (AnnotationDocument)getTypeLoader().parse(sr, AnnotationDocument.type, options);
        }
        
        public static AnnotationDocument parse(final Node node) throws XmlException {
            return (AnnotationDocument)getTypeLoader().parse(node, AnnotationDocument.type, null);
        }
        
        public static AnnotationDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (AnnotationDocument)getTypeLoader().parse(node, AnnotationDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
