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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface TestsDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("tests5621doctype");
    
    Tests getTests();
    
    void setTests(final Tests p0);
    
    Tests addNewTests();
    
    public interface Tests extends XmlObject
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("tests9d6eelemtype");
        
        List<TestCase> getTestList();
        
        TestCase[] getTestArray();
        
        TestCase getTestArray(final int p0);
        
        int sizeOfTestArray();
        
        void setTestArray(final TestCase[] p0);
        
        void setTestArray(final int p0, final TestCase p1);
        
        TestCase insertNewTest(final int p0);
        
        TestCase addNewTest();
        
        void removeTest(final int p0);
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Tests newInstance() {
                return (Tests)getTypeLoader().newInstance(Tests.type, null);
            }
            
            public static Tests newInstance(final XmlOptions options) {
                return (Tests)getTypeLoader().newInstance(Tests.type, options);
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
        
        public static TestsDocument newInstance() {
            return (TestsDocument)getTypeLoader().newInstance(TestsDocument.type, null);
        }
        
        public static TestsDocument newInstance(final XmlOptions options) {
            return (TestsDocument)getTypeLoader().newInstance(TestsDocument.type, options);
        }
        
        public static TestsDocument parse(final String xmlAsString) throws XmlException {
            return (TestsDocument)getTypeLoader().parse(xmlAsString, TestsDocument.type, null);
        }
        
        public static TestsDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (TestsDocument)getTypeLoader().parse(xmlAsString, TestsDocument.type, options);
        }
        
        public static TestsDocument parse(final File file) throws XmlException, IOException {
            return (TestsDocument)getTypeLoader().parse(file, TestsDocument.type, null);
        }
        
        public static TestsDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (TestsDocument)getTypeLoader().parse(file, TestsDocument.type, options);
        }
        
        public static TestsDocument parse(final URL u) throws XmlException, IOException {
            return (TestsDocument)getTypeLoader().parse(u, TestsDocument.type, null);
        }
        
        public static TestsDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (TestsDocument)getTypeLoader().parse(u, TestsDocument.type, options);
        }
        
        public static TestsDocument parse(final InputStream is) throws XmlException, IOException {
            return (TestsDocument)getTypeLoader().parse(is, TestsDocument.type, null);
        }
        
        public static TestsDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (TestsDocument)getTypeLoader().parse(is, TestsDocument.type, options);
        }
        
        public static TestsDocument parse(final Reader r) throws XmlException, IOException {
            return (TestsDocument)getTypeLoader().parse(r, TestsDocument.type, null);
        }
        
        public static TestsDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (TestsDocument)getTypeLoader().parse(r, TestsDocument.type, options);
        }
        
        public static TestsDocument parse(final XMLStreamReader sr) throws XmlException {
            return (TestsDocument)getTypeLoader().parse(sr, TestsDocument.type, null);
        }
        
        public static TestsDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (TestsDocument)getTypeLoader().parse(sr, TestsDocument.type, options);
        }
        
        public static TestsDocument parse(final Node node) throws XmlException {
            return (TestsDocument)getTypeLoader().parse(node, TestsDocument.type, null);
        }
        
        public static TestsDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (TestsDocument)getTypeLoader().parse(node, TestsDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
