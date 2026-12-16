// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath;

import java.util.ArrayList;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.XmlError;
import org.apache.xmlbeans.impl.common.XMLChar;
import java.util.HashMap;
import java.util.Map;

class XPathCompilationContext
{
    private String _expr;
    private boolean _sawDeepDot;
    private boolean _lastDeepDot;
    private final String _currentNodeVar;
    protected final Map<String, String> _namespaces;
    private final Map<String, String> _externalNamespaces;
    private int _offset;
    private int _line;
    private int _column;
    
    XPathCompilationContext(final Map<String, String> namespaces, final String currentNodeVar) {
        this._namespaces = new HashMap<String, String>();
        this._currentNodeVar = ((currentNodeVar == null) ? "$this" : currentNodeVar);
        this._externalNamespaces = ((namespaces == null) ? new HashMap<String, String>() : namespaces);
    }
    
    XPath compile(final String expr) throws XPath.XPathCompileException {
        this._offset = 0;
        this._line = 1;
        this._column = 1;
        this._expr = expr;
        return this.tokenizeXPath();
    }
    
    int currChar() {
        return this.currChar(0);
    }
    
    int currChar(final int offset) {
        return (this._offset + offset >= this._expr.length()) ? -1 : this._expr.charAt(this._offset + offset);
    }
    
    void advance() {
        if (this._offset < this._expr.length()) {
            final char ch = this._expr.charAt(this._offset);
            ++this._offset;
            ++this._column;
            if (ch == '\r' || ch == '\n') {
                ++this._line;
                this._column = 1;
                if (this._offset + 1 < this._expr.length()) {
                    final char nextCh = this._expr.charAt(this._offset + 1);
                    if ((nextCh == '\r' || nextCh == '\n') && ch != nextCh) {
                        ++this._offset;
                    }
                }
            }
        }
    }
    
    void advance(int count) {
        assert count >= 0;
        while (count-- > 0) {
            this.advance();
        }
    }
    
    boolean isWhitespace() {
        return this.isWhitespace(0);
    }
    
    boolean isWhitespace(final int offset) {
        final int ch = this.currChar(offset);
        return ch == 32 || ch == 9 || ch == 10 || ch == 13;
    }
    
    boolean isNCNameStart() {
        return this.currChar() != -1 && XMLChar.isNCNameStart(this.currChar());
    }
    
    boolean isNCName() {
        return this.currChar() != -1 && XMLChar.isNCName(this.currChar());
    }
    
    boolean startsWith(final String s, final int offset) {
        return this._offset + offset < this._expr.length() && this._expr.startsWith(s, this._offset + offset);
    }
    
    private XPath.XPathCompileException newError(final String msg) {
        final XmlError err = XmlError.forLocation(msg, 0, null, this._line, this._column, this._offset);
        return new XPath.XPathCompileException(err);
    }
    
    String lookupPrefix(final String prefix) throws XPath.XPathCompileException {
        if (this._namespaces.containsKey(prefix)) {
            return this._namespaces.get(prefix);
        }
        if (this._externalNamespaces.containsKey(prefix)) {
            return this._externalNamespaces.get(prefix);
        }
        final String s = (prefix != null) ? prefix : "";
        switch (s) {
            case "xml": {
                return "http://www.w3.org/XML/1998/namespace";
            }
            case "xs": {
                return "http://www.w3.org/2001/XMLSchema";
            }
            case "xsi": {
                return "http://www.w3.org/2001/XMLSchema-instance";
            }
            case "fn": {
                return "http://www.w3.org/2002/11/xquery-functions";
            }
            case "xdt": {
                return "http://www.w3.org/2003/11/xpath-datatypes";
            }
            case "local": {
                return "http://www.w3.org/2003/11/xquery-local-functions";
            }
            default: {
                throw this.newError("Undefined prefix: " + prefix);
            }
        }
    }
    
    private boolean parseWhitespace() {
        boolean sawSpace = false;
        while (this.isWhitespace()) {
            this.advance();
            sawSpace = true;
        }
        return sawSpace;
    }
    
    private boolean tokenize(final String... tokens) {
        int offset = 0;
        for (final String s : tokens) {
            assert s != null && !s.isEmpty();
            while (this.isWhitespace(offset)) {
                ++offset;
            }
            if (!this.startsWith(s, offset)) {
                return false;
            }
            offset += s.length();
        }
        this.advance(offset);
        return true;
    }
    
