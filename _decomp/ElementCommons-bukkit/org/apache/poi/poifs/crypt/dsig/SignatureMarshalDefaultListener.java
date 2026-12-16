// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.dsig;

import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.traversal.NodeIterator;
import org.w3c.dom.traversal.NodeFilter;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import java.util.Map;
import org.w3c.dom.Element;
import java.util.HashMap;
import org.w3c.dom.traversal.DocumentTraversal;
import org.w3c.dom.events.EventListener;
import org.w3c.dom.events.EventTarget;
import org.w3c.dom.Document;
import java.util.Collection;
import java.util.HashSet;
import java.util.Arrays;
import java.util.Set;

public class SignatureMarshalDefaultListener implements SignatureMarshalListener
{
    private static final String OBJECT_TAG = "Object";
    private final Set<String> IGNORE_NS;
    
    public SignatureMarshalDefaultListener() {
        this.IGNORE_NS = new HashSet<String>(Arrays.asList(null, "http://www.w3.org/2000/xmlns/", "http://www.w3.org/2000/09/xmldsig#"));
    }
    
    @Override
    public void handleElement(final SignatureInfo signatureInfo, final Document doc, final EventTarget target, final EventListener parentListener) {
        final DocumentTraversal traversal = (DocumentTraversal)doc;
        final Map<String, String> prefixCfg = signatureInfo.getSignatureConfig().getNamespacePrefixes();
        final Map<String, String> prefixUsed = new HashMap<String, String>();
        final NodeList nl = doc.getElementsByTagName("Object");
        for (int objLen = nl.getLength(), i = 0; i < objLen; ++i) {
            final Element objNode = (Element)nl.item(i);
            this.getAllNamespaces(traversal, objNode, prefixCfg, prefixUsed);
            prefixUsed.forEach((ns, prefix) -> objNode.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:" + prefix, ns));
        }
    }
    
    private void getAllNamespaces(final DocumentTraversal traversal, final Element objNode, final Map<String, String> prefixCfg, final Map<String, String> prefixUsed) {
        prefixUsed.clear();
        final NodeIterator iter = traversal.createNodeIterator(objNode, 1, null, false);
        try {
            Element node;
            while ((node = (Element)iter.nextNode()) != null) {
                this.setPrefix(node, prefixCfg, prefixUsed);
                final NamedNodeMap nnm = node.getAttributes();
                for (int nnmLen = nnm.getLength(), j = 0; j < nnmLen; ++j) {
                    this.setPrefix(nnm.item(j), prefixCfg, prefixUsed);
                }
            }
        }
        finally {
            iter.detach();
        }
    }
    
    private void setPrefix(final Node node, final Map<String, String> prefixCfg, final Map<String, String> prefixUsed) {
        final String ns = node.getNamespaceURI();
        final String prefix = prefixCfg.get(ns);
        if (!this.IGNORE_NS.contains(prefix)) {
            node.setPrefix(prefix);
            prefixUsed.put(ns, prefix);
        }
    }
}
