// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.xml;

import org.xml.sax.SAXException;
import org.w3c.dom.DOMImplementation;
import javax.xml.parsers.DocumentBuilder;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.Date;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Attr;
import org.w3c.dom.NamedNodeMap;
import com.twelvemonkeys.lang.StringUtil;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Element;
import org.w3c.dom.DocumentType;
import java.io.Writer;
import java.io.PrintWriter;
import java.io.OutputStreamWriter;
import org.w3c.dom.Node;
import org.w3c.dom.Document;
import java.nio.charset.Charset;
import java.io.OutputStream;

public class XMLSerializer
{
    private final OutputStream output;
    private final Charset encoding;
    private final SerializationContext context;
    
    public XMLSerializer(final OutputStream output, final String charsetName) {
        this.output = output;
        this.encoding = Charset.forName(charsetName);
        this.context = new SerializationContext();
    }
    
    public final XMLSerializer indentation(final String s) {
        this.context.indent = ((s != null) ? s : "\t");
        return this;
    }
    
    public final XMLSerializer stripComments(final boolean stripComments) {
        this.context.stripComments = stripComments;
        return this;
    }
    
    public void serialize(final Document document) {
        this.serialize(document, true);
    }
    
    public void serialize(final Node node, final boolean b) {
        final PrintWriter printWriter = new PrintWriter(new OutputStreamWriter(this.output, this.encoding));
        try {
            if (b) {
                this.writeXMLDeclaration(printWriter);
            }
            this.writeXML(printWriter, node, this.context.copy());
        }
        finally {
            printWriter.flush();
        }
    }
    
    private void writeXMLDeclaration(final PrintWriter printWriter) {
        printWriter.print("<?xml version=\"1.0\" encoding=\"");
        printWriter.print(this.encoding.name());
        printWriter.println("\"?>");
    }
    
    private void writeXML(final PrintWriter printWriter, final Node node, final SerializationContext serializationContext) {
        this.writeNodeRecursive(printWriter, node, serializationContext);
    }
    
    private void writeNodeRecursive(final PrintWriter printWriter, final Node node, final SerializationContext serializationContext) {
        if (node.getNodeType() != 3) {
            indentToLevel(printWriter, serializationContext);
        }
        switch (node.getNodeType()) {
            case 9:
            case 11: {
                this.writeDocument(printWriter, node, serializationContext);
                break;
            }
            case 10: {
                this.writeDoctype(printWriter, (DocumentType)node);
                break;
            }
            case 1: {
                final boolean preserveSpace = serializationContext.preserveSpace;
                updatePreserveSpace(node, serializationContext);
                this.writeElement(printWriter, (Element)node, serializationContext);
                serializationContext.preserveSpace = preserveSpace;
                break;
            }
            case 4: {
                this.writeCData(printWriter, node);
                break;
            }
            case 3: {
                this.writeText(printWriter, node, serializationContext);
                break;
            }
            case 8: {
                this.writeComment(printWriter, node, serializationContext);
                break;
            }
            case 7: {
                this.writeProcessingInstruction(printWriter, (ProcessingInstruction)node);
                break;
            }
            case 2: {
                throw new IllegalArgumentException("Malformed input Document: Attribute nodes should only occur inside Element nodes");
            }
            default: {
                throw new InternalError("Lazy programmer never implemented serialization of " + node.getClass());
            }
        }
    }
    
    private void writeProcessingInstruction(final PrintWriter printWriter, final ProcessingInstruction processingInstruction) {
        printWriter.print("\n<?");
        printWriter.print(processingInstruction.getTarget());
        final String data = processingInstruction.getData();
        if (data != null) {
            printWriter.print(" ");
            printWriter.print(data);
        }
        printWriter.println("?>");
    }
    
    private void writeText(final PrintWriter printWriter, final Node node, final SerializationContext serializationContext) {
        final String nodeValue = node.getNodeValue();
        if (serializationContext.preserveSpace) {
            printWriter.print(maybeEscapeElementValue(nodeValue));
        }
        else if (!StringUtil.isEmpty(nodeValue)) {
            final String maybeEscapeElementValue = maybeEscapeElementValue(nodeValue.trim());
            indentToLevel(printWriter, serializationContext);
            printWriter.println(maybeEscapeElementValue);
        }
    }
    
