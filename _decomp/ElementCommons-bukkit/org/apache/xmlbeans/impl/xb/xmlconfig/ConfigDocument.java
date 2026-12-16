// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xmlconfig;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLCONFIG.TypeSystemHolder;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface ConfigDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("config4185doctype");
    
    Config getConfig();
    
    void setConfig(final Config p0);
    
    Config addNewConfig();
    
    public interface Config extends XmlObject
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("configf467elemtype");
        
        List<Nsconfig> getNamespaceList();
        
        Nsconfig[] getNamespaceArray();
        
        Nsconfig getNamespaceArray(final int p0);
        
        int sizeOfNamespaceArray();
        
        void setNamespaceArray(final Nsconfig[] p0);
        
        void setNamespaceArray(final int p0, final Nsconfig p1);
        
        Nsconfig insertNewNamespace(final int p0);
        
        Nsconfig addNewNamespace();
        
        void removeNamespace(final int p0);
        
        List<Qnameconfig> getQnameList();
        
        Qnameconfig[] getQnameArray();
        
        Qnameconfig getQnameArray(final int p0);
        
        int sizeOfQnameArray();
        
        void setQnameArray(final Qnameconfig[] p0);
        
        void setQnameArray(final int p0, final Qnameconfig p1);
        
        Qnameconfig insertNewQname(final int p0);
        
        Qnameconfig addNewQname();
        
        void removeQname(final int p0);
        
        List<Extensionconfig> getExtensionList();
        
        Extensionconfig[] getExtensionArray();
        
        Extensionconfig getExtensionArray(final int p0);
        
        int sizeOfExtensionArray();
        
        void setExtensionArray(final Extensionconfig[] p0);
        
        void setExtensionArray(final int p0, final Extensionconfig p1);
        
        Extensionconfig insertNewExtension(final int p0);
        
        Extensionconfig addNewExtension();
        
        void removeExtension(final int p0);
        
        List<Usertypeconfig> getUsertypeList();
        
        Usertypeconfig[] getUsertypeArray();
        
        Usertypeconfig getUsertypeArray(final int p0);
        
        int sizeOfUsertypeArray();
        
        void setUsertypeArray(final Usertypeconfig[] p0);
        
        void setUsertypeArray(final int p0, final Usertypeconfig p1);
        
        Usertypeconfig insertNewUsertype(final int p0);
        
        Usertypeconfig addNewUsertype();
        
        void removeUsertype(final int p0);
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Config newInstance() {
                return (Config)getTypeLoader().newInstance(Config.type, null);
            }
            
            public static Config newInstance(final XmlOptions options) {
                return (Config)getTypeLoader().newInstance(Config.type, options);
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
        
        public static ConfigDocument newInstance() {
            return (ConfigDocument)getTypeLoader().newInstance(ConfigDocument.type, null);
        }
        
        public static ConfigDocument newInstance(final XmlOptions options) {
            return (ConfigDocument)getTypeLoader().newInstance(ConfigDocument.type, options);
        }
        
        public static ConfigDocument parse(final String xmlAsString) throws XmlException {
            return (ConfigDocument)getTypeLoader().parse(xmlAsString, ConfigDocument.type, null);
        }
        
        public static ConfigDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ConfigDocument)getTypeLoader().parse(xmlAsString, ConfigDocument.type, options);
        }
        
        public static ConfigDocument parse(final File file) throws XmlException, IOException {
            return (ConfigDocument)getTypeLoader().parse(file, ConfigDocument.type, null);
        }
        
        public static ConfigDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ConfigDocument)getTypeLoader().parse(file, ConfigDocument.type, options);
        }
        
        public static ConfigDocument parse(final URL u) throws XmlException, IOException {
            return (ConfigDocument)getTypeLoader().parse(u, ConfigDocument.type, null);
        }
        
        public static ConfigDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ConfigDocument)getTypeLoader().parse(u, ConfigDocument.type, options);
        }
        
        public static ConfigDocument parse(final InputStream is) throws XmlException, IOException {
            return (ConfigDocument)getTypeLoader().parse(is, ConfigDocument.type, null);
        }
        
        public static ConfigDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ConfigDocument)getTypeLoader().parse(is, ConfigDocument.type, options);
        }
        
        public static ConfigDocument parse(final Reader r) throws XmlException, IOException {
            return (ConfigDocument)getTypeLoader().parse(r, ConfigDocument.type, null);
        }
        
        public static ConfigDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ConfigDocument)getTypeLoader().parse(r, ConfigDocument.type, options);
        }
        
        public static ConfigDocument parse(final XMLStreamReader sr) throws XmlException {
            return (ConfigDocument)getTypeLoader().parse(sr, ConfigDocument.type, null);
        }
        
        public static ConfigDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ConfigDocument)getTypeLoader().parse(sr, ConfigDocument.type, options);
        }
        
        public static ConfigDocument parse(final Node node) throws XmlException {
            return (ConfigDocument)getTypeLoader().parse(node, ConfigDocument.type, null);
        }
        
        public static ConfigDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (ConfigDocument)getTypeLoader().parse(node, ConfigDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