    private String tokenizeNCName() throws XPath.XPathCompileException {
        this.parseWhitespace();
        if (!this.isNCNameStart()) {
            throw this.newError("Expected non-colonized name");
        }
        final StringBuilder sb = new StringBuilder();
        sb.append((char)this.currChar());
        this.advance();
        while (this.isNCName()) {
            sb.append((char)this.currChar());
            this.advance();
        }
        return sb.toString();
    }
    
    private QName getAnyQName() {
        return new QName("", "");
    }
    
    private QName tokenizeQName() throws XPath.XPathCompileException {
        if (this.tokenize("*")) {
            return this.getAnyQName();
        }
        final String ncName = this.tokenizeNCName();
        if (!this.tokenize(":")) {
            return new QName(this.lookupPrefix(""), ncName);
        }
        return new QName(this.lookupPrefix(ncName), this.tokenize("*") ? "" : this.tokenizeNCName());
    }
    
    private String tokenizeQuotedUri() throws XPath.XPathCompileException {
        char quote;
        if (this.tokenize("\"")) {
            quote = '\"';
        }
        else {
            if (!this.tokenize("'")) {
                throw this.newError("Expected quote (\" or ')");
            }
            quote = '\'';
        }
        final StringBuilder sb = new StringBuilder();
        while (this.currChar() != -1) {
            if (this.currChar() == quote) {
                this.advance();
                if (this.currChar() != quote) {
                    return sb.toString();
                }
            }
            sb.append((char)this.currChar());
            this.advance();
        }
        throw this.newError("Path terminated in URI literal");
    }
    
    private XPathStep addStep(final boolean deep, final boolean attr, final QName name, XPathStep steps) {
        final XPathStep step = new XPathStep(deep, attr, name);
        if (steps == null) {
            return step;
        }
        final XPathStep s = steps;
        while (steps._next != null) {
            steps = steps._next;
        }
        steps._next = step;
        step._prev = steps;
        return s;
    }
    
    private XPathStep tokenizeSteps() throws XPath.XPathCompileException {
        if (this.tokenize("/")) {
            throw this.newError("Absolute paths unsupported");
        }
        boolean deep;
        if (this.tokenize("$", this._currentNodeVar, "//") || this.tokenize(".", "//")) {
            deep = true;
        }
        else if (this.tokenize("$", this._currentNodeVar, "/") || this.tokenize(".", "/")) {
            deep = false;
        }
        else {
            if (this.tokenize("$", this._currentNodeVar) || this.tokenize(".")) {
                return this.addStep(false, false, null, null);
            }
            deep = false;
        }
        XPathStep steps = null;
        boolean deepDot = false;
        while (true) {
            while (!this.tokenize("attribute", "::") && !this.tokenize("@")) {
                if (this.tokenize(".")) {
                    deepDot = (deepDot || deep);
                }
                else {
                    this.tokenize("child", "::");
                    final QName name = this.tokenizeQName();
                    steps = this.addStep(deep, false, name, steps);
                    deep = false;
                }
                if (this.tokenize("//")) {
                    deep = true;
                    deepDot = false;
                }
                else {
                    if (!this.tokenize("/")) {
                        final boolean lastDeepDot = deepDot;
                        this._lastDeepDot = lastDeepDot;
                        if (lastDeepDot) {
                            this._lastDeepDot = true;
                            steps = this.addStep(true, false, this.getAnyQName(), steps);
                        }
                        return this.addStep(false, false, null, steps);
                    }
                    if (!deepDot) {
                        continue;
                    }
                    deep = true;
                }
            }
            steps = this.addStep(deep, true, this.tokenizeQName(), steps);
            continue;
        }
    }
    