    private void writeCData(final PrintWriter printWriter, final Node node) {
        printWriter.print("<![CDATA[");
        printWriter.print(validateCDataValue(node.getNodeValue()));
        printWriter.println("]]>");
    }
    
    private static void updatePreserveSpace(final Node node, final SerializationContext serializationContext) {
        final NamedNodeMap attributes = node.getAttributes();
        if (attributes != null) {
            final Node namedItem = attributes.getNamedItem("xml:space");
            if (namedItem != null) {
                if ("preserve".equals(namedItem.getNodeValue())) {
                    serializationContext.preserveSpace = true;
                }
                else if ("default".equals(namedItem.getNodeValue())) {
                    serializationContext.preserveSpace = false;
                }
            }
        }
    }
    
    private static void indentToLevel(final PrintWriter printWriter, final SerializationContext serializationContext) {
        for (int i = 0; i < serializationContext.level; ++i) {
            printWriter.print(serializationContext.indent);
        }
    }
    
    private void writeComment(final PrintWriter printWriter, final Node node, final SerializationContext serializationContext) {
        if (serializationContext.stripComments) {
            return;
        }
        final String nodeValue = node.getNodeValue();
        validateCommentValue(nodeValue);
        if (nodeValue.startsWith(" ")) {
            printWriter.print("<!--");
        }
        else {
            printWriter.print("<!-- ");
        }
        printWriter.print(nodeValue);
        if (nodeValue.endsWith(" ")) {
            printWriter.println("-->");
        }
        else {
            printWriter.println(" -->");
        }
    }
    
    static String maybeEscapeElementValue(final String s) {
        final int needsEscapeElement = needsEscapeElement(s);
        if (needsEscapeElement < 0) {
            return s;
        }
        final StringBuilder sb = new StringBuilder(s.substring(0, needsEscapeElement));
        sb.ensureCapacity();
        int i;
        int beginIndex;
        for (beginIndex = (i = needsEscapeElement); i < s.length(); ++i) {
            switch (s.charAt(i)) {
                case '&': {
                    beginIndex = appendAndEscape(s, beginIndex, i, sb, "&amp;");
                    break;
                }
                case '<': {
                    beginIndex = appendAndEscape(s, beginIndex, i, sb, "&lt;");
                    break;
                }
                case '>': {
                    beginIndex = appendAndEscape(s, beginIndex, i, sb, "&gt;");
                    break;
                }
            }
        }
        sb.append(s.substring(beginIndex));
        return sb.toString();
    }
    
    private static int appendAndEscape(final String s, final int start, final int end, final StringBuilder sb, final String str) {
        sb.append(s, start, end);
        sb.append(str);
        return end + 1;
    }
    
    private static int needsEscapeElement(final String s) {
        int i = 0;
        while (i < s.length()) {
            switch (s.charAt(i)) {
                case '&':
                case '<':
                case '>': {
                    return i;
                }
                default: {
                    ++i;
                    continue;
                }
            }
        }
        return -1;
    }
    
    private static String maybeEscapeAttributeValue(final String s) {
        final int needsEscapeAttribute = needsEscapeAttribute(s);
        if (needsEscapeAttribute < 0) {
            return s;
        }
        final StringBuilder sb = new StringBuilder(s.substring(0, needsEscapeAttribute));
        sb.ensureCapacity();
        int i;
        int beginIndex;
        for (beginIndex = (i = needsEscapeAttribute); i < s.length(); ++i) {
            switch (s.charAt(i)) {
                case '&': {
                    beginIndex = appendAndEscape(s, beginIndex, i, sb, "&amp;");
                    break;
                }
                case '\"': {
                    beginIndex = appendAndEscape(s, beginIndex, i, sb, "&quot;");
                    break;
                }
            }
        }
        sb.append(s.substring(beginIndex));
        return sb.toString();
    }
    
    private static int needsEscapeAttribute(final String s) {
        int i = 0;
        while (i < s.length()) {
            switch (s.charAt(i)) {
                case '\"':
                case '&': {
                    return i;
                }
                default: {
                    ++i;
                    continue;
                }
            }
        }
        return -1;
    }
    
