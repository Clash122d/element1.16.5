// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.signature;

import org.w3c.dom.NamedNodeMap;
import java.util.Comparator;
import java.util.Arrays;
import org.w3c.dom.Attr;
import org.w3c.dom.Element;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Comment;
import org.w3c.dom.Document;
import java.io.IOException;
import java.io.StringWriter;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.c14n.helper.AttrCompare;
import java.io.Writer;
import org.w3c.dom.Node;
import java.util.Set;

public class XMLSignatureInputDebugger
{
    private Set<Node> xpathNodeSet;
    private Set<String> inclusiveNamespaces;
    private Writer writer;
    static final String HTMLPrefix = "<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">\n<html>\n<head>\n<title>Canonical XML node set</title>\n<style type=\"text/css\">\n<!-- \n.INCLUDED { \n   color: #000000; \n   background-color: \n   #FFFFFF; \n   font-weight: bold; } \n.EXCLUDED { \n   color: #666666; \n   background-color: \n   #999999; } \n.INCLUDEDINCLUSIVENAMESPACE { \n   color: #0000FF; \n   background-color: #FFFFFF; \n   font-weight: bold; \n   font-style: italic; } \n.EXCLUDEDINCLUSIVENAMESPACE { \n   color: #0000FF; \n   background-color: #999999; \n   font-style: italic; } \n--> \n</style> \n</head>\n<body bgcolor=\"#999999\">\n<h1>Explanation of the output</h1>\n<p>The following text contains the nodeset of the given Reference before it is canonicalized. There exist four different styles to indicate how a given node is treated.</p>\n<ul>\n<li class=\"INCLUDED\">A node which is in the node set is labeled using the INCLUDED style.</li>\n<li class=\"EXCLUDED\">A node which is <em>NOT</em> in the node set is labeled EXCLUDED style.</li>\n<li class=\"INCLUDEDINCLUSIVENAMESPACE\">A namespace which is in the node set AND in the InclusiveNamespaces PrefixList is labeled using the INCLUDEDINCLUSIVENAMESPACE style.</li>\n<li class=\"EXCLUDEDINCLUSIVENAMESPACE\">A namespace which is in NOT the node set AND in the InclusiveNamespaces PrefixList is labeled using the INCLUDEDINCLUSIVENAMESPACE style.</li>\n</ul>\n<h1>Output</h1>\n<pre>\n";
    static final String HTMLSuffix = "</pre></body></html>";
    static final String HTMLExcludePrefix = "<span class=\"EXCLUDED\">";
    static final String HTMLIncludePrefix = "<span class=\"INCLUDED\">";
    static final String HTMLIncludeOrExcludeSuffix = "</span>";
    static final String HTMLIncludedInclusiveNamespacePrefix = "<span class=\"INCLUDEDINCLUSIVENAMESPACE\">";
    static final String HTMLExcludedInclusiveNamespacePrefix = "<span class=\"EXCLUDEDINCLUSIVENAMESPACE\">";
    private static final int NODE_BEFORE_DOCUMENT_ELEMENT = -1;
    private static final int NODE_NOT_BEFORE_OR_AFTER_DOCUMENT_ELEMENT = 0;
    private static final int NODE_AFTER_DOCUMENT_ELEMENT = 1;
    static final AttrCompare ATTR_COMPARE;
    
    public XMLSignatureInputDebugger(final XMLSignatureInput xmlSignatureInput) {
        if (!xmlSignatureInput.isNodeSet()) {
            this.xpathNodeSet = null;
        }
        else {
            this.xpathNodeSet = xmlSignatureInput.getInputNodeSet();
        }
    }
    
    public XMLSignatureInputDebugger(final XMLSignatureInput xmlSignatureInput, final Set<String> inclusiveNamespace) {
        this(xmlSignatureInput);
        this.inclusiveNamespaces = inclusiveNamespace;
    }
    
