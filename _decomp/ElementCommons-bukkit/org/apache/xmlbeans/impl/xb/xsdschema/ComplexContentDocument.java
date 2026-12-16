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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ComplexContentDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("complexcontentc57adoctype");
    
    ComplexContent getComplexContent();
    
    void setComplexContent(final ComplexContent p0);
    
    ComplexContent addNewComplexContent();
    
    public interface ComplexContent extends Annotated
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("complexcontentaa7felemtype");
        
        ComplexRestrictionType getRestriction();
        
        boolean isSetRestriction();
        
        void setRestriction(final ComplexRestrictionType p0);
        
        ComplexRestrictionType addNewRestriction();
        
        void unsetRestriction();
        
        ExtensionType getExtension();
        
        boolean isSetExtension();
        
        void setExtension(final ExtensionType p0);
        
        ExtensionType addNewExtension();
        
        void unsetExtension();
        
        boolean getMixed();
        
        XmlBoolean xgetMixed();
        
        boolean isSetMixed();
        
        void setMixed(final boolean p0);
        
        void xsetMixed(final XmlBoolean p0);
        
        void unsetMixed();
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static ComplexContent newInstance() {
                return (ComplexContent)getTypeLoader().newInstance(ComplexContent.type, null);
            }
            
            public static ComplexContent newInstance(final XmlOptions options) {
                return (ComplexContent)getTypeLoader().newInstance(ComplexContent.type, options);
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
        
        public static ComplexContentDocument newInstance() {
            return (ComplexContentDocument)getTypeLoader().newInstance(ComplexContentDocument.type, null);
        }
        
        public static ComplexContentDocument newInstance(final XmlOptions options) {
            return (ComplexContentDocument)getTypeLoader().newInstance(ComplexContentDocument.type, options);
        }
        
        public static ComplexContentDocument parse(final String xmlAsString) throws XmlException {
            return (ComplexContentDocument)getTypeLoader().parse(xmlAsString, ComplexContentDocument.type, null);
        }
        
        public static ComplexContentDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ComplexContentDocument)getTypeLoader().parse(xmlAsString, ComplexContentDocument.type, options);
        }
        
        public static ComplexContentDocument parse(final File file) throws XmlException, IOException {
            return (ComplexContentDocument)getTypeLoader().parse(file, ComplexContentDocument.type, null);
        }
        
        public static ComplexContentDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ComplexContentDocument)getTypeLoader().parse(file, ComplexContentDocument.type, options);
        }
        
        public static ComplexContentDocument parse(final URL u) throws XmlException, IOException {
            return (ComplexContentDocument)getTypeLoader().parse(u, ComplexContentDocument.type, null);
        }
        
        public static ComplexContentDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ComplexContentDocument)getTypeLoader().parse(u, ComplexContentDocument.type, options);
        }
        
        public static ComplexContentDocument parse(final InputStream is) throws XmlException, IOException {
            return (ComplexContentDocument)getTypeLoader().parse(is, ComplexContentDocument.type, null);
        }
        
        public static ComplexContentDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ComplexContentDocument)getTypeLoader().parse(is, ComplexContentDocument.type, options);
        }
        
        public static ComplexContentDocument parse(final Reader r) throws XmlException, IOException {
            return (ComplexContentDocument)getTypeLoader().parse(r, ComplexContentDocument.type, null);
        }
        
        public static ComplexContentDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ComplexContentDocument)getTypeLoader().parse(r, ComplexContentDocument.type, options);
        }
        
        public static ComplexContentDocument parse(final XMLStreamReader sr) throws XmlException {
            return (ComplexContentDocument)getTypeLoader().parse(sr, ComplexContentDocument.type, null);
        }
        
        public static ComplexContentDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ComplexContentDocument)getTypeLoader().parse(sr, ComplexContentDocument.type, options);
        }
        
        public static ComplexContentDocument parse(final Node node) throws XmlException {
            return (ComplexContentDocument)getTypeLoader().parse(node, ComplexContentDocument.type, null);
        }
        
        public static ComplexContentDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (ComplexContentDocument)getTypeLoader().parse(node, ComplexContentDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
