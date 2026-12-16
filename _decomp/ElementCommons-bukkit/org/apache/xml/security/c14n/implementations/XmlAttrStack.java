// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.implementations;

import org.slf4j.LoggerFactory;
import java.net.URI;
import java.util.Iterator;
import java.util.Map;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Collection;
import org.w3c.dom.Attr;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;

class XmlAttrStack
{
    private static final Logger LOG;
    private int currentLevel;
    private int lastlevel;
    private XmlsStackElement cur;
    private final List<XmlsStackElement> levels;
    private final boolean c14n11;
    
    public XmlAttrStack(final boolean c14n11) {
        this.currentLevel = 0;
        this.lastlevel = 0;
        this.levels = new ArrayList<XmlsStackElement>();
        this.c14n11 = c14n11;
    }
    
    void push(final int level) {
        this.currentLevel = level;
        if (this.currentLevel == -1) {
            return;
        }
        this.cur = null;
        while (this.lastlevel >= this.currentLevel) {
            this.levels.remove(this.levels.size() - 1);
            final int newSize = this.levels.size();
            if (newSize == 0) {
                this.lastlevel = 0;
                return;
            }
            this.lastlevel = this.levels.get(newSize - 1).level;
        }
    }
    
    void addXmlnsAttr(final Attr n) {
        if (this.cur == null) {
            this.cur = new XmlsStackElement();
            this.cur.level = this.currentLevel;
            this.levels.add(this.cur);
            this.lastlevel = this.currentLevel;
        }
        this.cur.nodes.add(n);
    }
    
    void getXmlnsAttr(final Collection<Attr> col) {
        int size = this.levels.size() - 1;
        if (this.cur == null) {
            this.cur = new XmlsStackElement();
            this.cur.level = this.currentLevel;
            this.lastlevel = this.currentLevel;
            this.levels.add(this.cur);
        }
        boolean parentRendered = false;
        XmlsStackElement e = null;
        if (size == -1) {
            parentRendered = true;
        }
        else {
            e = this.levels.get(size);
            if (e.rendered && e.level + 1 == this.currentLevel) {
                parentRendered = true;
            }
        }
        if (parentRendered) {
            col.addAll(this.cur.nodes);
            this.cur.rendered = true;
            return;
        }
        final Map<String, Attr> loa = new HashMap<String, Attr>();
        if (this.c14n11) {
            final List<Attr> baseAttrs = new ArrayList<Attr>();
            boolean successiveOmitted = true;
            while (size >= 0) {
                e = this.levels.get(size);
                if (e.rendered) {
                    successiveOmitted = false;
                }
                final Iterator<Attr> it = e.nodes.iterator();
                while (it.hasNext() && successiveOmitted) {
                    final Attr n = it.next();
                    if ("base".equals(n.getLocalName()) && !e.rendered) {
                        baseAttrs.add(n);
                    }
                    else {
                        if (loa.containsKey(n.getName())) {
                            continue;
                        }
                        loa.put(n.getName(), n);
                    }
                }
                --size;
            }
            if (!baseAttrs.isEmpty()) {
                Iterator<Attr> it = col.iterator();
                String base = null;
                Attr baseAttr = null;
                while (it.hasNext()) {
                    final Attr n2 = it.next();
                    if ("base".equals(n2.getLocalName())) {
                        base = n2.getValue();
                        baseAttr = n2;
                        break;
                    }
                }
                it = baseAttrs.iterator();
                while (it.hasNext()) {
                    final Attr n2 = it.next();
                    if (base == null) {
                        base = n2.getValue();
                        baseAttr = n2;
                    }
                    else {
                        try {
                            base = joinURI(n2.getValue(), base);
                        }
                        catch (final URISyntaxException ue) {
                            XmlAttrStack.LOG.debug(ue.getMessage(), (Throwable)ue);
                        }
                    }
                }
                if (base != null && base.length() != 0) {
                    baseAttr.setValue(base);
                    col.add(baseAttr);
                }
            }
        }
        else {
            while (size >= 0) {
                e = this.levels.get(size);
                for (final Attr n3 : e.nodes) {
                    if (!loa.containsKey(n3.getName())) {
                        loa.put(n3.getName(), n3);
                    }
                }
                --size;
            }
        }
        this.cur.rendered = true;
        col.addAll(loa.values());
    }
    
