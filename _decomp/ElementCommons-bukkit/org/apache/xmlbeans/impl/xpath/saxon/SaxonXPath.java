// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath.saxon;

import java.util.Iterator;
import net.sf.saxon.sxpath.XPathDynamicContext;
import net.sf.saxon.sxpath.XPathExpression;
import net.sf.saxon.sxpath.XPathVariable;
import javax.xml.transform.TransformerException;
import net.sf.saxon.om.SequenceTool;
import net.sf.saxon.om.NodeInfo;
import net.sf.saxon.tree.wrapper.VirtualNode;
import net.sf.saxon.dom.DOMNodeWrapper;
import java.util.ArrayList;
import net.sf.saxon.om.Sequence;
import net.sf.saxon.om.Item;
import net.sf.saxon.sxpath.XPathStaticContext;
import net.sf.saxon.sxpath.XPathEvaluator;
import javax.xml.transform.Source;
import javax.xml.transform.dom.DOMSource;
import java.util.function.BiConsumer;
import net.sf.saxon.sxpath.IndependentContext;
import net.sf.saxon.Configuration;
import org.w3c.dom.Node;
import java.util.List;
import org.apache.xmlbeans.impl.xpath.XPathEngine;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.store.Cur;
import java.util.HashMap;
import java.util.Map;
import org.apache.xmlbeans.impl.xpath.Path;

public class SaxonXPath implements Path
{
    private final Map<String, String> namespaceMap;
    private String path;
    private String contextVar;
    private String defaultNS;
    
    public SaxonXPath(final String path, final String contextVar, final Map<String, String> namespaceMap) {
        this.namespaceMap = new HashMap<String, String>();
        this.path = path;
        this.contextVar = contextVar;
        this.defaultNS = namespaceMap.get("$xmlbeans!default_uri");
        this.namespaceMap.putAll(namespaceMap);
        this.namespaceMap.remove("$xmlbeans!default_uri");
    }
    
    @Override
    public XPathEngine execute(final Cur c, final XmlOptions options) {
        return new SaxonXPathEngine(this, c);
    }
    
    public List selectNodes(final Object node) {
        try {
            final Node contextNode = (Node)node;
            final Configuration config = new Configuration();
            final IndependentContext sc = new IndependentContext(config);
            if (this.defaultNS != null) {
                sc.setDefaultElementNamespace(this.defaultNS);
            }
            this.namespaceMap.forEach(sc::declareNamespace);
            final NodeInfo contextItem = config.unravel((Source)new DOMSource(contextNode));
            final XPathEvaluator xpe = new XPathEvaluator(config);
            xpe.setStaticContext((XPathStaticContext)sc);
            final XPathVariable thisVar = sc.declareVariable("", this.contextVar);
            final XPathExpression xpath = xpe.createExpression(this.path);
            final XPathDynamicContext dc = xpath.createDynamicContext((Item)null);
            dc.setContextItem((Item)contextItem);
            dc.setVariable(thisVar, (Sequence)contextItem);
            final List<Item> saxonNodes = xpath.evaluate(dc);
            final List<Object> retNodes = new ArrayList<Object>(saxonNodes.size());
            for (final Item o : saxonNodes) {
                if (o instanceof DOMNodeWrapper) {
                    final Node n = getUnderlyingNode((VirtualNode)o);
                    retNodes.add(n);
                }
                else if (o instanceof NodeInfo) {
                    retNodes.add(o.getStringValue());
                }
                else {
                    retNodes.add(SequenceTool.convertToJava(o));
                }
            }
            return retNodes;
        }
        catch (final TransformerException e) {
            throw new RuntimeException(e);
        }
    }
    
    public List selectPath(final Object node) {
        return this.selectNodes(node);
    }
    
    private static Node getUnderlyingNode(final VirtualNode v) {
        Object o;
        for (o = v; o instanceof VirtualNode; o = ((VirtualNode)o).getUnderlyingNode()) {}
        return (Node)o;
    }
}