    public String getHTMLRepresentation() throws XMLSignatureException {
        if (this.xpathNodeSet == null || this.xpathNodeSet.isEmpty()) {
            return "<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">\n<html>\n<head>\n<title>Canonical XML node set</title>\n<style type=\"text/css\">\n<!-- \n.INCLUDED { \n   color: #000000; \n   background-color: \n   #FFFFFF; \n   font-weight: bold; } \n.EXCLUDED { \n   color: #666666; \n   background-color: \n   #999999; } \n.INCLUDEDINCLUSIVENAMESPACE { \n   color: #0000FF; \n   background-color: #FFFFFF; \n   font-weight: bold; \n   font-style: italic; } \n.EXCLUDEDINCLUSIVENAMESPACE { \n   color: #0000FF; \n   background-color: #999999; \n   font-style: italic; } \n--> \n</style> \n</head>\n<body bgcolor=\"#999999\">\n<h1>Explanation of the output</h1>\n<p>The following text contains the nodeset of the given Reference before it is canonicalized. There exist four different styles to indicate how a given node is treated.</p>\n<ul>\n<li class=\"INCLUDED\">A node which is in the node set is labeled using the INCLUDED style.</li>\n<li class=\"EXCLUDED\">A node which is <em>NOT</em> in the node set is labeled EXCLUDED style.</li>\n<li class=\"INCLUDEDINCLUSIVENAMESPACE\">A namespace which is in the node set AND in the InclusiveNamespaces PrefixList is labeled using the INCLUDEDINCLUSIVENAMESPACE style.</li>\n<li class=\"EXCLUDEDINCLUSIVENAMESPACE\">A namespace which is in NOT the node set AND in the InclusiveNamespaces PrefixList is labeled using the INCLUDEDINCLUSIVENAMESPACE style.</li>\n</ul>\n<h1>Output</h1>\n<pre>\n<blink>no node set, sorry</blink></pre></body></html>";
        }
        final Node n = this.xpathNodeSet.iterator().next();
        final Document doc = XMLUtils.getOwnerDocument(n);
        try {
            this.writer = new StringWriter();
            this.canonicalizeXPathNodeSet(doc);
            this.writer.close();
            return this.writer.toString();
        }
        catch (final IOException ex) {
            throw new XMLSignatureException(ex);
        }
        finally {
            this.xpathNodeSet = null;
            this.writer = null;
        }
    }
    