    private static String validateCDataValue(final String s) {
        if (s.contains("]]>")) {
            throw new IllegalArgumentException("Malformed input document: CDATA block may not contain the string ']]>'");
        }
        return s;
    }
    
    private static String validateCommentValue(final String s) {
        if (s.contains("--")) {
            throw new IllegalArgumentException("Malformed input document: Comment may not contain the string '--'");
        }
        return s;
    }
    
    private void writeDocument(final PrintWriter printWriter, final Node node, final SerializationContext serializationContext) {
        if (node.hasChildNodes()) {
            for (Node node2 = node.getFirstChild(); node2 != null; node2 = node2.getNextSibling()) {
                this.writeNodeRecursive(printWriter, node2, serializationContext);
            }
        }
    }
    
    private void writeElement(final PrintWriter printWriter, final Element element, final SerializationContext serializationContext) {
        printWriter.print("<");
        printWriter.print(element.getTagName());
        final String namespaceURI = element.getNamespaceURI();
        if (namespaceURI != null && !namespaceURI.equals(serializationContext.defaultNamespace)) {
            final String prefix = element.getPrefix();
            if (prefix == null) {
                serializationContext.defaultNamespace = namespaceURI;
                printWriter.print(" xmlns");
            }
            else {
                printWriter.print(" xmlns:");
                printWriter.print(prefix);
            }
            printWriter.print("=\"");
            printWriter.print(namespaceURI);
            printWriter.print("\"");
        }
        if (element.hasAttributes()) {
            final NamedNodeMap attributes = element.getAttributes();
            for (int i = 0; i < attributes.getLength(); ++i) {
                final Attr attr = (Attr)attributes.item(i);
                final String name = attr.getName();
                if (!name.startsWith("xmlns") || (name.length() != 5 && name.charAt(5) != ':')) {
                    printWriter.print(" ");
                    printWriter.print(name);
                    printWriter.print("=\"");
                    printWriter.print(maybeEscapeAttributeValue(attr.getValue()));
                    printWriter.print("\"");
                }
            }
        }
        if (element.hasChildNodes()) {
            printWriter.print(">");
            if (!serializationContext.preserveSpace) {
                printWriter.println();
            }
            for (Node node = element.getFirstChild(); node != null; node = node.getNextSibling()) {
                this.writeNodeRecursive(printWriter, node, serializationContext.push());
            }
            if (!serializationContext.preserveSpace) {
                indentToLevel(printWriter, serializationContext);
            }
            printWriter.print("</");
            printWriter.print(element.getTagName());
            printWriter.println(">");
        }
        else if (element.getNodeValue() != null) {
            printWriter.print(">");
            printWriter.print(element.getNodeValue());
            printWriter.print("</");
            printWriter.print(element.getTagName());
            printWriter.println(">");
        }
        else {
            printWriter.println("/>");
        }
    }
    
    private void writeDoctype(final PrintWriter printWriter, final DocumentType documentType) {
        if (documentType != null) {
            printWriter.print("<!DOCTYPE ");
            printWriter.print(documentType.getName());
            final String publicId = documentType.getPublicId();
            if (!StringUtil.isEmpty(publicId)) {
                printWriter.print(" PUBLIC ");
                printWriter.print(publicId);
            }
            final String systemId = documentType.getSystemId();
            if (!StringUtil.isEmpty(systemId)) {
                if (StringUtil.isEmpty(publicId)) {
                    printWriter.print(" SYSTEM \"");
                }
                else {
                    printWriter.print(" \"");
                }
                printWriter.print(systemId);
                printWriter.print("\"");
            }
            final String internalSubset = documentType.getInternalSubset();
            if (!StringUtil.isEmpty(internalSubset)) {
                printWriter.print(" [ ");
                printWriter.print(internalSubset);
                printWriter.print(" ]");
            }
            printWriter.println(">");
        }
    }
    
