// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.params;

import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Element;
import java.util.Iterator;
import java.util.Collection;
import java.util.TreeSet;
import java.util.SortedSet;
import java.util.Set;
import org.w3c.dom.Document;
import org.apache.xml.security.transforms.TransformParam;
import org.apache.xml.security.utils.ElementProxy;

public class InclusiveNamespaces extends ElementProxy implements TransformParam
{
    public static final String _TAG_EC_INCLUSIVENAMESPACES = "InclusiveNamespaces";
    public static final String _ATT_EC_PREFIXLIST = "PrefixList";
    public static final String ExclusiveCanonicalizationNamespace = "http://www.w3.org/2001/10/xml-exc-c14n#";
    
    public InclusiveNamespaces(final Document doc, final String prefixList) {
        this(doc, prefixStr2Set(prefixList));
    }
    
    public InclusiveNamespaces(final Document doc, final Set<String> prefixes) {
        super(doc);
        SortedSet<String> prefixList = null;
        if (prefixes instanceof SortedSet) {
            prefixList = (SortedSet)prefixes;
        }
        else {
            prefixList = new TreeSet<String>(prefixes);
        }
        final StringBuilder sb = new StringBuilder();
        for (final String prefix : prefixList) {
            if ("xmlns".equals(prefix)) {
                sb.append("#default ");
            }
            else {
                sb.append(prefix);
                sb.append(' ');
            }
        }
        this.setLocalAttribute("PrefixList", sb.toString().trim());
    }
    
    public InclusiveNamespaces(final Element element, final String baseURI) throws XMLSecurityException {
        super(element, baseURI);
    }
    
    public String getInclusiveNamespaces() {
        return this.getLocalAttribute("PrefixList");
    }
    
    public static SortedSet<String> prefixStr2Set(final String inclusiveNamespaces) {
        final SortedSet<String> prefixes = new TreeSet<String>();
        if (inclusiveNamespaces == null || inclusiveNamespaces.length() == 0) {
            return prefixes;
        }
        final String[] split;
        final String[] tokens = split = inclusiveNamespaces.split("\\s");
        for (final String prefix : split) {
            if ("#default".equals(prefix)) {
                prefixes.add("xmlns");
            }
            else {
                prefixes.add(prefix);
            }
        }
        return prefixes;
    }
    
    @Override
    public String getBaseNamespace() {
        return "http://www.w3.org/2001/10/xml-exc-c14n#";
    }
    
    @Override
    public String getBaseLocalName() {
        return "InclusiveNamespaces";
    }
}
