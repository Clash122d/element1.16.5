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

public interface WorksheetDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("worksheetf539doctype");
    
    CTWorksheet getWorksheet();
    
    void setWorksheet(final CTWorksheet p0);
    
    CTWorksheet addNewWorksheet();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static WorksheetDocument newInstance() {
            return (WorksheetDocument)getTypeLoader().newInstance(WorksheetDocument.type, null);
        }
        
        public static WorksheetDocument newInstance(final XmlOptions options) {
            return (WorksheetDocument)getTypeLoader().newInstance(WorksheetDocument.type, options);
        }
        
        public static WorksheetDocument parse(final String xmlAsString) throws XmlException {
            return (WorksheetDocument)getTypeLoader().parse(xmlAsString, WorksheetDocument.type, null);
        }
        
        public static WorksheetDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (WorksheetDocument)getTypeLoader().parse(xmlAsString, WorksheetDocument.type, options);
        }
        
        public static WorksheetDocument parse(final File file) throws XmlException, IOException {
            return (WorksheetDocument)getTypeLoader().parse(file, WorksheetDocument.type, null);
        }
        
        public static WorksheetDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (WorksheetDocument)getTypeLoader().parse(file, WorksheetDocument.type, options);
        }
        
        public static WorksheetDocument parse(final URL u) throws XmlException, IOException {
            return (WorksheetDocument)getTypeLoader().parse(u, WorksheetDocument.type, null);
        }
        
        public static WorksheetDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (WorksheetDocument)getTypeLoader().parse(u, WorksheetDocument.type, options);
        }
        
        public static WorksheetDocument parse(final InputStream is) throws XmlException, IOException {
            return (WorksheetDocument)getTypeLoader().parse(is, WorksheetDocument.type, null);
        }
        
        public static WorksheetDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (WorksheetDocument)getTypeLoader().parse(is, WorksheetDocument.type, options);
        }
        
        public static WorksheetDocument parse(final Reader r) throws XmlException, IOException {
            return (WorksheetDocument)getTypeLoader().parse(r, WorksheetDocument.type, null);
        }
        
        public static WorksheetDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (WorksheetDocument)getTypeLoader().parse(r, WorksheetDocument.type, options);
        }
        
        public static WorksheetDocument parse(final XMLStreamReader sr) throws XmlException {
            return (WorksheetDocument)getTypeLoader().parse(sr, WorksheetDocument.type, null);
        }
        
        public static WorksheetDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (WorksheetDocument)getTypeLoader().parse(sr, WorksheetDocument.type, options);
        }
        
        public static WorksheetDocument parse(final Node node) throws XmlException {
            return (WorksheetDocument)getTypeLoader().parse(node, WorksheetDocument.type, null);
        }
        
        public static WorksheetDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (WorksheetDocument)getTypeLoader().parse(node, WorksheetDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