    private void canonicalizeXPathNodeSet(final Node currentNode) throws XMLSignatureException, IOException {
        final int currentNodeType = currentNode.getNodeType();
        switch (currentNodeType) {
            case 2:
            case 6:
            case 11:
            case 12: {
                throw new XMLSignatureException("empty", new Object[] { "An incorrect node was provided for c14n: " + currentNodeType });
            }
            case 9: {
                this.writer.write("<!DOCTYPE HTML PUBLIC \"-//W3C//DTD HTML 4.01 Transitional//EN\">\n<html>\n<head>\n<title>Canonical XML node set</title>\n<style type=\"text/css\">\n<!-- \n.INCLUDED { \n   color: #000000; \n   background-color: \n   #FFFFFF; \n   font-weight: bold; } \n.EXCLUDED { \n   color: #666666; \n   background-color: \n   #999999; } \n.INCLUDEDINCLUSIVENAMESPACE { \n   color: #0000FF; \n   background-color: #FFFFFF; \n   font-weight: bold; \n   font-style: italic; } \n.EXCLUDEDINCLUSIVENAMESPACE { \n   color: #0000FF; \n   background-color: #999999; \n   font-style: italic; } \n--> \n</style> \n</head>\n<body bgcolor=\"#999999\">\n<h1>Explanation of the output</h1>\n<p>The following text contains the nodeset of the given Reference before it is canonicalized. There exist four different styles to indicate how a given node is treated.</p>\n<ul>\n<li class=\"INCLUDED\">A node which is in the node set is labeled using the INCLUDED style.</li>\n<li class=\"EXCLUDED\">A node which is <em>NOT</em> in the node set is labeled EXCLUDED style.</li>\n<li class=\"INCLUDEDINCLUSIVENAMESPACE\">A namespace which is in the node set AND in the InclusiveNamespaces PrefixList is labeled using the INCLUDEDINCLUSIVENAMESPACE style.</li>\n<li class=\"EXCLUDEDINCLUSIVENAMESPACE\">A namespace which is in NOT the node set AND in the InclusiveNamespaces PrefixList is labeled using the INCLUDEDINCLUSIVENAMESPACE style.</li>\n</ul>\n<h1>Output</h1>\n<pre>\n");
                for (Node currentChild = currentNode.getFirstChild(); currentChild != null; currentChild = currentChild.getNextSibling()) {
                    this.canonicalizeXPathNodeSet(currentChild);
                }
                this.writer.write("</pre></body></html>");
                break;
            }
            case 8: {
                if (this.xpathNodeSet.contains(currentNode)) {
                    this.writer.write("<span class=\"INCLUDED\">");
                }
                else {
                    this.writer.write("<span class=\"EXCLUDED\">");
                }
                final int position = this.getPositionRelativeToDocumentElement(currentNode);
                if (position == 1) {
                    this.writer.write("\n");
                }
                this.outputCommentToWriter((Comment)currentNode);
                if (position == -1) {
                    this.writer.write("\n");
                }
                this.writer.write("</span>");
                break;
            }
            case 7: {
                if (this.xpathNodeSet.contains(currentNode)) {
                    this.writer.write("<span class=\"INCLUDED\">");
                }
                else {
                    this.writer.write("<span class=\"EXCLUDED\">");
                }
                final int position = this.getPositionRelativeToDocumentElement(currentNode);
                if (position == 1) {
                    this.writer.write("\n");
                }
                this.outputPItoWriter((ProcessingInstruction)currentNode);
                if (position == -1) {
                    this.writer.write("\n");
                }
                this.writer.write("</span>");
                break;
            }
            case 3:
            case 4: {
                if (this.xpathNodeSet.contains(currentNode)) {
                    this.writer.write("<span class=\"INCLUDED\">");
                }
                else {
                    this.writer.write("<span class=\"EXCLUDED\">");
                }
                this.outputTextToWriter(currentNode.getNodeValue());
                for (Node nextSibling = currentNode.getNextSibling(); nextSibling != null && (nextSibling.getNodeType() == 3 || nextSibling.getNodeType() == 4); nextSibling = nextSibling.getNextSibling()) {
                    this.outputTextToWriter(nextSibling.getNodeValue());
                }
                this.writer.write("</span>");
                break;
            }
            case 1: {
                final Element currentElement = (Element)currentNode;
                if (this.xpathNodeSet.contains(currentNode)) {
                    this.writer.write("<span class=\"INCLUDED\">");
                }
                else {
                    this.writer.write("<span class=\"EXCLUDED\">");
                }
                this.writer.write("&lt;");
                this.writer.write(currentElement.getTagName());
                this.writer.write("</span>");
                final NamedNodeMap attrs = currentElement.getAttributes();
                final int attrsLength = attrs.getLength();
                final Attr[] attrs2 = new Attr[attrsLength];
                for (int i = 0; i < attrsLength; ++i) {
                    attrs2[i] = (Attr)attrs.item(i);
                }
                Arrays.sort(attrs2, XMLSignatureInputDebugger.ATTR_COMPARE);
                final Object[] attrs3 = attrs2;
                for (int j = 0; j < attrsLength; ++j) {
                    final Attr a = (Attr)attrs3[j];
                    final boolean included = this.xpathNodeSet.contains(a);
                    final boolean inclusive = this.inclusiveNamespaces.contains(a.getName());
                    if (included) {
                        if (inclusive) {
                            this.writer.write("<span class=\"INCLUDEDINCLUSIVENAMESPACE\">");
                        }
                        else {
                            this.writer.write("<span class=\"INCLUDED\">");
                        }
                    }
                    else if (inclusive) {
                        this.writer.write("<span class=\"EXCLUDEDINCLUSIVENAMESPACE\">");
                    }
                    else {
                        this.writer.write("<span class=\"EXCLUDED\">");
                    }
                    this.outputAttrToWriter(a.getNodeName(), a.getNodeValue());
                    this.writer.write("</span>");
                }
                if (this.xpathNodeSet.contains(currentNode)) {
                    this.writer.write("<span class=\"INCLUDED\">");
                }
                else {
                    this.writer.write("<span class=\"EXCLUDED\">");
                }
                this.writer.write("&gt;");
                this.writer.write("</span>");
                for (Node currentChild2 = currentNode.getFirstChild(); currentChild2 != null; currentChild2 = currentChild2.getNextSibling()) {
                    this.canonicalizeXPathNodeSet(currentChild2);
                }
                if (this.xpathNodeSet.contains(currentNode)) {
                    this.writer.write("<span class=\"INCLUDED\">");
                }
                else {
                    this.writer.write("<span class=\"EXCLUDED\">");
                }
                this.writer.write("&lt;/");
                this.writer.write(currentElement.getTagName());
                this.writer.write("&gt;");
                this.writer.write("</span>");
                break;
            }
        }
    }
    
