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
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlString;

public interface STDataValidationOperator extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stdatavalidationoperatore0e0type");
    public static final Enum BETWEEN = Enum.forString("between");
    public static final Enum NOT_BETWEEN = Enum.forString("notBetween");
    public static final Enum EQUAL = Enum.forString("equal");
    public static final Enum NOT_EQUAL = Enum.forString("notEqual");
    public static final Enum LESS_THAN = Enum.forString("lessThan");
    public static final Enum LESS_THAN_OR_EQUAL = Enum.forString("lessThanOrEqual");
    public static final Enum GREATER_THAN = Enum.forString("greaterThan");
    public static final Enum GREATER_THAN_OR_EQUAL = Enum.forString("greaterThanOrEqual");
    public static final int INT_BETWEEN = 1;
    public static final int INT_NOT_BETWEEN = 2;
    public static final int INT_EQUAL = 3;
    public static final int INT_NOT_EQUAL = 4;
    public static final int INT_LESS_THAN = 5;
    public static final int INT_LESS_THAN_OR_EQUAL = 6;
    public static final int INT_GREATER_THAN = 7;
    public static final int INT_GREATER_THAN_OR_EQUAL = 8;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_BETWEEN = 1;
        static final int INT_NOT_BETWEEN = 2;
        static final int INT_EQUAL = 3;
        static final int INT_NOT_EQUAL = 4;
        static final int INT_LESS_THAN = 5;
        static final int INT_LESS_THAN_OR_EQUAL = 6;
        static final int INT_GREATER_THAN = 7;
        static final int INT_GREATER_THAN_OR_EQUAL = 8;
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
            table = new Table(new Enum[] { new Enum("between", 1), new Enum("notBetween", 2), new Enum("equal", 3), new Enum("notEqual", 4), new Enum("lessThan", 5), new Enum("lessThanOrEqual", 6), new Enum("greaterThan", 7), new Enum("greaterThanOrEqual", 8) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STDataValidationOperator newValue(final Object obj) {
            return (STDataValidationOperator)STDataValidationOperator.type.newValue(obj);
        }
        
        public static STDataValidationOperator newInstance() {
            return (STDataValidationOperator)getTypeLoader().newInstance(STDataValidationOperator.type, null);
        }
        
        public static STDataValidationOperator newInstance(final XmlOptions options) {
            return (STDataValidationOperator)getTypeLoader().newInstance(STDataValidationOperator.type, options);
        }
        
        public static STDataValidationOperator parse(final String xmlAsString) throws XmlException {
            return (STDataValidationOperator)getTypeLoader().parse(xmlAsString, STDataValidationOperator.type, null);
        }
        
        public static STDataValidationOperator parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STDataValidationOperator)getTypeLoader().parse(xmlAsString, STDataValidationOperator.type, options);
        }
        
        public static STDataValidationOperator parse(final File file) throws XmlException, IOException {
            return (STDataValidationOperator)getTypeLoader().parse(file, STDataValidationOperator.type, null);
        }
        
        public static STDataValidationOperator parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationOperator)getTypeLoader().parse(file, STDataValidationOperator.type, options);
        }
        
        public static STDataValidationOperator parse(final URL u) throws XmlException, IOException {
            return (STDataValidationOperator)getTypeLoader().parse(u, STDataValidationOperator.type, null);
        }
        
        public static STDataValidationOperator parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationOperator)getTypeLoader().parse(u, STDataValidationOperator.type, options);
        }
        
        public static STDataValidationOperator parse(final InputStream is) throws XmlException, IOException {
            return (STDataValidationOperator)getTypeLoader().parse(is, STDataValidationOperator.type, null);
        }
        
        public static STDataValidationOperator parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationOperator)getTypeLoader().parse(is, STDataValidationOperator.type, options);
        }
        
        public static STDataValidationOperator parse(final Reader r) throws XmlException, IOException {
            return (STDataValidationOperator)getTypeLoader().parse(r, STDataValidationOperator.type, null);
        }
        
        public static STDataValidationOperator parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STDataValidationOperator)getTypeLoader().parse(r, STDataValidationOperator.type, options);
        }
        
        public static STDataValidationOperator parse(final XMLStreamReader sr) throws XmlException {
            return (STDataValidationOperator)getTypeLoader().parse(sr, STDataValidationOperator.type, null);
        }
        
        public static STDataValidationOperator parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STDataValidationOperator)getTypeLoader().parse(sr, STDataValidationOperator.type, options);
        }
        
        public static STDataValidationOperator parse(final Node node) throws XmlException {
            return (STDataValidationOperator)getTypeLoader().parse(node, STDataValidationOperator.type, null);
        }
        
        public static STDataValidationOperator parse(final Node node, final XmlOptions options) throws XmlException {
            return (STDataValidationOperator)getTypeLoader().parse(node, STDataValidationOperator.type, options);
        }
        
        private Factory() {
        }
    }
}
