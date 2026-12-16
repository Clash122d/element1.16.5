// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.xpackage.x2006.digitalSignature;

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

public interface RelationshipReferenceDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("relationshipreference8903doctype");
    
    CTRelationshipReference getRelationshipReference();
    
    void setRelationshipReference(final CTRelationshipReference p0);
    
    CTRelationshipReference addNewRelationshipReference();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static RelationshipReferenceDocument newInstance() {
            return (RelationshipReferenceDocument)getTypeLoader().newInstance(RelationshipReferenceDocument.type, null);
        }
        
        public static RelationshipReferenceDocument newInstance(final XmlOptions options) {
            return (RelationshipReferenceDocument)getTypeLoader().newInstance(RelationshipReferenceDocument.type, options);
        }
        
        public static RelationshipReferenceDocument parse(final String xmlAsString) throws XmlException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(xmlAsString, RelationshipReferenceDocument.type, null);
        }
        
        public static RelationshipReferenceDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(xmlAsString, RelationshipReferenceDocument.type, options);
        }
        
        public static RelationshipReferenceDocument parse(final File file) throws XmlException, IOException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(file, RelationshipReferenceDocument.type, null);
        }
        
        public static RelationshipReferenceDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(file, RelationshipReferenceDocument.type, options);
        }
        
        public static RelationshipReferenceDocument parse(final URL u) throws XmlException, IOException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(u, RelationshipReferenceDocument.type, null);
        }
        
        public static RelationshipReferenceDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(u, RelationshipReferenceDocument.type, options);
        }
        
        public static RelationshipReferenceDocument parse(final InputStream is) throws XmlException, IOException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(is, RelationshipReferenceDocument.type, null);
        }
        
        public static RelationshipReferenceDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(is, RelationshipReferenceDocument.type, options);
        }
        
        public static RelationshipReferenceDocument parse(final Reader r) throws XmlException, IOException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(r, RelationshipReferenceDocument.type, null);
        }
        
        public static RelationshipReferenceDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(r, RelationshipReferenceDocument.type, options);
        }
        
        public static RelationshipReferenceDocument parse(final XMLStreamReader sr) throws XmlException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(sr, RelationshipReferenceDocument.type, null);
        }
        
        public static RelationshipReferenceDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(sr, RelationshipReferenceDocument.type, options);
        }
        
        public static RelationshipReferenceDocument parse(final Node node) throws XmlException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(node, RelationshipReferenceDocument.type, null);
        }
        
        public static RelationshipReferenceDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (RelationshipReferenceDocument)getTypeLoader().parse(node, RelationshipReferenceDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
