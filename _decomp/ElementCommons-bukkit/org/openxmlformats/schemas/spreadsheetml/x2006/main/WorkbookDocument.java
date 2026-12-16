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

public interface WorkbookDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("workbookec17doctype");
    
    CTWorkbook getWorkbook();
    
    void setWorkbook(final CTWorkbook p0);
    
    CTWorkbook addNewWorkbook();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static WorkbookDocument newInstance() {
            return (WorkbookDocument)getTypeLoader().newInstance(WorkbookDocument.type, null);
        }
        
        public static WorkbookDocument newInstance(final XmlOptions options) {
            return (WorkbookDocument)getTypeLoader().newInstance(WorkbookDocument.type, options);
        }
        
        public static WorkbookDocument parse(final String xmlAsString) throws XmlException {
            return (WorkbookDocument)getTypeLoader().parse(xmlAsString, WorkbookDocument.type, null);
        }
        
        public static WorkbookDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (WorkbookDocument)getTypeLoader().parse(xmlAsString, WorkbookDocument.type, options);
        }
        
        public static WorkbookDocument parse(final File file) throws XmlException, IOException {
            return (WorkbookDocument)getTypeLoader().parse(file, WorkbookDocument.type, null);
        }
        
        public static WorkbookDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (WorkbookDocument)getTypeLoader().parse(file, WorkbookDocument.type, options);
        }
        
        public static WorkbookDocument parse(final URL u) throws XmlException, IOException {
            return (WorkbookDocument)getTypeLoader().parse(u, WorkbookDocument.type, null);
        }
        
        public static WorkbookDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (WorkbookDocument)getTypeLoader().parse(u, WorkbookDocument.type, options);
        }
        
        public static WorkbookDocument parse(final InputStream is) throws XmlException, IOException {
            return (WorkbookDocument)getTypeLoader().parse(is, WorkbookDocument.type, null);
        }
        
        public static WorkbookDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (WorkbookDocument)getTypeLoader().parse(is, WorkbookDocument.type, options);
        }
        
        public static WorkbookDocument parse(final Reader r) throws XmlException, IOException {
            return (WorkbookDocument)getTypeLoader().parse(r, WorkbookDocument.type, null);
        }
        
        public static WorkbookDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (WorkbookDocument)getTypeLoader().parse(r, WorkbookDocument.type, options);
        }
        
        public static WorkbookDocument parse(final XMLStreamReader sr) throws XmlException {
            return (WorkbookDocument)getTypeLoader().parse(sr, WorkbookDocument.type, null);
        }
        
        public static WorkbookDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (WorkbookDocument)getTypeLoader().parse(sr, WorkbookDocument.type, options);
        }
        
        public static WorkbookDocument parse(final Node node) throws XmlException {
            return (WorkbookDocument)getTypeLoader().parse(node, WorkbookDocument.type, null);
        }
        
        public static WorkbookDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (WorkbookDocument)getTypeLoader().parse(node, WorkbookDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
