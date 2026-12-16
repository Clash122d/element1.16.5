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
import java.util.List;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLCONFIG.TypeSystemHolder;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;

public interface JavaNameList extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("javanamelistbcfetype");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public interface Member extends XmlToken
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anon3e39type");
        public static final Enum X = Enum.forString("*");
        public static final int INT_X = 1;
        
        StringEnumAbstractBase getEnumValue();
        
        void setEnumValue(final StringEnumAbstractBase p0);
        
        public static final class Enum extends StringEnumAbstractBase
        {
            static final int INT_X = 1;
            public static final Table table;
            private static final long serialVersionUID = 1L;
            
            public static Enum forString(final String s) {
                return (Enum)Enum.table.forString(s);
            }
            
            public static Enum forInt(final int i) {
                return (Enum)Enum.table.forInt(i);
            }
            
            private Enum(final String s, final int i) {
                super(s, i);
            }
            
            private Object readResolve() {
                return forInt(this.intValue());
            }
            
            static {
                table = new Table(new Enum[] { new Enum("*", 1) });
            }
        }
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Member newValue(final Object obj) {
                return (Member)Member.type.newValue(obj);
            }
            
            public static Member newInstance() {
                return (Member)getTypeLoader().newInstance(Member.type, null);
            }
            
            public static Member newInstance(final XmlOptions options) {
                return (Member)getTypeLoader().newInstance(Member.type, options);
            }
            
            private Factory() {
            }
        }
    }
    
    public interface Member2 extends XmlAnySimpleType
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anon3a98type");
        
        List getListValue();
        
        List xgetListValue();
        
        void setListValue(final List<?> p0);
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Member2 newValue(final Object obj) {
                return (Member2)Member2.type.newValue(obj);
            }
            
            public static Member2 newInstance() {
                return (Member2)getTypeLoader().newInstance(Member2.type, null);
            }
            
            public static Member2 newInstance(final XmlOptions options) {
                return (Member2)getTypeLoader().newInstance(Member2.type, options);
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
        
        public static JavaNameList newValue(final Object obj) {
            return (JavaNameList)JavaNameList.type.newValue(obj);
        }
        
        public static JavaNameList newInstance() {
            return (JavaNameList)getTypeLoader().newInstance(JavaNameList.type, null);
        }
        
        public static JavaNameList newInstance(final XmlOptions options) {
            return (JavaNameList)getTypeLoader().newInstance(JavaNameList.type, options);
        }
        
        public static JavaNameList parse(final String xmlAsString) throws XmlException {
            return (JavaNameList)getTypeLoader().parse(xmlAsString, JavaNameList.type, null);
        }
        
        public static JavaNameList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (JavaNameList)getTypeLoader().parse(xmlAsString, JavaNameList.type, options);
        }
        
        public static JavaNameList parse(final File file) throws XmlException, IOException {
            return (JavaNameList)getTypeLoader().parse(file, JavaNameList.type, null);
        }
        
        public static JavaNameList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (JavaNameList)getTypeLoader().parse(file, JavaNameList.type, options);
        }
        
        public static JavaNameList parse(final URL u) throws XmlException, IOException {
            return (JavaNameList)getTypeLoader().parse(u, JavaNameList.type, null);
        }
        
        public static JavaNameList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (JavaNameList)getTypeLoader().parse(u, JavaNameList.type, options);
        }
        
        public static JavaNameList parse(final InputStream is) throws XmlException, IOException {
            return (JavaNameList)getTypeLoader().parse(is, JavaNameList.type, null);
        }
        
        public static JavaNameList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (JavaNameList)getTypeLoader().parse(is, JavaNameList.type, options);
        }
        
        public static JavaNameList parse(final Reader r) throws XmlException, IOException {
            return (JavaNameList)getTypeLoader().parse(r, JavaNameList.type, null);
        }
        
        public static JavaNameList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (JavaNameList)getTypeLoader().parse(r, JavaNameList.type, options);
        }
        
        public static JavaNameList parse(final XMLStreamReader sr) throws XmlException {
            return (JavaNameList)getTypeLoader().parse(sr, JavaNameList.type, null);
        }
        
        public static JavaNameList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (JavaNameList)getTypeLoader().parse(sr, JavaNameList.type, options);
        }
        
        public static JavaNameList parse(final Node node) throws XmlException {
            return (JavaNameList)getTypeLoader().parse(node, JavaNameList.type, null);
        }
        
        public static JavaNameList parse(final Node node, final XmlOptions options) throws XmlException {
            return (JavaNameList)getTypeLoader().parse(node, JavaNameList.type, options);
        }
        
        private Factory() {
        }
    }
}