    private int getPositionRelativeToDocumentElement(final Node currentNode) {
        if (currentNode == null) {
            return 0;
        }
        final Document doc = currentNode.getOwnerDocument();
        if (currentNode.getParentNode() != doc) {
            return 0;
        }
        final Element documentElement = doc.getDocumentElement();
        if (documentElement == null) {
            return 0;
        }
        if (documentElement == currentNode) {
            return 0;
        }
        for (Node x = currentNode; x != null; x = x.getNextSibling()) {
            if (x == documentElement) {
                return -1;
            }
        }
        return 1;
    }
    
    private void outputAttrToWriter(final String name, final String value) throws IOException {
        this.writer.write(" ");
        this.writer.write(name);
        this.writer.write("=\"");
        for (int length = value.length(), i = 0; i < length; ++i) {
            final char c = value.charAt(i);
            switch (c) {
                case '&': {
                    this.writer.write("&amp;amp;");
                    break;
                }
                case '<': {
                    this.writer.write("&amp;lt;");
                    break;
                }
                case '\"': {
                    this.writer.write("&amp;quot;");
                    break;
                }
                case '\t': {
                    this.writer.write("&amp;#x9;");
                    break;
                }
                case '\n': {
                    this.writer.write("&amp;#xA;");
                    break;
                }
                case '\r': {
                    this.writer.write("&amp;#xD;");
                    break;
                }
                default: {
                    this.writer.write(c);
                    break;
                }
            }
        }
        this.writer.write("\"");
    }
    
    private void outputPItoWriter(final ProcessingInstruction currentPI) throws IOException {
        if (currentPI == null) {
            return;
        }
        this.writer.write("&lt;?");
        final String target = currentPI.getTarget();
        for (int length = target.length(), i = 0; i < length; ++i) {
            final char c = target.charAt(i);
            switch (c) {
                case '\r': {
                    this.writer.write("&amp;#xD;");
                    break;
                }
                case ' ': {
                    this.writer.write("&middot;");
                    break;
                }
                case '\n': {
                    this.writer.write("&para;\n");
                    break;
                }
                default: {
                    this.writer.write(c);
                    break;
                }
            }
        }
        final String data = currentPI.getData();
        final int length = data.length();
        if (length > 0) {
            this.writer.write(" ");
            for (int j = 0; j < length; ++j) {
                final char c2 = data.charAt(j);
                if (c2 == '\r') {
                    this.writer.write("&amp;#xD;");
                }
                else {
                    this.writer.write(c2);
                }
            }
        }
        this.writer.write("?&gt;");
    }
    
    private void outputCommentToWriter(final Comment currentComment) throws IOException {
        if (currentComment == null) {
            return;
        }
        this.writer.write("&lt;!--");
        final String data = currentComment.getData();
        for (int length = data.length(), i = 0; i < length; ++i) {
            final char c = data.charAt(i);
            switch (c) {
                case '\r': {
                    this.writer.write("&amp;#xD;");
                    break;
                }
                case ' ': {
                    this.writer.write("&middot;");
                    break;
                }
                case '\n': {
                    this.writer.write("&para;\n");
                    break;
                }
                default: {
                    this.writer.write(c);
                    break;
                }
            }
        }
        this.writer.write("--&gt;");
    }
    
    private void outputTextToWriter(final String text) throws IOException {
        if (text == null) {
            return;
        }
        for (int length = text.length(), i = 0; i < length; ++i) {
            final char c = text.charAt(i);
            switch (c) {
                case '&': {
                    this.writer.write("&amp;amp;");
                    break;
                }
                case '<': {
                    this.writer.write("&amp;lt;");
                    break;
                }
                case '>': {
                    this.writer.write("&amp;gt;");
                    break;
                }
                case '\r': {
                    this.writer.write("&amp;#xD;");
                    break;
                }
                case ' ': {
                    this.writer.write("&middot;");
                    break;
                }
                case '\n': {
                    this.writer.write("&para;\n");
                    break;
                }
                default: {
                    this.writer.write(c);
                    break;
                }
            }
        }
    }
    
    static {
        ATTR_COMPARE = new AttrCompare();
    }
}
