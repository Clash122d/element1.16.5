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
import org.apache.xmlbeans.XmlAnyURI;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface RedefineDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("redefine3f55doctype");
    
    Redefine getRedefine();
    
    void setRedefine(final Redefine p0);
    
    Redefine addNewRedefine();
    
    public interface Redefine extends OpenAttrs
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("redefine9e9felemtype");
        
        List<AnnotationDocument.Annotation> getAnnotationList();
        
        AnnotationDocument.Annotation[] getAnnotationArray();
        
        AnnotationDocument.Annotation getAnnotationArray(final int p0);
        
        int sizeOfAnnotationArray();
        
        void setAnnotationArray(final AnnotationDocument.Annotation[] p0);
        
        void setAnnotationArray(final int p0, final AnnotationDocument.Annotation p1);
        
        AnnotationDocument.Annotation insertNewAnnotation(final int p0);
        
        AnnotationDocument.Annotation addNewAnnotation();
        
        void removeAnnotation(final int p0);
        
        List<TopLevelSimpleType> getSimpleTypeList();
        
        TopLevelSimpleType[] getSimpleTypeArray();
        
        TopLevelSimpleType getSimpleTypeArray(final int p0);
        
        int sizeOfSimpleTypeArray();
        
        void setSimpleTypeArray(final TopLevelSimpleType[] p0);
        
        void setSimpleTypeArray(final int p0, final TopLevelSimpleType p1);
        
        TopLevelSimpleType insertNewSimpleType(final int p0);
        
        TopLevelSimpleType addNewSimpleType();
        
        void removeSimpleType(final int p0);
        
        List<TopLevelComplexType> getComplexTypeList();
        
        TopLevelComplexType[] getComplexTypeArray();
        
        TopLevelComplexType getComplexTypeArray(final int p0);
        
        int sizeOfComplexTypeArray();
        
        void setComplexTypeArray(final TopLevelComplexType[] p0);
        
        void setComplexTypeArray(final int p0, final TopLevelComplexType p1);
        
        TopLevelComplexType insertNewComplexType(final int p0);
        
        TopLevelComplexType addNewComplexType();
        
        void removeComplexType(final int p0);
        
        List<NamedGroup> getGroupList();
        
        NamedGroup[] getGroupArray();
        
        NamedGroup getGroupArray(final int p0);
        
        int sizeOfGroupArray();
        
        void setGroupArray(final NamedGroup[] p0);
        
        void setGroupArray(final int p0, final NamedGroup p1);
        
        NamedGroup insertNewGroup(final int p0);
        
        NamedGroup addNewGroup();
        
        void removeGroup(final int p0);
        
        List<NamedAttributeGroup> getAttributeGroupList();
        
        NamedAttributeGroup[] getAttributeGroupArray();
        
        NamedAttributeGroup getAttributeGroupArray(final int p0);
        
        int sizeOfAttributeGroupArray();
        
        void setAttributeGroupArray(final NamedAttributeGroup[] p0);
        
        void setAttributeGroupArray(final int p0, final NamedAttributeGroup p1);
        
        NamedAttributeGroup insertNewAttributeGroup(final int p0);
        
        NamedAttributeGroup addNewAttributeGroup();
        
        void removeAttributeGroup(final int p0);
        
        String getSchemaLocation();
        
        XmlAnyURI xgetSchemaLocation();
        
        void setSchemaLocation(final String p0);
        
        void xsetSchemaLocation(final XmlAnyURI p0);
        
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
            
            public static Redefine newInstance() {
                return (Redefine)getTypeLoader().newInstance(Redefine.type, null);
            }
            
            public static Redefine newInstance(final XmlOptions options) {
                return (Redefine)getTypeLoader().newInstance(Redefine.type, options);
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
        
        public static RedefineDocument newInstance() {
            return (RedefineDocument)getTypeLoader().newInstance(RedefineDocument.type, null);
        }
        
        public static RedefineDocument newInstance(final XmlOptions options) {
            return (RedefineDocument)getTypeLoader().newInstance(RedefineDocument.type, options);
        }
        
        public static RedefineDocument parse(final String xmlAsString) throws XmlException {
            return (RedefineDocument)getTypeLoader().parse(xmlAsString, RedefineDocument.type, null);
        }
        
        public static RedefineDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (RedefineDocument)getTypeLoader().parse(xmlAsString, RedefineDocument.type, options);
        }
        
        public static RedefineDocument parse(final File file) throws XmlException, IOException {
            return (RedefineDocument)getTypeLoader().parse(file, RedefineDocument.type, null);
        }
        
        public static RedefineDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (RedefineDocument)getTypeLoader().parse(file, RedefineDocument.type, options);
        }
        
        public static RedefineDocument parse(final URL u) throws XmlException, IOException {
            return (RedefineDocument)getTypeLoader().parse(u, RedefineDocument.type, null);
        }
        
        public static RedefineDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (RedefineDocument)getTypeLoader().parse(u, RedefineDocument.type, options);
        }
        
        public static RedefineDocument parse(final InputStream is) throws XmlException, IOException {
            return (RedefineDocument)getTypeLoader().parse(is, RedefineDocument.type, null);
        }
        
        public static RedefineDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (RedefineDocument)getTypeLoader().parse(is, RedefineDocument.type, options);
        }
        
        public static RedefineDocument parse(final Reader r) throws XmlException, IOException {
            return (RedefineDocument)getTypeLoader().parse(r, RedefineDocument.type, null);
        }
        
        public static RedefineDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (RedefineDocument)getTypeLoader().parse(r, RedefineDocument.type, options);
        }
        
        public static RedefineDocument parse(final XMLStreamReader sr) throws XmlException {
            return (RedefineDocument)getTypeLoader().parse(sr, RedefineDocument.type, null);
        }
        
        public static RedefineDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (RedefineDocument)getTypeLoader().parse(sr, RedefineDocument.type, options);
        }
        
        public static RedefineDocument parse(final Node node) throws XmlException {
            return (RedefineDocument)getTypeLoader().parse(node, RedefineDocument.type, null);
        }
        
        public static RedefineDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (RedefineDocument)getTypeLoader().parse(node, RedefineDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