    private void computeBacktrack(final XPathStep steps) {
        XPathStep t;
        for (XPathStep s = steps; s != null; s = t) {
            for (t = s._next; t != null && !t._deep; t = t._next) {}
            if (!s._deep) {
                for (XPathStep u = s; u != t; u = u._next) {
                    u._hasBacktrack = true;
                }
            }
            else {
                int n = 0;
                XPathStep u2;
                for (u2 = s; u2 != t && u2._name != null && !u2.isWild() && !u2._attr; u2 = u2._next) {
                    ++n;
                }
                final QName[] pattern = new QName[n + 1];
                final int[] kmp = new int[n + 1];
                XPathStep v = s;
                for (int i = 0; i < n; ++i) {
                    pattern[i] = v._name;
                    v = v._next;
                }
                pattern[n] = this.getAnyQName();
                int i = 0;
                final int[] array = kmp;
                final int n2 = 0;
                final int n3 = -1;
                array[n2] = n3;
                for (int j = n3; i < n; ++i, ++j, kmp[i] = (pattern[i].equals(pattern[j]) ? kmp[j] : j)) {
                    while (j > -1 && !pattern[i].equals(pattern[j])) {
                        j = kmp[j];
                    }
                }
                i = 0;
                for (v = s; v != u2; v = v._next) {
                    v._hasBacktrack = true;
                    v._backtrack = s;
                    for (int j = kmp[i]; j > 0; --j) {
                        v._backtrack = v._backtrack._next;
                    }
                    ++i;
                }
                v = s;
                if (n > 1) {
                    for (int j = kmp[n - 1]; j > 0; --j) {
                        v = v._next;
                    }
                }
                if (u2 != t && u2._attr) {
                    u2._hasBacktrack = true;
                    u2._backtrack = v;
                    u2 = u2._next;
                }
                if (u2 != t && u2._name == null) {
                    u2._hasBacktrack = true;
                    u2._backtrack = v;
                }
                assert s._deep;
                s._hasBacktrack = true;
                s._backtrack = s;
            }
        }
    }
    
    private void tokenizePath(final ArrayList<XPathStep> paths) throws XPath.XPathCompileException {
        this._lastDeepDot = false;
        final XPathStep steps = this.tokenizeSteps();
        this.computeBacktrack(steps);
        paths.add(steps);
        if (this._lastDeepDot) {
            this._sawDeepDot = true;
            XPathStep s = null;
            for (XPathStep t = steps; t != null; t = t._next) {
                final boolean attr = (t._next != null && t._next._next == null) || t._attr;
                s = this.addStep(t._deep, attr, t._name, s);
            }
            this.computeBacktrack(s);
            paths.add(s);
        }
    }
    
    private XPath.Selector tokenizeSelector() throws XPath.XPathCompileException {
        final ArrayList<XPathStep> paths = new ArrayList<XPathStep>();
        this.tokenizePath(paths);
        while (this.tokenize("|")) {
            this.tokenizePath(paths);
        }
        return new XPath.Selector(paths.toArray(new XPathStep[0]));
    }
    
    private XPath tokenizeXPath() throws XPath.XPathCompileException {
        while (true) {
            if (this.tokenize("declare", "namespace")) {
                if (!this.parseWhitespace()) {
                    throw this.newError("Expected prefix after 'declare namespace'");
                }
                final String prefix = this.tokenizeNCName();
                if (!this.tokenize("=")) {
                    throw this.newError("Expected '='");
                }
                final String uri = this.tokenizeQuotedUri();
                if (this._namespaces.containsKey(prefix)) {
                    throw this.newError("Redefinition of namespace prefix: " + prefix);
                }
                this._namespaces.put(prefix, uri);
                if (this._externalNamespaces.containsKey(prefix)) {
                    throw this.newError("Redefinition of namespace prefix: " + prefix);
                }
                this._externalNamespaces.put(prefix, uri);
                if (!this.tokenize(";")) {}
                this._externalNamespaces.put("$xmlbeans!ns_boundary", Integer.toString(this._offset));
            }
            else if (this.tokenize("declare", "default", "element", "namespace")) {
                final String uri2 = this.tokenizeQuotedUri();
                if (this._namespaces.containsKey("")) {
                    throw this.newError("Redefinition of default element namespace");
                }
                this._namespaces.put("", uri2);
                if (this._externalNamespaces.containsKey("$xmlbeans!default_uri")) {
                    throw this.newError("Redefinition of default element namespace : ");
                }
                this._externalNamespaces.put("$xmlbeans!default_uri", uri2);
                if (!this.tokenize(";")) {
                    throw this.newError("Default Namespace declaration must end with ;");
                }
                this._externalNamespaces.put("$xmlbeans!ns_boundary", Integer.toString(this._offset));
            }
            else {
                if (!this._namespaces.containsKey("")) {
                    this._namespaces.put("", "");
                }
                final XPath.Selector selector = this.tokenizeSelector();
                this.parseWhitespace();
                if (this.currChar() != -1) {
                    throw this.newError("Unexpected char '" + (char)this.currChar() + "'");
                }
                return new XPath(selector, this._sawDeepDot);
            }
        }
    }
    
    private void processNonXpathDecls() {
    }
}
