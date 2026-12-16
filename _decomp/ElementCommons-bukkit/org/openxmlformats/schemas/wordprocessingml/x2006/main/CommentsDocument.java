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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CommentsDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("comments3da0doctype");
    
    CTComments getComments();
    
    void setComments(final CTComments p0);
    
    CTComments addNewComments();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CommentsDocument newInstance() {
            return (CommentsDocument)getTypeLoader().newInstance(CommentsDocument.type, null);
        }
        
        public static CommentsDocument newInstance(final XmlOptions options) {
            return (CommentsDocument)getTypeLoader().newInstance(CommentsDocument.type, options);
        }
        
        public static CommentsDocument parse(final String xmlAsString) throws XmlException {
            return (CommentsDocument)getTypeLoader().parse(xmlAsString, CommentsDocument.type, null);
        }
        
        public static CommentsDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CommentsDocument)getTypeLoader().parse(xmlAsString, CommentsDocument.type, options);
        }
        
        public static CommentsDocument parse(final File file) throws XmlException, IOException {
            return (CommentsDocument)getTypeLoader().parse(file, CommentsDocument.type, null);
        }
        
        public static CommentsDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CommentsDocument)getTypeLoader().parse(file, CommentsDocument.type, options);
        }
        
        public static CommentsDocument parse(final URL u) throws XmlException, IOException {
            return (CommentsDocument)getTypeLoader().parse(u, CommentsDocument.type, null);
        }
        
        public static CommentsDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CommentsDocument)getTypeLoader().parse(u, CommentsDocument.type, options);
        }
        
        public static CommentsDocument parse(final InputStream is) throws XmlException, IOException {
            return (CommentsDocument)getTypeLoader().parse(is, CommentsDocument.type, null);
        }
        
        public static CommentsDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CommentsDocument)getTypeLoader().parse(is, CommentsDocument.type, options);
        }
        
        public static CommentsDocument parse(final Reader r) throws XmlException, IOException {
            return (CommentsDocument)getTypeLoader().parse(r, CommentsDocument.type, null);
        }
        
        public static CommentsDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CommentsDocument)getTypeLoader().parse(r, CommentsDocument.type, options);
        }
        
        public static CommentsDocument parse(final XMLStreamReader sr) throws XmlException {
            return (CommentsDocument)getTypeLoader().parse(sr, CommentsDocument.type, null);
        }
        
        public static CommentsDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CommentsDocument)getTypeLoader().parse(sr, CommentsDocument.type, options);
        }
        
        public static CommentsDocument parse(final Node node) throws XmlException {
            return (CommentsDocument)getTypeLoader().parse(node, CommentsDocument.type, null);
        }
        
        public static CommentsDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (CommentsDocument)getTypeLoader().parse(node, CommentsDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
