// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdschema;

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
import org.apache.xmlbeans.metadata.system.sXMLSCHEMA.TypeSystemHolder;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;

public interface NamespaceList extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("namespacelist10cctype");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public interface Member extends XmlToken
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anonfac7type");
        public static final Enum ANY = Enum.forString("##any");
        public static final Enum OTHER = Enum.forString("##other");
        public static final int INT_ANY = 1;
        public static final int INT_OTHER = 2;
        
        StringEnumAbstractBase getEnumValue();
        
        void setEnumValue(final StringEnumAbstractBase p0);
        
        public static final class Enum extends StringEnumAbstractBase
        {
            static final int INT_ANY = 1;
            static final int INT_OTHER = 2;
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
                table = new Table(new Enum[] { new Enum("##any", 1), new Enum("##other", 2) });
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
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anona0e6type");
        
        List getListValue();
        
        List xgetListValue();
        
        void setListValue(final List<?> p0);
        
        public interface Item extends XmlAnySimpleType
        {
            public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anon16cetype");
            
            Object getObjectValue();
            
            void setObjectValue(final Object p0);
            
            SchemaType instanceType();
            
            public interface Member extends XmlToken
            {
                public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anon0c73type");
                public static final Enum TARGET_NAMESPACE = Enum.forString("##targetNamespace");
                public static final Enum LOCAL = Enum.forString("##local");
                public static final int INT_TARGET_NAMESPACE = 1;
                public static final int INT_LOCAL = 2;
                
                StringEnumAbstractBase getEnumValue();
                
                void setEnumValue(final StringEnumAbstractBase p0);
                
                public static final class Enum extends StringEnumAbstractBase
                {
                    static final int INT_TARGET_NAMESPACE = 1;
                    static final int INT_LOCAL = 2;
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
                        table = new Table(new Enum[] { new Enum("##targetNamespace", 1), new Enum("##local", 2) });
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
            
            public static final class Factory
            {
                private static synchronized TypeSystemHolder getTypeLoader() {
                    return TypeSystemHolder.typeSystem;
                }
                
                public static Item newValue(final Object obj) {
                    return (Item)Item.type.newValue(obj);
                }
                
                public static Item newInstance() {
                    return (Item)getTypeLoader().newInstance(Item.type, null);
                }
                
                public static Item newInstance(final XmlOptions options) {
                    return (Item)getTypeLoader().newInstance(Item.type, options);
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
        
        public static NamespaceList newValue(final Object obj) {
            return (NamespaceList)NamespaceList.type.newValue(obj);
        }
        
        public static NamespaceList newInstance() {
            return (NamespaceList)getTypeLoader().newInstance(NamespaceList.type, null);
        }
        
        public static NamespaceList newInstance(final XmlOptions options) {
            return (NamespaceList)getTypeLoader().newInstance(NamespaceList.type, options);
        }
        
        public static NamespaceList parse(final String xmlAsString) throws XmlException {
            return (NamespaceList)getTypeLoader().parse(xmlAsString, NamespaceList.type, null);
        }
        
        public static NamespaceList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (NamespaceList)getTypeLoader().parse(xmlAsString, NamespaceList.type, options);
        }
        
        public static NamespaceList parse(final File file) throws XmlException, IOException {
            return (NamespaceList)getTypeLoader().parse(file, NamespaceList.type, null);
        }
        
        public static NamespaceList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (NamespaceList)getTypeLoader().parse(file, NamespaceList.type, options);
        }
        
        public static NamespaceList parse(final URL u) throws XmlException, IOException {
            return (NamespaceList)getTypeLoader().parse(u, NamespaceList.type, null);
        }
        
        public static NamespaceList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (NamespaceList)getTypeLoader().parse(u, NamespaceList.type, options);
        }
        
        public static NamespaceList parse(final InputStream is) throws XmlException, IOException {
            return (NamespaceList)getTypeLoader().parse(is, NamespaceList.type, null);
        }
        
        public static NamespaceList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (NamespaceList)getTypeLoader().parse(is, NamespaceList.type, options);
        }
        
        public static NamespaceList parse(final Reader r) throws XmlException, IOException {
            return (NamespaceList)getTypeLoader().parse(r, NamespaceList.type, null);
        }
        
        public static NamespaceList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (NamespaceList)getTypeLoader().parse(r, NamespaceList.type, options);
        }
        
        public static NamespaceList parse(final XMLStreamReader sr) throws XmlException {
            return (NamespaceList)getTypeLoader().parse(sr, NamespaceList.type, null);
        }
        
        public static NamespaceList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (NamespaceList)getTypeLoader().parse(sr, NamespaceList.type, options);
        }
        
        public static NamespaceList parse(final Node node) throws XmlException {
            return (NamespaceList)getTypeLoader().parse(node, NamespaceList.type, null);
        }
        
        public static NamespaceList parse(final Node node, final XmlOptions options) throws XmlException {
            return (NamespaceList)getTypeLoader().parse(node, NamespaceList.type, options);
        }
        
        private Factory() {
        }
    }
}
