// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.substwsdl;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLTOOLS.TypeSystemHolder;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface DefinitionsDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("definitionsc7f1doctype");
    
    Definitions getDefinitions();
    
    void setDefinitions(final Definitions p0);
    
    Definitions addNewDefinitions();
    
    public interface Definitions extends XmlObject
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("definitions05ddelemtype");
        
        List<TImport> getImportList();
        
        TImport[] getImportArray();
        
        TImport getImportArray(final int p0);
        
        int sizeOfImportArray();
        
        void setImportArray(final TImport[] p0);
        
        void setImportArray(final int p0, final TImport p1);
        
        TImport insertNewImport(final int p0);
        
        TImport addNewImport();
        
        void removeImport(final int p0);
        
        List<XmlObject> getTypesList();
        
        XmlObject[] getTypesArray();
        
        XmlObject getTypesArray(final int p0);
        
        int sizeOfTypesArray();
        
        void setTypesArray(final XmlObject[] p0);
        
        void setTypesArray(final int p0, final XmlObject p1);
        
        XmlObject insertNewTypes(final int p0);
        
        XmlObject addNewTypes();
        
        void removeTypes(final int p0);
        
        List<XmlObject> getMessageList();
        
        XmlObject[] getMessageArray();
        
        XmlObject getMessageArray(final int p0);
        
        int sizeOfMessageArray();
        
        void setMessageArray(final XmlObject[] p0);
        
        void setMessageArray(final int p0, final XmlObject p1);
        
        XmlObject insertNewMessage(final int p0);
        
        XmlObject addNewMessage();
        
        void removeMessage(final int p0);
        
        List<XmlObject> getBindingList();
        
        XmlObject[] getBindingArray();
        
        XmlObject getBindingArray(final int p0);
        
        int sizeOfBindingArray();
        
        void setBindingArray(final XmlObject[] p0);
        
        void setBindingArray(final int p0, final XmlObject p1);
        
        XmlObject insertNewBinding(final int p0);
        
        XmlObject addNewBinding();
        
        void removeBinding(final int p0);
        
        List<XmlObject> getPortTypeList();
        
        XmlObject[] getPortTypeArray();
        
        XmlObject getPortTypeArray(final int p0);
        
        int sizeOfPortTypeArray();
        
        void setPortTypeArray(final XmlObject[] p0);
        
        void setPortTypeArray(final int p0, final XmlObject p1);
        
        XmlObject insertNewPortType(final int p0);
        
        XmlObject addNewPortType();
        
        void removePortType(final int p0);
        
        List<XmlObject> getServiceList();
        
        XmlObject[] getServiceArray();
        
        XmlObject getServiceArray(final int p0);
        
        int sizeOfServiceArray();
        
        void setServiceArray(final XmlObject[] p0);
        
        void setServiceArray(final int p0, final XmlObject p1);
        
        XmlObject insertNewService(final int p0);
        
        XmlObject addNewService();
        
        void removeService(final int p0);
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Definitions newInstance() {
                return (Definitions)getTypeLoader().newInstance(Definitions.type, null);
            }
            
            public static Definitions newInstance(final XmlOptions options) {
                return (Definitions)getTypeLoader().newInstance(Definitions.type, options);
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
        
        public static DefinitionsDocument newInstance() {
            return (DefinitionsDocument)getTypeLoader().newInstance(DefinitionsDocument.type, null);
        }
        
        public static DefinitionsDocument newInstance(final XmlOptions options) {
            return (DefinitionsDocument)getTypeLoader().newInstance(DefinitionsDocument.type, options);
        }
        
        public static DefinitionsDocument parse(final String xmlAsString) throws XmlException {
            return (DefinitionsDocument)getTypeLoader().parse(xmlAsString, DefinitionsDocument.type, null);
        }
        
        public static DefinitionsDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (DefinitionsDocument)getTypeLoader().parse(xmlAsString, DefinitionsDocument.type, options);
        }
        
        public static DefinitionsDocument parse(final File file) throws XmlException, IOException {
            return (DefinitionsDocument)getTypeLoader().parse(file, DefinitionsDocument.type, null);
        }
        
        public static DefinitionsDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (DefinitionsDocument)getTypeLoader().parse(file, DefinitionsDocument.type, options);
        }
        
        public static DefinitionsDocument parse(final URL u) throws XmlException, IOException {
            return (DefinitionsDocument)getTypeLoader().parse(u, DefinitionsDocument.type, null);
        }
        
        public static DefinitionsDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (DefinitionsDocument)getTypeLoader().parse(u, DefinitionsDocument.type, options);
        }
        
        public static DefinitionsDocument parse(final InputStream is) throws XmlException, IOException {
            return (DefinitionsDocument)getTypeLoader().parse(is, DefinitionsDocument.type, null);
        }
        
        public static DefinitionsDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (DefinitionsDocument)getTypeLoader().parse(is, DefinitionsDocument.type, options);
        }
        
        public static DefinitionsDocument parse(final Reader r) throws XmlException, IOException {
            return (DefinitionsDocument)getTypeLoader().parse(r, DefinitionsDocument.type, null);
        }
        
        public static DefinitionsDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (DefinitionsDocument)getTypeLoader().parse(r, DefinitionsDocument.type, options);
        }
        
        public static DefinitionsDocument parse(final XMLStreamReader sr) throws XmlException {
            return (DefinitionsDocument)getTypeLoader().parse(sr, DefinitionsDocument.type, null);
        }
        
        public static DefinitionsDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (DefinitionsDocument)getTypeLoader().parse(sr, DefinitionsDocument.type, options);
        }
        
        public static DefinitionsDocument parse(final Node node) throws XmlException {
            return (DefinitionsDocument)getTypeLoader().parse(node, DefinitionsDocument.type, null);
        }
        
        public static DefinitionsDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (DefinitionsDocument)getTypeLoader().parse(node, DefinitionsDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
