// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.ltgfmt;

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
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.XmlID;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface TestCase extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("testcase939btype");
    
    String getDescription();
    
    XmlString xgetDescription();
    
    boolean isSetDescription();
    
    void setDescription(final String p0);
    
    void xsetDescription(final XmlString p0);
    
    void unsetDescription();
    
    Files getFiles();
    
    void setFiles(final Files p0);
    
    Files addNewFiles();
    
    String getId();
    
    XmlID xgetId();
    
    boolean isSetId();
    
    void setId(final String p0);
    
    void xsetId(final XmlID p0);
    
    void unsetId();
    
    String getOrigin();
    
    XmlToken xgetOrigin();
    
    boolean isSetOrigin();
    
    void setOrigin(final String p0);
    
    void xsetOrigin(final XmlToken p0);
    
    void unsetOrigin();
    
    boolean getModified();
    
    XmlBoolean xgetModified();
    
    boolean isSetModified();
    
    void setModified(final boolean p0);
    
    void xsetModified(final XmlBoolean p0);
    
    void unsetModified();
    
    public interface Files extends XmlObject
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("files7c3eelemtype");
        
        List<FileDesc> getFileList();
        
        FileDesc[] getFileArray();
        
        FileDesc getFileArray(final int p0);
        
        int sizeOfFileArray();
        
        void setFileArray(final FileDesc[] p0);
        
        void setFileArray(final int p0, final FileDesc p1);
        
        FileDesc insertNewFile(final int p0);
        
        FileDesc addNewFile();
        
        void removeFile(final int p0);
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Files newInstance() {
                return (Files)getTypeLoader().newInstance(Files.type, null);
            }
            
            public static Files newInstance(final XmlOptions options) {
                return (Files)getTypeLoader().newInstance(Files.type, options);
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
        
        public static TestCase newInstance() {
            return (TestCase)getTypeLoader().newInstance(TestCase.type, null);
        }
        
        public static TestCase newInstance(final XmlOptions options) {
            return (TestCase)getTypeLoader().newInstance(TestCase.type, options);
        }
        
        public static TestCase parse(final String xmlAsString) throws XmlException {
            return (TestCase)getTypeLoader().parse(xmlAsString, TestCase.type, null);
        }
        
        public static TestCase parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TestCase)getTypeLoader().parse(xmlAsString, TestCase.type, options);
        }
        
        public static TestCase parse(final File file) throws XmlException, IOException {
            return (TestCase)getTypeLoader().parse(file, TestCase.type, null);
        }
        
        public static TestCase parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TestCase)getTypeLoader().parse(file, TestCase.type, options);
        }
        
        public static TestCase parse(final URL u) throws XmlException, IOException {
            return (TestCase)getTypeLoader().parse(u, TestCase.type, null);
        }
        
        public static TestCase parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TestCase)getTypeLoader().parse(u, TestCase.type, options);
        }
        
        public static TestCase parse(final InputStream is) throws XmlException, IOException {
            return (TestCase)getTypeLoader().parse(is, TestCase.type, null);
        }
        
        public static TestCase parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TestCase)getTypeLoader().parse(is, TestCase.type, options);
        }
        
        public static TestCase parse(final Reader r) throws XmlException, IOException {
            return (TestCase)getTypeLoader().parse(r, TestCase.type, null);
        }
        
        public static TestCase parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TestCase)getTypeLoader().parse(r, TestCase.type, options);
        }
        
        public static TestCase parse(final XMLStreamReader sr) throws XmlException {
            return (TestCase)getTypeLoader().parse(sr, TestCase.type, null);
        }
        
        public static TestCase parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TestCase)getTypeLoader().parse(sr, TestCase.type, options);
        }
        
        public static TestCase parse(final Node node) throws XmlException {
            return (TestCase)getTypeLoader().parse(node, TestCase.type, null);
        }
        
        public static TestCase parse(final Node node, final XmlOptions options) throws XmlException {
            return (TestCase)getTypeLoader().parse(node, TestCase.type, options);
        }
        
        private Factory() {
        }
    }
}