    public static void main(final String[] array) throws IOException, SAXException {
        final DocumentBuilderFactory instance = DocumentBuilderFactory.newInstance();
        instance.setNamespaceAware(true);
        DocumentBuilder documentBuilder;
        try {
            documentBuilder = instance.newDocumentBuilder();
        }
        catch (final ParserConfigurationException cause) {
            throw new IOException(cause);
        }
        final DOMImplementation domImplementation = documentBuilder.getDOMImplementation();
        final Document document = domImplementation.createDocument("http://www.twelvemonkeys.com/xml/test", "test", domImplementation.createDocumentType("test", null, null));
        final Element documentElement = document.getDocumentElement();
        document.insertBefore(document.createComment(new Date().toString()), documentElement);
        final Element element = document.createElement("sub");
        documentElement.appendChild(element);
        final Element elementNS = document.createElementNS("http://more.com/1999/namespace", "more:more");
        elementNS.setAttribute("foo", "test");
        elementNS.setAttribute("bar", "'really' \"legal\" & ok");
        element.appendChild(elementNS);
        elementNS.appendChild(document.createTextNode("Simply some text."));
        elementNS.appendChild(document.createCDATASection("&something escaped;"));
        elementNS.appendChild(document.createTextNode("More & <more>!"));
        elementNS.appendChild(document.createTextNode("\"<<'&'>>\""));
        element.appendChild(document.createElement("another"));
        final Element element2 = document.createElement("yet-another");
        element2.setAttribute("this-one", "with-params");
        element.appendChild(element2);
        final Element elementNS2 = document.createElementNS("http://www.twelvemonkeys.com/xml/test", "pre");
        elementNS2.setAttributeNS("http://www.w3.org/XML/1998/namespace", "xml:space", "preserve");
        elementNS2.appendChild(document.createTextNode(" \t \n\r some text & white ' '   \n   "));
        element.appendChild(elementNS2);
        final Element elementNS3 = document.createElementNS("http://www.twelvemonkeys.com/xml/test", "tight");
        elementNS3.setAttributeNS("http://www.w3.org/XML/1998/namespace", "xml:space", "preserve");
        elementNS3.appendChild(document.createTextNode("no-space-around-me"));
        element.appendChild(elementNS3);
        System.out.println("XMLSerializer:");
        final XMLSerializer xmlSerializer = new XMLSerializer(System.out, "UTF-8");
        xmlSerializer.serialize(document);
        System.out.println();
        System.out.println("DOMSerializer:");
        final DOMSerializer domSerializer = new DOMSerializer(System.out, "UTF-8");
        domSerializer.setPrettyPrint(true);
        domSerializer.serialize(document);
        System.out.println();
        System.out.println("\n");
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new XMLSerializer(byteArrayOutputStream, "UTF-8").serialize(document);
        final ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        new DOMSerializer(byteArrayOutputStream2, "UTF-8").serialize(document);
        final Document parse = documentBuilder.parse(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
        System.out.println("XMLSerializer reparsed XMLSerializer:");
        xmlSerializer.serialize(parse);
        System.out.println();
        System.out.println("DOMSerializer reparsed XMLSerializer:");
        domSerializer.serialize(parse);
        System.out.println();
        final Document parse2 = documentBuilder.parse(new ByteArrayInputStream(byteArrayOutputStream2.toByteArray()));
        System.out.println("XMLSerializer reparsed DOMSerializer:");
        xmlSerializer.serialize(parse2);
        System.out.println();
        System.out.println("DOMSerializer reparsed DOMSerializer:");
        domSerializer.serialize(parse2);
        System.out.println();
    }
    
    static class SerializationContext implements Cloneable
    {
        String indent;
        int level;
        boolean preserveSpace;
        boolean stripComments;
        String defaultNamespace;
        
        SerializationContext() {
            this.indent = "\t";
            this.level = 0;
            this.preserveSpace = false;
            this.stripComments = false;
        }
        
        public SerializationContext copy() {
            try {
                return (SerializationContext)this.clone();
            }
            catch (final CloneNotSupportedException cause) {
                throw new Error(cause);
            }
        }
        
        public SerializationContext push() {
            final SerializationContext copy;
            final SerializationContext serializationContext = copy = this.copy();
            ++copy.level;
            return serializationContext;
        }
    }
}