    private static String joinURI(String baseURI, final String relativeURI) throws URISyntaxException {
        String bscheme = null;
        String bauthority = null;
        String bpath = "";
        String bquery = null;
        if (baseURI != null) {
            if (baseURI.endsWith("..")) {
                baseURI += "/";
            }
            final URI base = new URI(baseURI);
            bscheme = base.getScheme();
            bauthority = base.getAuthority();
            bpath = base.getPath();
            bquery = base.getQuery();
        }
        final URI r = new URI(relativeURI);
        String rscheme = r.getScheme();
        final String rauthority = r.getAuthority();
        final String rpath = r.getPath();
        final String rquery = r.getQuery();
        if (rscheme != null && rscheme.equals(bscheme)) {
            rscheme = null;
        }
        String tscheme;
        String tauthority;
        String tpath;
        String tquery;
        if (rscheme != null) {
            tscheme = rscheme;
            tauthority = rauthority;
            tpath = removeDotSegments(rpath);
            tquery = rquery;
        }
        else {
            if (rauthority != null) {
                tauthority = rauthority;
                tpath = removeDotSegments(rpath);
                tquery = rquery;
            }
            else {
                if (rpath.length() == 0) {
                    tpath = bpath;
                    if (rquery != null) {
                        tquery = rquery;
                    }
                    else {
                        tquery = bquery;
                    }
                }
                else {
                    if (rpath.charAt(0) == '/') {
                        tpath = removeDotSegments(rpath);
                    }
                    else {
                        if (bauthority != null && bpath.length() == 0) {
                            tpath = "/" + rpath;
                        }
                        else {
                            final int last = bpath.lastIndexOf(47);
                            if (last == -1) {
                                tpath = rpath;
                            }
                            else {
                                tpath = bpath.substring(0, last + 1) + rpath;
                            }
                        }
                        tpath = removeDotSegments(tpath);
                    }
                    tquery = rquery;
                }
                tauthority = bauthority;
            }
            tscheme = bscheme;
        }
        return new URI(tscheme, tauthority, tpath, tquery, null).toString();
    }
    
    private static String removeDotSegments(final String path) {
        XmlAttrStack.LOG.debug("STEP OUTPUT BUFFER\t\tINPUT BUFFER");
        String input;
        for (input = path; input.indexOf("//") > -1; input = input.replaceAll("//", "/")) {}
        StringBuilder output = new StringBuilder();
        if (input.charAt(0) == '/') {
            output.append('/');
            input = input.substring(1);
        }
        printStep("1 ", output.toString(), input);
        while (input.length() != 0) {
            if (input.startsWith("./")) {
                input = input.substring(2);
                printStep("2A", output.toString(), input);
            }
            else if (input.startsWith("../")) {
                input = input.substring(3);
                if (!"/".equals(output.toString())) {
                    output.append("../");
                }
                printStep("2A", output.toString(), input);
            }
            else if (input.startsWith("/./")) {
                input = input.substring(2);
                printStep("2B", output.toString(), input);
            }
            else if ("/.".equals(input)) {
                input = input.replaceFirst("/.", "/");
                printStep("2B", output.toString(), input);
            }
            else if (input.startsWith("/../")) {
                input = input.substring(3);
                if (output.length() == 0) {
                    output.append('/');
                }
                else if (output.toString().endsWith("../")) {
                    output.append("..");
                }
                else if (output.toString().endsWith("..")) {
                    output.append("/..");
                }
                else {
                    final int index = output.lastIndexOf("/");
                    if (index == -1) {
                        output = new StringBuilder();
                        if (input.charAt(0) == '/') {
                            input = input.substring(1);
                        }
                    }
                    else {
                        output = output.delete(index, output.length());
                    }
                }
                printStep("2C", output.toString(), input);
            }
            else if ("/..".equals(input)) {
                input = input.replaceFirst("/..", "/");
                if (output.length() == 0) {
                    output.append('/');
                }
                else if (output.toString().endsWith("../")) {
                    output.append("..");
                }
                else if (output.toString().endsWith("..")) {
                    output.append("/..");
                }
                else {
                    final int index = output.lastIndexOf("/");
                    if (index == -1) {
                        output = new StringBuilder();
                        if (input.charAt(0) == '/') {
                            input = input.substring(1);
                        }
                    }
                    else {
                        output = output.delete(index, output.length());
                    }
                }
                printStep("2C", output.toString(), input);
            }
            else if (".".equals(input)) {
                input = "";
                printStep("2D", output.toString(), input);
            }
            else if ("..".equals(input)) {
                if (!"/".equals(output.toString())) {
                    output.append("..");
                }
                input = "";
                printStep("2D", output.toString(), input);
            }
            else {
                int end = -1;
                int begin = input.indexOf(47);
                if (begin == 0) {
                    end = input.indexOf(47, 1);
                }
                else {
                    end = begin;
                    begin = 0;
                }
                String segment;
                if (end == -1) {
                    segment = input.substring(begin);
                    input = "";
                }
                else {
                    segment = input.substring(begin, end);
                    input = input.substring(end);
                }
                output.append(segment);
                printStep("2E", output.toString(), input);
            }
        }
        if (output.toString().endsWith("..")) {
            output.append('/');
            printStep("3 ", output.toString(), input);
        }
        return output.toString();
    }
    
    private static void printStep(final String step, final String output, final String input) {
        if (XmlAttrStack.LOG.isDebugEnabled()) {
            XmlAttrStack.LOG.debug(" " + step + ":   " + output);
            if (output.length() == 0) {
                XmlAttrStack.LOG.debug("\t\t\t\t" + input);
            }
            else {
                XmlAttrStack.LOG.debug("\t\t\t" + input);
            }
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XmlAttrStack.class);
    }
    
    private static class XmlsStackElement
    {
        int level;
        boolean rendered;
        final List<Attr> nodes;
        
        private XmlsStackElement() {
            this.rendered = false;
            this.nodes = new ArrayList<Attr>();
        }
    }
}
