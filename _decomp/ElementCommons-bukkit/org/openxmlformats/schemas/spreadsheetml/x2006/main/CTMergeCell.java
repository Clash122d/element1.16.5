// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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

public interface CTMergeCell extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctmergecelle8d9type");
    
    String getRef();
    
    STRef xgetRef();
    
    void setRef(final String p0);
    
    void xsetRef(final STRef p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTMergeCell newInstance() {
            return (CTMergeCell)getTypeLoader().newInstance(CTMergeCell.type, null);
        }
        
        public static CTMergeCell newInstance(final XmlOptions options) {
            return (CTMergeCell)getTypeLoader().newInstance(CTMergeCell.type, options);
        }
        
        public static CTMergeCell parse(final String xmlAsString) throws XmlException {
            return (CTMergeCell)getTypeLoader().parse(xmlAsString, CTMergeCell.type, null);
        }
        
        public static CTMergeCell parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTMergeCell)getTypeLoader().parse(xmlAsString, CTMergeCell.type, options);
        }
        
        public static CTMergeCell parse(final File file) throws XmlException, IOException {
            return (CTMergeCell)getTypeLoader().parse(file, CTMergeCell.type, null);
        }
        
        public static CTMergeCell parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTMergeCell)getTypeLoader().parse(file, CTMergeCell.type, options);
        }
        
        public static CTMergeCell parse(final URL u) throws XmlException, IOException {
            return (CTMergeCell)getTypeLoader().parse(u, CTMergeCell.type, null);
        }
        
        public static CTMergeCell parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTMergeCell)getTypeLoader().parse(u, CTMergeCell.type, options);
        }
        
        public static CTMergeCell parse(final InputStream is) throws XmlException, IOException {
            return (CTMergeCell)getTypeLoader().parse(is, CTMergeCell.type, null);
        }
        
        public static CTMergeCell parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTMergeCell)getTypeLoader().parse(is, CTMergeCell.type, options);
        }
        
        public static CTMergeCell parse(final Reader r) throws XmlException, IOException {
            return (CTMergeCell)getTypeLoader().parse(r, CTMergeCell.type, null);
        }
        
        public static CTMergeCell parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTMergeCell)getTypeLoader().parse(r, CTMergeCell.type, options);
        }
        
        public static CTMergeCell parse(final XMLStreamReader sr) throws XmlException {
            return (CTMergeCell)getTypeLoader().parse(sr, CTMergeCell.type, null);
        }
        
        public static CTMergeCell parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTMergeCell)getTypeLoader().parse(sr, CTMergeCell.type, options);
        }
        
        public static CTMergeCell parse(final Node node) throws XmlException {
            return (CTMergeCell)getTypeLoader().parse(node, CTMergeCell.type, null);
        }
        
        public static CTMergeCell parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTMergeCell)getTypeLoader().parse(node, CTMergeCell.type, options);
        }
        
        private Factory() {
        }
    }
}
