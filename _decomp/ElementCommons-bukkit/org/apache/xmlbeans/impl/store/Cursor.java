// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import java.util.function.Supplier;
import org.apache.xmlbeans.impl.common.GlobalLock;
import java.util.Collection;
import org.apache.xmlbeans.XmlObject;
import java.util.Map;
import org.apache.xmlbeans.impl.xpath.XPathFactory;
import java.io.FileOutputStream;
import org.apache.xmlbeans.XmlDocumentProperties;
import org.xml.sax.SAXException;
import org.xml.sax.ext.LexicalHandler;
import org.xml.sax.ContentHandler;
import java.io.Writer;
import java.io.OutputStream;
import java.io.IOException;
import java.io.File;
import java.io.Reader;
import java.io.InputStream;
import org.w3c.dom.Node;
import org.apache.xmlbeans.XmlOptions;
import javax.xml.stream.XMLStreamReader;
import org.apache.xmlbeans.impl.common.XMLChar;
import javax.xml.namespace.QName;
import java.io.PrintStream;
import org.apache.xmlbeans.impl.xpath.XPathEngine;
import org.apache.xmlbeans.XmlCursor;

public final class Cursor implements XmlCursor, Locale.ChangeListener
{
    static final int ROOT = 1;
    static final int ELEM = 2;
    static final int ATTR = 3;
    static final int COMMENT = 4;
    static final int PROCINST = 5;
    static final int TEXT = 0;
    private Cur _cur;
    private XPathEngine _pathEngine;
    private int _currentSelection;
    private Locale.ChangeListener _nextChangeListener;
    private static final int MOVE_XML = 0;
    private static final int COPY_XML = 1;
    private static final int MOVE_XML_CONTENTS = 2;
    private static final int COPY_XML_CONTENTS = 3;
    private static final int MOVE_CHARS = 4;
    private static final int COPY_CHARS = 5;
    
    Cursor(final Xobj x, final int p) {
        (this._cur = x._locale.weakCur(this)).moveTo(x, p);
        this._currentSelection = -1;
    }
    
    public Cursor(final Cur c) {
        this(c._xobj, c._pos);
    }
    
    private static boolean isValid(final Cur c) {
        if (c.kind() <= 0) {
            c.push();
            if (c.toParentRaw()) {
                final int pk = c.kind();
                if (pk == 4 || pk == 5 || pk == 3) {
                    return false;
                }
            }
            c.pop();
        }
        return true;
    }
    
    private boolean isValid() {
        return isValid(this._cur);
    }
    
    Locale locale() {
        return this._cur._locale;
    }
    
    Cur tempCur() {
        return this._cur.tempCur();
    }
    
    public void dump(final PrintStream o) {
        this._cur.dump(o);
    }
    
    static void validateLocalName(final QName name) {
        if (name == null) {
            throw new IllegalArgumentException("QName is null");
        }
        validateLocalName(name.getLocalPart());
    }
    
    static void validateLocalName(final String name) {
        if (name == null) {
            throw new IllegalArgumentException("Name is null");
        }
        if (name.length() == 0) {
            throw new IllegalArgumentException("Name is empty");
        }
        if (!XMLChar.isValidNCName(name)) {
            throw new IllegalArgumentException("Name is not valid");
        }
    }
    
    static void validatePrefix(final String name) {
        if (name == null) {
            throw new IllegalArgumentException("Prefix is null");
        }
        if (name.length() == 0) {
            throw new IllegalArgumentException("Prefix is empty");
        }
        if (Locale.beginsWithXml(name)) {
            throw new IllegalArgumentException("Prefix begins with 'xml'");
        }
        if (!XMLChar.isValidNCName(name)) {
            throw new IllegalArgumentException("Prefix is not valid");
        }
    }
    
    private static void complain(final String msg) {
        throw new IllegalArgumentException(msg);
    }
    
    private void checkInsertionValidity(final Cur that) {
        final int thatKind = that.kind();
        if (thatKind < 0) {
            complain("Can't move/copy/insert an end token.");
        }
        if (thatKind == 1) {
            complain("Can't move/copy/insert a whole document.");
        }
        final int thisKind = this._cur.kind();
        if (thisKind == 1) {
            complain("Can't insert before the start of the document.");
        }
        if (thatKind == 3) {
            this._cur.push();
            this._cur.prevWithAttrs();
            final int pk = this._cur.kind();
            this._cur.pop();
            if (pk != 2 && pk != 1 && pk != -3) {
                complain("Can only insert attributes before other attributes or after containers.");
            }
        }
        if (thisKind == 3 && thatKind != 3) {
            complain("Can only insert attributes before other attributes or after containers.");
        }
    }
    
    private void insertNode(final Cur that, final String text) {
        assert !that.isRoot();
        assert that.isNode();
        assert isValid(that);
        assert this.isValid();
        if (text != null && text.length() > 0) {
            that.next();
            that.insertString(text);
            that.toParent();
        }
        this.checkInsertionValidity(that);
        that.moveNode(this._cur);
        this._cur.toEnd();
        this._cur.nextWithAttrs();
    }
    
    public void _dispose() {
        this._cur.release();
        this._cur = null;
    }
    
    public XmlCursor _newCursor() {
        return new Cursor(this._cur);
    }
    
    public QName _getName() {
        switch (this._cur.kind()) {
            case 3: {
                if (this._cur.isXmlns()) {
                    return this._cur._locale.makeQNameNoCheck(this._cur.getXmlnsUri(), this._cur.getXmlnsPrefix());
                }
                return this._cur.getName();
            }
            case 2:
            case 5: {
                return this._cur.getName();
            }
            default: {
                return null;
            }
        }
    }
    
    public void _setName(final QName name) {
        if (name == null) {
            throw new IllegalArgumentException("Name is null");
        }
        switch (this._cur.kind()) {
            case 2:
            case 3: {
                validateLocalName(name.getLocalPart());
                break;
            }
            case 5: {
                validatePrefix(name.getLocalPart());
                if (name.getNamespaceURI().length() > 0) {
                    throw new IllegalArgumentException("Procinst name must have no URI");
                }
                if (name.getPrefix().length() > 0) {
                    throw new IllegalArgumentException("Procinst name must have no prefix");
                }
                break;
            }
            default: {
                throw new IllegalStateException("Can set name on element, atrtribute and procinst only");
            }
        }
        this._cur.setName(name);
    }
    
    public TokenType _currentTokenType() {
        assert this.isValid();
        switch (this._cur.kind()) {
            case 1: {
                return TokenType.STARTDOC;
            }
            case -1: {
                return TokenType.ENDDOC;
            }
            case 2: {
                return TokenType.START;
            }
            case -2: {
                return TokenType.END;
            }
            case 0: {
                return TokenType.TEXT;
            }
            case 3: {
                return this._cur.isXmlns() ? TokenType.NAMESPACE : TokenType.ATTR;
            }
            case 4: {
                return TokenType.COMMENT;
            }
            case 5: {
                return TokenType.PROCINST;
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
    
    public boolean _isStartdoc() {
        assert this.isValid();
        return this._cur.isRoot();
    }
    
    public boolean _isEnddoc() {
        assert this.isValid();
        return this._cur.isEndRoot();
    }
    
    public boolean _isStart() {
        assert this.isValid();
        return this._cur.isElem();
    }
    
    public boolean _isEnd() {
        assert this.isValid();
        return this._cur.isEnd();
    }
    
    public boolean _isText() {
        assert this.isValid();
        return this._cur.isText();
    }
    
    public boolean _isAttr() {
        assert this.isValid();
        return this._cur.isNormalAttr();
    }
    
    public boolean _isNamespace() {
        assert this.isValid();
        return this._cur.isXmlns();
    }
    
    public boolean _isComment() {
        assert this.isValid();
        return this._cur.isComment();
    }
    
    public boolean _isProcinst() {
        assert this.isValid();
        return this._cur.isProcinst();
    }
    
    public boolean _isContainer() {
        assert this.isValid();
        return this._cur.isContainer();
    }
    
    public boolean _isFinish() {
        assert this.isValid();
        return this._cur.isFinish();
    }
    
    public boolean _isAnyAttr() {
        assert this.isValid();
        return this._cur.isAttr();
    }
    
    public TokenType _toNextToken() {
        assert this.isValid();
        switch (this._cur.kind()) {
            case 1:
            case 2: {
                if (!this._cur.toFirstAttr()) {
                    this._cur.next();
                    break;
                }
                break;
            }
            case 3: {
                if (!this._cur.toNextSibling()) {
                    this._cur.toParent();
                    this._cur.next();
                    break;
                }
                break;
            }
            case 4:
            case 5: {
                this._cur.skip();
                break;
            }
            default: {
                if (!this._cur.next()) {
                    return TokenType.NONE;
                }
                break;
            }
        }
        return this._currentTokenType();
    }
    
    public TokenType _toPrevToken() {
        assert this.isValid();
        final boolean wasText = this._cur.isText();
        if (!this._cur.prev()) {
            assert this._cur.isRoot() || this._cur.isAttr();
            if (this._cur.isRoot()) {
                return TokenType.NONE;
            }
            this._cur.toParent();
        }
        else {
            final int k = this._cur.kind();
            if (k == -4 || k == -5 || k == -3) {
                this._cur.toParent();
            }
            else if (this._cur.isContainer()) {
                this._cur.toLastAttr();
            }
            else if (wasText && this._cur.isText()) {
                return this._toPrevToken();
            }
        }
        return this._currentTokenType();
    }
    
    public Object _monitor() {
        return this._cur._locale;
    }
    
    public boolean _toParent() {
        final Cur c = this._cur.tempCur();
        if (!c.toParent()) {
            return false;
        }
        this._cur.moveToCur(c);
        c.release();
        return true;
    }
    
    public ChangeStamp _getDocChangeStamp() {
        return new ChangeStampImpl(this._cur._locale);
    }
    
    public XMLStreamReader _newXMLStreamReader() {
        return this._newXMLStreamReader(null);
    }
    
    public Node _newDomNode() {
        return this._newDomNode(null);
    }
    
    public InputStream _newInputStream() {
        return this._newInputStream(null);
    }
    
    public String _xmlText() {
        return this._xmlText(null);
    }
    
    public Reader _newReader() {
        return this._newReader(null);
    }
    
    public void _save(final File file) throws IOException {
        this._save(file, null);
    }
    
    public void _save(final OutputStream os) throws IOException {
        this._save(os, null);
    }
    
    public void _save(final Writer w) throws IOException {
        this._save(w, null);
    }
    
    public void _save(final ContentHandler ch, final LexicalHandler lh) throws SAXException {
        this._save(ch, lh, null);
    }
    
    public XmlDocumentProperties _documentProperties() {
        return Locale.getDocProps(this._cur, true);
    }
    
    public XMLStreamReader _newXMLStreamReader(final XmlOptions options) {
        return Jsr173.newXmlStreamReader(this._cur, options);
    }
    
    public String _xmlText(final XmlOptions options) {
        assert this.isValid();
        return new Saver.TextSaver(this._cur, options, null).saveToString();
    }
    
    public InputStream _newInputStream(final XmlOptions options) {
        return new Saver.InputStreamSaver(this._cur, options);
    }
    
    public Reader _newReader(final XmlOptions options) {
        return new Saver.TextReader(this._cur, options);
    }
    
    public void _save(final ContentHandler ch, final LexicalHandler lh, final XmlOptions options) throws SAXException {
        new Saver.SaxSaver(this._cur, options, ch, lh);
    }
    
    public void _save(final File file, final XmlOptions options) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("Null file specified");
        }
        try (final OutputStream os = new FileOutputStream(file)) {
            this._save(os, options);
        }
    }
    
    public void _save(final OutputStream os, final XmlOptions options) throws IOException {
        if (os == null) {
            throw new IllegalArgumentException("Null OutputStream specified");
        }
        try (final InputStream is = this._newInputStream(options)) {
            final byte[] bytes = new byte[8192];
            while (true) {
                final int n = is.read(bytes);
                if (n < 0) {
                    break;
                }
                os.write(bytes, 0, n);
            }
        }
    }
    
    public void _save(final Writer w, final XmlOptions options) throws IOException {
        if (w == null) {
            throw new IllegalArgumentException("Null Writer specified");
        }
        if (options != null && options.isSaveOptimizeForSpeed()) {
            Saver.OptimizedForSpeedSaver.save(this._cur, w);
            return;
        }
        try (final Reader r = this._newReader(options)) {
            final char[] chars = new char[8192];
            while (true) {
                final int n = r.read(chars);
                if (n < 0) {
                    break;
                }
                w.write(chars, 0, n);
            }
        }
    }
    
    public Node _getDomNode() {
        return (Node)this._cur.getDom();
    }
    
    private boolean isDomFragment() {
        if (!this.isStartdoc()) {
            return true;
        }
        boolean seenElement = false;
        final XmlCursor c = this.newCursor();
        int token = c.toNextToken().intValue();
        try {
        Label_0193:
            while (true) {
                switch (token) {
                    case 3: {
                        if (seenElement) {
                            return true;
                        }
                        seenElement = true;
                        token = c.toEndToken().intValue();
                        continue;
                    }
                    case 5: {
                        if (!Locale.isWhiteSpace(c.getChars())) {
                            return true;
                        }
                        token = c.toNextToken().intValue();
                        continue;
                    }
                    case 0:
                    case 2: {
                        break Label_0193;
                    }
                    case 6:
                    case 7: {
                        return true;
                    }
                    case 4:
                    case 8:
                    case 9: {
                        token = c.toNextToken().intValue();
                        continue;
                    }
                    case 1: {
                        assert false;
                        break Label_0193;
                    }
                }
            }
        }
        finally {
            c.dispose();
        }
        return !seenElement;
    }
    
    public Node _newDomNode(XmlOptions options) {
        if (options != null && options.isSaveInner()) {
            options = new XmlOptions(options);
            options.setSaveInner(false);
        }
        return new DomSaver(this._cur, this.isDomFragment(), options).saveDom();
    }
    
    public boolean _toCursor(final Cursor other) {
        assert this._cur._locale == other._cur._locale;
        this._cur.moveToCur(other._cur);
        return true;
    }
    
    public void _push() {
        this._cur.push();
    }
    
    public boolean _pop() {
        return this._cur.pop();
    }
    
    @Override
    public void notifyChange() {
        if (this._cur != null) {
            this._getSelectionCount();
        }
    }
    
    @Override
    public void setNextChangeListener(final Locale.ChangeListener listener) {
        this._nextChangeListener = listener;
    }
    
    @Override
    public Locale.ChangeListener getNextChangeListener() {
        return this._nextChangeListener;
    }
    
    public void _selectPath(final String path) {
        this._selectPath(path, null);
    }
    
    public void _selectPath(final String pathExpr, final XmlOptions options) {
        this._clearSelections();
        assert this._pathEngine == null;
        this._pathEngine = XPathFactory.getCompiledPath(pathExpr, options).execute(this._cur, options);
        this._cur._locale.registerForChange(this);
    }
    
    public boolean _hasNextSelection() {
        final int curr = this._currentSelection;
        this.push();
        try {
            return this._toNextSelection();
        }
        finally {
            this._currentSelection = curr;
            this.pop();
        }
    }
    
    public boolean _toNextSelection() {
        return this._toSelection(this._currentSelection + 1);
    }
    
    public boolean _toSelection(final int i) {
        if (i < 0) {
            return false;
        }
        while (i >= this._cur.selectionCount()) {
            if (this._pathEngine == null) {
                return false;
            }
            if (!this._pathEngine.next(this._cur)) {
                this._pathEngine.release();
                this._pathEngine = null;
                return false;
            }
        }
        this._cur.moveToSelection(this._currentSelection = i);
        return true;
    }
    
    public int _getSelectionCount() {
        this._toSelection(Integer.MAX_VALUE);
        return this._cur.selectionCount();
    }
    
    public void _addToSelection() {
        this._toSelection(Integer.MAX_VALUE);
        this._cur.addToSelection();
    }
    
    public void _clearSelections() {
        if (this._pathEngine != null) {
            this._pathEngine.release();
            this._pathEngine = null;
        }
        this._cur.clearSelection();
        this._currentSelection = -1;
    }
    
    public String _namespaceForPrefix(final String prefix) {
        if (!this._cur.isContainer()) {
            throw new IllegalStateException("Not on a container");
        }
        return this._cur.namespaceForPrefix(prefix, true);
    }
    
    public String _prefixForNamespace(final String ns) {
        if (ns == null || ns.length() == 0) {
            throw new IllegalArgumentException("Must specify a namespace");
        }
        return this._cur.prefixForNamespace(ns, null, true);
    }
    
    public void _getAllNamespaces(final Map<String, String> addToThis) {
        if (!this._cur.isContainer()) {
            throw new IllegalStateException("Not on a container");
        }
        if (addToThis != null) {
            Locale.getAllNamespaces(this._cur, addToThis);
        }
    }
    
    public XmlObject _getObject() {
        return this._cur.getObject();
    }
    
    public TokenType _prevTokenType() {
        this._cur.push();
        final TokenType tt = this._toPrevToken();
        this._cur.pop();
        return tt;
    }
    
    public boolean _hasNextToken() {
        return this._cur._pos != -1 || this._cur._xobj.kind() != 1;
    }
    
    public boolean _hasPrevToken() {
        return this._cur.kind() != 1;
    }
    
    public TokenType _toFirstContentToken() {
        if (!this._cur.isContainer()) {
            return TokenType.NONE;
        }
        this._cur.next();
        return this.currentTokenType();
    }
    
    public TokenType _toEndToken() {
        if (!this._cur.isContainer()) {
            return TokenType.NONE;
        }
        this._cur.toEnd();
        return this.currentTokenType();
    }
    
    public boolean _toChild(final String local) {
        return this._toChild(null, local);
    }
    
    public boolean _toChild(final QName name) {
        return this._toChild(name, 0);
    }
    
    public boolean _toChild(final int index) {
        return this._toChild(null, index);
    }
    
    public boolean _toChild(final String uri, final String local) {
        validateLocalName(local);
        return this._toChild(this._cur._locale.makeQName(uri, local), 0);
    }
    
    public boolean _toChild(final QName name, final int index) {
        return Locale.toChild(this._cur, name, index);
    }
    
    public int _toNextChar(final int maxCharacterCount) {
        return this._cur.nextChars(maxCharacterCount);
    }
    
    public int _toPrevChar(final int maxCharacterCount) {
        return this._cur.prevChars(maxCharacterCount);
    }
    
    public boolean _toPrevSibling() {
        return Locale.toPrevSiblingElement(this._cur);
    }
    
    public boolean _toLastChild() {
        return Locale.toLastChildElement(this._cur);
    }
    
    public boolean _toFirstChild() {
        return Locale.toFirstChildElement(this._cur);
    }
    
    public boolean _toNextSibling(final String name) {
        return this._toNextSibling(new QName(name));
    }
    
    public boolean _toNextSibling(final String uri, final String local) {
        validateLocalName(local);
        return this._toNextSibling(this._cur._locale._qnameFactory.getQName(uri, local));
    }
    
    public boolean _toNextSibling(final QName name) {
        this._cur.push();
        while (this.___toNextSibling()) {
            if (this._cur.getName().equals(name)) {
                this._cur.popButStay();
                return true;
            }
        }
        this._cur.pop();
        return false;
    }
    
    public boolean _toFirstAttribute() {
        return this._cur.isContainer() && Locale.toFirstNormalAttr(this._cur);
    }
    
    public boolean _toLastAttribute() {
        if (this._cur.isContainer()) {
            this._cur.push();
            this._cur.push();
            boolean foundAttr = false;
            while (this._cur.toNextAttr()) {
                if (this._cur.isNormalAttr()) {
                    this._cur.popButStay();
                    this._cur.push();
                    foundAttr = true;
                }
            }
            this._cur.pop();
            if (foundAttr) {
                this._cur.popButStay();
                return true;
            }
            this._cur.pop();
        }
        return false;
    }
    
    public boolean _toNextAttribute() {
        return this._cur.isAttr() && Locale.toNextNormalAttr(this._cur);
    }
    
    public boolean _toPrevAttribute() {
        return this._cur.isAttr() && Locale.toPrevNormalAttr(this._cur);
    }
    
    public String _getAttributeText(final QName attrName) {
        if (attrName == null) {
            throw new IllegalArgumentException("Attr name is null");
        }
        if (!this._cur.isContainer()) {
            return null;
        }
        return this._cur.getAttrValue(attrName);
    }
    
    public boolean _setAttributeText(final QName attrName, final String value) {
        if (attrName == null) {
            throw new IllegalArgumentException("Attr name is null");
        }
        validateLocalName(attrName.getLocalPart());
        if (!this._cur.isContainer()) {
            return false;
        }
        this._cur.setAttrValue(attrName, value);
        return true;
    }
    
    public boolean _removeAttribute(final QName attrName) {
        if (attrName == null) {
            throw new IllegalArgumentException("Attr name is null");
        }
        return this._cur.isContainer() && this._cur.removeAttr(attrName);
    }
    
    public String _getTextValue() {
        if (this._cur.isText()) {
            return this._getChars();
        }
        if (!this._cur.isNode()) {
            throw new IllegalStateException("Can't get text value, current token can have no text value");
        }
        return this._cur.hasChildren() ? Locale.getTextValue(this._cur) : this._cur.getValueAsString();
    }
    
    public int _getTextValue(final char[] chars, final int offset, int max) {
        if (this._cur.isText()) {
            return this._getChars(chars, offset, max);
        }
        if (chars == null) {
            throw new IllegalArgumentException("char buffer is null");
        }
        if (offset < 0) {
            throw new IllegalArgumentException("offset < 0");
        }
        if (offset >= chars.length) {
            throw new IllegalArgumentException("offset off end");
        }
        if (max < 0) {
            max = Integer.MAX_VALUE;
        }
        if (offset + max > chars.length) {
            max = chars.length - offset;
        }
        if (!this._cur.isNode()) {
            throw new IllegalStateException("Can't get text value, current token can have no text value");
        }
        if (this._cur.hasChildren()) {
            return Locale.getTextValue(this._cur, 1, chars, offset, max);
        }
        final Object src = this._cur.getFirstChars();
        if (this._cur._cchSrc > max) {
            this._cur._cchSrc = max;
        }
        if (this._cur._cchSrc <= 0) {
            return 0;
        }
        CharUtil.getChars(chars, offset, src, this._cur._offSrc, this._cur._cchSrc);
        return this._cur._cchSrc;
    }
    
    private void setTextValue(final Object src, final int off, final int cch) {
        if (!this._cur.isNode()) {
            throw new IllegalStateException("Can't set text value, current token can have no text value");
        }
        this._cur.moveNodeContents(null, false);
        this._cur.next();
        this._cur.insertChars(src, off, cch);
        this._cur.toParent();
    }
    
    public void _setTextValue(String text) {
        if (text == null) {
            text = "";
        }
        this.setTextValue(text, 0, text.length());
    }
    
    public void _setTextValue(final char[] sourceChars, final int offset, int length) {
        if (length < 0) {
            throw new IndexOutOfBoundsException("setTextValue: length < 0");
        }
        if (sourceChars == null) {
            if (length > 0) {
                throw new IllegalArgumentException("setTextValue: sourceChars == null");
            }
            this.setTextValue(null, 0, 0);
        }
        else {
            if (offset < 0 || offset >= sourceChars.length) {
                throw new IndexOutOfBoundsException("setTextValue: offset out of bounds");
            }
            if (offset + length > sourceChars.length) {
                length = sourceChars.length - offset;
            }
            final CharUtil cu = this._cur._locale.getCharUtil();
            this.setTextValue(cu.saveChars(sourceChars, offset, length), cu._offSrc, cu._cchSrc);
        }
    }
    
    public String _getChars() {
        return this._cur.getCharsAsString();
    }
    
    public int _getChars(final char[] buf, final int off, int cch) {
        final int cchRight = this._cur.cchRight();
        if (cch < 0 || cch > cchRight) {
            cch = cchRight;
        }
        if (buf == null || off >= buf.length) {
            return 0;
        }
        if (buf.length - off < cch) {
            cch = buf.length - off;
        }
        final Object src = this._cur.getChars(cch);
        CharUtil.getChars(buf, off, src, this._cur._offSrc, this._cur._cchSrc);
        return this._cur._cchSrc;
    }
    
    public void _toStartDoc() {
        this._cur.toRoot();
    }
    
    public void _toEndDoc() {
        this._toStartDoc();
        this._cur.toEnd();
    }
    
    public int _comparePosition(final Cursor other) {
        final int s = this._cur.comparePosition(other._cur);
        if (s == 2) {
            throw new IllegalArgumentException("Cursors not in same document");
        }
        assert s >= -1 && s <= 1;
        return s;
    }
    
    public boolean _isLeftOf(final Cursor other) {
        return this._comparePosition(other) < 0;
    }
    
    public boolean _isAtSamePositionAs(final Cursor other) {
        return this._cur.isSamePos(other._cur);
    }
    
    public boolean _isRightOf(final Cursor other) {
        return this._comparePosition(other) > 0;
    }
    
    public XmlCursor _execQuery(final String query) {
        return this._execQuery(query, null);
    }
    
    public XmlCursor _execQuery(final String query, final XmlOptions options) {
        this.checkThisCursor();
        return XPathFactory.cursorExecQuery(this._cur, query, options);
    }
    
    public boolean _toBookmark(final XmlBookmark bookmark) {
        if (bookmark == null || !(bookmark._currentMark instanceof Bookmark)) {
            return false;
        }
        final Bookmark m = (Bookmark)bookmark._currentMark;
        if (m._xobj == null || m._xobj._locale != this._cur._locale) {
            return false;
        }
        this._cur.moveTo(m._xobj, m._pos);
        return true;
    }
    
    public XmlBookmark _toNextBookmark(final Object key) {
        if (key == null) {
            return null;
        }
        this._cur.push();
        while (true) {
            int cch;
            if ((cch = this._cur.cchRight()) > 1) {
                this._cur.nextChars(1);
                this._cur.nextChars(((cch = this._cur.firstBookmarkInChars(key, cch - 1)) >= 0) ? cch : -1);
            }
            else if (this._toNextToken().isNone()) {
                this._cur.pop();
                return null;
            }
            final XmlBookmark bm = getBookmark(key, this._cur);
            if (bm != null) {
                this._cur.popButStay();
                return bm;
            }
            if (this._cur.kind() == -1) {
                this._cur.pop();
                return null;
            }
        }
    }
    
    public XmlBookmark _toPrevBookmark(final Object key) {
        if (key == null) {
            return null;
        }
        this._cur.push();
        while (true) {
            int cch;
            if ((cch = this._cur.cchLeft()) > 1) {
                this._cur.prevChars(1);
                this._cur.prevChars(((cch = this._cur.firstBookmarkInCharsLeft(key, cch - 1)) >= 0) ? cch : -1);
            }
            else if (cch == 1) {
                this._cur.prevChars(1);
            }
            else if (this._toPrevToken().isNone()) {
                this._cur.pop();
                return null;
            }
            final XmlBookmark bm = getBookmark(key, this._cur);
            if (bm != null) {
                this._cur.popButStay();
                return bm;
            }
            if (this._cur.kind() == 1) {
                this._cur.pop();
                return null;
            }
        }
    }
    
    public void _setBookmark(final XmlBookmark bookmark) {
        if (bookmark != null) {
            if (bookmark.getKey() == null) {
                throw new IllegalArgumentException("Annotation key is null");
            }
            bookmark._currentMark = this._cur.setBookmark(bookmark.getKey(), bookmark);
        }
    }
    
    static XmlBookmark getBookmark(final Object key, final Cur c) {
        if (key == null) {
            return null;
        }
        final Object bm = c.getBookmark(key);
        return (bm instanceof XmlBookmark) ? ((XmlBookmark)bm) : null;
    }
    
    public XmlBookmark _getBookmark(final Object key) {
        return (key == null) ? null : getBookmark(key, this._cur);
    }
    
    public void _clearBookmark(final Object key) {
        if (key != null) {
            this._cur.setBookmark(key, null);
        }
    }
    
    public void _getAllBookmarkRefs(final Collection listToFill) {
        if (listToFill != null) {
            for (Bookmark b = this._cur._xobj._bookmarks; b != null; b = b._next) {
                if (b._value instanceof XmlBookmark) {
                    listToFill.add(b._value);
                }
            }
        }
    }
    
    public boolean _removeXml() {
        if (this._cur.isRoot()) {
            throw new IllegalStateException("Can't remove a whole document.");
        }
        if (this._cur.isFinish()) {
            return false;
        }
        assert this._cur.isText() || this._cur.isNode();
        if (this._cur.isText()) {
            this._cur.moveChars(null, -1);
        }
        else {
            this._cur.moveNode(null);
        }
        return true;
    }
    
    public boolean _moveXml(final Cursor to) {
        to.checkInsertionValidity(this._cur);
        if (this._cur.isText()) {
            final int cchRight = this._cur.cchRight();
            assert cchRight > 0;
            if (this._cur.inChars(to._cur, cchRight, true)) {
                return false;
            }
            this._cur.moveChars(to._cur, cchRight);
            to._cur.nextChars(cchRight);
            return true;
        }
        else {
            if (this._cur.contains(to._cur)) {
                return false;
            }
            final Cur c = to.tempCur();
            this._cur.moveNode(to._cur);
            to._cur.moveToCur(c);
            c.release();
            return true;
        }
    }
    
    public boolean _copyXml(final Cursor to) {
        to.checkInsertionValidity(this._cur);
        assert this._cur.isText() || this._cur.isNode();
        final Cur c = to.tempCur();
        if (this._cur.isText()) {
            to._cur.insertChars(this._cur.getChars(-1), this._cur._offSrc, this._cur._cchSrc);
        }
        else {
            this._cur.copyNode(to._cur);
        }
        to._cur.moveToCur(c);
        c.release();
        return true;
    }
    
    public boolean _removeXmlContents() {
        if (!this._cur.isContainer()) {
            return false;
        }
        this._cur.moveNodeContents(null, false);
        return true;
    }
    
    private boolean checkContentInsertionValidity(final Cursor to) {
        this._cur.push();
        this._cur.next();
        if (this._cur.isFinish()) {
            this._cur.pop();
            return false;
        }
        try {
            to.checkInsertionValidity(this._cur);
        }
        catch (final IllegalArgumentException e) {
            this._cur.pop();
            throw e;
        }
        this._cur.pop();
        return true;
    }
    
    public boolean _moveXmlContents(final Cursor to) {
        if (!this._cur.isContainer() || this._cur.contains(to._cur)) {
            return false;
        }
        if (!this.checkContentInsertionValidity(to)) {
            return false;
        }
        final Cur c = to.tempCur();
        this._cur.moveNodeContents(to._cur, false);
        to._cur.moveToCur(c);
        c.release();
        return true;
    }
    
    public boolean _copyXmlContents(final Cursor to) {
        if (!this._cur.isContainer() || this._cur.contains(to._cur)) {
            return false;
        }
        if (!this.checkContentInsertionValidity(to)) {
            return false;
        }
        final Cur c = this._cur._locale.tempCur();
        this._cur.copyNode(c);
        final Cur c2 = to._cur.tempCur();
        c.moveNodeContents(to._cur, false);
        c.release();
        to._cur.moveToCur(c2);
        c2.release();
        return true;
    }
    
    public int _removeChars(int cch) {
        final int cchRight = this._cur.cchRight();
        if (cchRight == 0 || cch == 0) {
            return 0;
        }
        if (cch < 0 || cch > cchRight) {
            cch = cchRight;
        }
        this._cur.moveChars(null, cch);
        return this._cur._cchSrc;
    }
    
    public int _moveChars(int cch, final Cursor to) {
        final int cchRight = this._cur.cchRight();
        if (cchRight <= 0 || cch == 0) {
            return 0;
        }
        if (cch < 0 || cch > cchRight) {
            cch = cchRight;
        }
        to.checkInsertionValidity(this._cur);
        this._cur.moveChars(to._cur, cch);
        to._cur.nextChars(this._cur._cchSrc);
        return this._cur._cchSrc;
    }
    
    public int _copyChars(int cch, final Cursor to) {
        final int cchRight = this._cur.cchRight();
        if (cchRight <= 0 || cch == 0) {
            return 0;
        }
        if (cch < 0 || cch > cchRight) {
            cch = cchRight;
        }
        to.checkInsertionValidity(this._cur);
        to._cur.insertChars(this._cur.getChars(cch), this._cur._offSrc, this._cur._cchSrc);
        to._cur.nextChars(this._cur._cchSrc);
        return this._cur._cchSrc;
    }
    
    public void _insertChars(final String text) {
        final int l = (text == null) ? 0 : text.length();
        if (l > 0) {
            if (this._cur.isRoot() || this._cur.isAttr()) {
                throw new IllegalStateException("Can't insert before the document or an attribute.");
            }
            this._cur.insertChars(text, 0, l);
            this._cur.nextChars(l);
        }
    }
    
    public void _beginElement(final String localName) {
        this._insertElementWithText(localName, null, null);
        this._toPrevToken();
    }
    
    public void _beginElement(final String localName, final String uri) {
        this._insertElementWithText(localName, uri, null);
        this._toPrevToken();
    }
    
    public void _beginElement(final QName name) {
        this._insertElementWithText(name, null);
        this._toPrevToken();
    }
    
    public void _insertElement(final String localName) {
        this._insertElementWithText(localName, null, null);
    }
    
    public void _insertElement(final String localName, final String uri) {
        this._insertElementWithText(localName, uri, null);
    }
    
    public void _insertElement(final QName name) {
        this._insertElementWithText(name, null);
    }
    
    public void _insertElementWithText(final String localName, final String text) {
        this._insertElementWithText(localName, null, text);
    }
    
    public void _insertElementWithText(final String localName, final String uri, final String text) {
        validateLocalName(localName);
        this._insertElementWithText(this._cur._locale.makeQName(uri, localName), text);
    }
    
    public void _insertElementWithText(final QName name, final String text) {
        validateLocalName(name.getLocalPart());
        final Cur c = this._cur._locale.tempCur();
        c.createElement(name);
        this.insertNode(c, text);
        c.release();
    }
    
    public void _insertAttribute(final String localName) {
        this._insertAttributeWithValue(localName, null);
    }
    
    public void _insertAttribute(final String localName, final String uri) {
        this._insertAttributeWithValue(localName, uri, null);
    }
    
    public void _insertAttribute(final QName name) {
        this._insertAttributeWithValue(name, null);
    }
    
    public void _insertAttributeWithValue(final String localName, final String value) {
        this._insertAttributeWithValue(localName, null, value);
    }
    
    public void _insertAttributeWithValue(final String localName, final String uri, final String value) {
        validateLocalName(localName);
        this._insertAttributeWithValue(this._cur._locale.makeQName(uri, localName), value);
    }
    
    public void _insertAttributeWithValue(final QName name, final String text) {
        validateLocalName(name.getLocalPart());
        final Cur c = this._cur._locale.tempCur();
        c.createAttr(name);
        this.insertNode(c, text);
        c.release();
    }
    
    public void _insertNamespace(final String prefix, final String namespace) {
        this._insertAttributeWithValue(this._cur._locale.createXmlns(prefix), namespace);
    }
    
    public void _insertComment(final String text) {
        final Cur c = this._cur._locale.tempCur();
        c.createComment();
        this.insertNode(c, text);
        c.release();
    }
    
    public void _insertProcInst(final String target, final String text) {
        validateLocalName(target);
        if (Locale.beginsWithXml(target) && target.length() == 3) {
            throw new IllegalArgumentException("Target is 'xml'");
        }
        final Cur c = this._cur._locale.tempCur();
        c.createProcinst(target);
        this.insertNode(c, text);
        c.release();
    }
    
    public void _dump() {
        this._cur.dump();
    }
    
    private void checkThisCursor() {
        if (this._cur == null) {
            throw new IllegalStateException("This cursor has been disposed");
        }
    }
    
    private Cursor checkCursors(final XmlCursor xOther) {
        this.checkThisCursor();
        if (xOther == null) {
            throw new IllegalArgumentException("Other cursor is <null>");
        }
        if (!(xOther instanceof Cursor)) {
            throw new IllegalArgumentException("Incompatible cursors: " + xOther);
        }
        final Cursor other = (Cursor)xOther;
        if (other._cur == null) {
            throw new IllegalStateException("Other cursor has been disposed");
        }
        return other;
    }
    
    private int twoLocaleOp(final XmlCursor xOther, final int op, final int arg) {
        final Cursor other = this.checkCursors(xOther);
        final Locale locale = this._cur._locale;
        final Locale otherLocale = other._cur._locale;
        if (locale == otherLocale) {
            return this.syncWrapNoEnter(() -> this.twoLocaleOp(other, op, arg));
        }
        if (locale.noSync()) {
            if (otherLocale.noSync()) {
                return this.twoLocaleOp(other, op, arg);
            }
            synchronized (otherLocale) {
                return this.twoLocaleOp(other, op, arg);
            }
        }
        if (otherLocale.noSync()) {
            synchronized (locale) {
                return this.twoLocaleOp(other, op, arg);
            }
        }
        boolean acquired = false;
        try {
            GlobalLock.acquire();
            acquired = true;
            synchronized (locale) {
                synchronized (otherLocale) {
                    GlobalLock.release();
                    acquired = false;
                    return this.twoLocaleOp(other, op, arg);
                }
            }
        }
        catch (final InterruptedException e) {
            throw new RuntimeException(e.getMessage(), e);
        }
        finally {
            if (acquired) {
                GlobalLock.release();
            }
        }
    }
    
    private int twoLocaleOp(final Cursor other, final int op, final int arg) {
        final Locale locale = this._cur._locale;
        final Locale otherLocale = other._cur._locale;
        locale.enter(otherLocale);
        try {
            switch (op) {
                case 0: {
                    return this._moveXml(other) ? 1 : 0;
                }
                case 1: {
                    return this._copyXml(other) ? 1 : 0;
                }
                case 2: {
                    return this._moveXmlContents(other) ? 1 : 0;
                }
                case 3: {
                    return this._copyXmlContents(other) ? 1 : 0;
                }
                case 4: {
                    return this._moveChars(arg, other);
                }
                case 5: {
                    return this._copyChars(arg, other);
                }
                default: {
                    throw new RuntimeException("Unknown operation: " + op);
                }
            }
        }
        finally {
            locale.exit(otherLocale);
        }
    }
    
    @Override
    public boolean moveXml(final XmlCursor xTo) {
        return this.twoLocaleOp(xTo, 0, 0) == 1;
    }
    
    @Override
    public boolean copyXml(final XmlCursor xTo) {
        return this.twoLocaleOp(xTo, 1, 0) == 1;
    }
    
    @Override
    public boolean moveXmlContents(final XmlCursor xTo) {
        return this.twoLocaleOp(xTo, 2, 0) == 1;
    }
    
    @Override
    public boolean copyXmlContents(final XmlCursor xTo) {
        return this.twoLocaleOp(xTo, 3, 0) == 1;
    }
    
    @Override
    public int moveChars(final int cch, final XmlCursor xTo) {
        return this.twoLocaleOp(xTo, 4, cch);
    }
    
    @Override
    public int copyChars(final int cch, final XmlCursor xTo) {
        return this.twoLocaleOp(xTo, 5, cch);
    }
    
    @Override
    public boolean toCursor(final XmlCursor xOther) {
        final Cursor other = this.checkCursors(xOther);
        return this._cur._locale == other._cur._locale && this.syncWrap(() -> this._toCursor(other));
    }
    
    @Override
    public boolean isInSameDocument(final XmlCursor xOther) {
        return xOther != null && this._cur.isInSameTree(this.checkCursors(xOther)._cur);
    }
    
    private Cursor preCheck(final XmlCursor xOther) {
        final Cursor other = this.checkCursors(xOther);
        if (this._cur._locale != other._cur._locale) {
            throw new IllegalArgumentException("Cursors not in same document");
        }
        return other;
    }
    
    @Override
    public int comparePosition(final XmlCursor xOther) {
        final Cursor other = this.preCheck(xOther);
        return this.syncWrap(() -> this._comparePosition(other));
    }
    
    @Override
    public boolean isLeftOf(final XmlCursor xOther) {
        final Cursor other = this.preCheck(xOther);
        return this.syncWrap(() -> this._isLeftOf(other));
    }
    
    @Override
    public boolean isAtSamePositionAs(final XmlCursor xOther) {
        final Cursor other = this.preCheck(xOther);
        return this.syncWrap(() -> this._isAtSamePositionAs(other));
    }
    
    @Override
    public boolean isRightOf(final XmlCursor xOther) {
        final Cursor other = this.preCheck(xOther);
        return this.syncWrap(() -> this._isRightOf(other));
    }
    
    public static XmlCursor newCursor(final Xobj x, final int p) {
        final Locale l = x._locale;
        if (l.noSync()) {
            l.enter();
            try {
                return new Cursor(x, p);
            }
            finally {
                l.exit();
            }
        }
        synchronized (l) {
            l.enter();
            try {
                return new Cursor(x, p);
            }
            finally {
                l.exit();
            }
        }
    }
    
    private boolean preCheck() {
        this.checkThisCursor();
        return this._cur._locale.noSync();
    }
    
    @Override
    public void dispose() {
        if (this._cur != null) {
            this.syncWrap(this::_dispose);
        }
    }
    
    @Override
    public Object monitor() {
        return this.syncWrap(this::_monitor);
    }
    
    @Override
    public XmlDocumentProperties documentProperties() {
        return this.syncWrap(this::_documentProperties);
    }
    
    @Override
    public XmlCursor newCursor() {
        return this.syncWrap(this::_newCursor);
    }
    
    @Override
    public XMLStreamReader newXMLStreamReader() {
        return this.syncWrap(this::_newXMLStreamReader);
    }
    
    @Override
    public XMLStreamReader newXMLStreamReader(final XmlOptions options) {
        return this.syncWrap(() -> this._newXMLStreamReader(options));
    }
    
    @Override
    public String xmlText() {
        return this.syncWrap(this::_xmlText);
    }
    
    @Override
    public InputStream newInputStream() {
        return this.syncWrap(this::_newInputStream);
    }
    
    @Override
    public Reader newReader() {
        return this.syncWrap(this::_newReader);
    }
    
    @Override
    public Node newDomNode() {
        return this.syncWrap(this::_newDomNode);
    }
    
    @Override
    public Node getDomNode() {
        return this.syncWrap(this::_getDomNode);
    }
    
    @Override
    public void save(final ContentHandler ch, final LexicalHandler lh) throws SAXException {
        this.syncWrapSAXEx(() -> this._save(ch, lh));
    }
    
    @Override
    public void save(final File file) throws IOException {
        this.syncWrapIOEx(() -> this._save(file));
    }
    
    @Override
    public void save(final OutputStream os) throws IOException {
        this.syncWrapIOEx(() -> this._save(os));
    }
    
    @Override
    public void save(final Writer w) throws IOException {
        this.syncWrapIOEx(() -> this._save(w));
    }
    
    @Override
    public String xmlText(final XmlOptions options) {
        return this.syncWrap(() -> this._xmlText(options));
    }
    
    @Override
    public InputStream newInputStream(final XmlOptions options) {
        return this.syncWrap(() -> this._newInputStream(options));
    }
    
    @Override
    public Reader newReader(final XmlOptions options) {
        return this.syncWrap(() -> this._newReader(options));
    }
    
    @Override
    public Node newDomNode(final XmlOptions options) {
        return this.syncWrap(() -> this._newDomNode(options));
    }
    
    @Override
    public void save(final ContentHandler ch, final LexicalHandler lh, final XmlOptions options) throws SAXException {
        this.syncWrapSAXEx(() -> this._save(ch, lh, options));
    }
    
    @Override
    public void save(final File file, final XmlOptions options) throws IOException {
        this.syncWrapIOEx(() -> this._save(file, options));
    }
    
    @Override
    public void save(final OutputStream os, final XmlOptions options) throws IOException {
        this.syncWrapIOEx(() -> this._save(os, options));
    }
    
    @Override
    public void save(final Writer w, final XmlOptions options) throws IOException {
        this.syncWrapIOEx(() -> this._save(w, options));
    }
    
    @Override
    public void push() {
        this.syncWrap(this::_push);
    }
    
    @Override
    public boolean pop() {
        return this.syncWrap(this::_pop);
    }
    
    @Override
    public void selectPath(final String path) {
        this.syncWrap(() -> this._selectPath(path));
    }
    
    @Override
    public void selectPath(final String path, final XmlOptions options) {
        this.syncWrap(() -> this._selectPath(path, options));
    }
    
    @Override
    public boolean hasNextSelection() {
        return this.syncWrap(this::_hasNextSelection);
    }
    
    @Override
    public boolean toNextSelection() {
        return this.syncWrap(this::_toNextSelection);
    }
    
    @Override
    public boolean toSelection(final int i) {
        return this.syncWrap(() -> this._toSelection(i));
    }
    
    @Override
    public int getSelectionCount() {
        return this.syncWrap(this::_getSelectionCount);
    }
    
    @Override
    public void addToSelection() {
        this.syncWrap(this::_addToSelection);
    }
    
    @Override
    public void clearSelections() {
        this.syncWrap(this::_clearSelections);
    }
    
    @Override
    public boolean toBookmark(final XmlBookmark bookmark) {
        return this.syncWrap(() -> this._toBookmark(bookmark));
    }
    
    @Override
    public XmlBookmark toNextBookmark(final Object key) {
        return this.syncWrap(() -> this._toNextBookmark(key));
    }
    
    @Override
    public XmlBookmark toPrevBookmark(final Object key) {
        return this.syncWrap(() -> this._toPrevBookmark(key));
    }
    
    @Override
    public QName getName() {
        return this.syncWrap(this::_getName);
    }
    
    @Override
    public void setName(final QName name) {
        this.syncWrap(() -> this._setName(name));
    }
    
    @Override
    public String namespaceForPrefix(final String prefix) {
        return this.syncWrap(() -> this._namespaceForPrefix(prefix));
    }
    
    @Override
    public String prefixForNamespace(final String namespaceURI) {
        return this.syncWrap(() -> this._prefixForNamespace(namespaceURI));
    }
    
    @Override
    public void getAllNamespaces(final Map<String, String> addToThis) {
        this.syncWrap(() -> this._getAllNamespaces(addToThis));
    }
    
    @Override
    public XmlObject getObject() {
        return this.syncWrap(this::_getObject);
    }
    
    @Override
    public TokenType currentTokenType() {
        return this.syncWrapNoEnter(this::_currentTokenType);
    }
    
    @Override
    public boolean isStartdoc() {
        return this.syncWrapNoEnter(this::_isStartdoc);
    }
    
    @Override
    public boolean isEnddoc() {
        return this.syncWrapNoEnter(this::_isEnddoc);
    }
    
    @Override
    public boolean isStart() {
        return this.syncWrapNoEnter(this::_isStart);
    }
    
    @Override
    public boolean isEnd() {
        return this.syncWrapNoEnter(this::_isEnd);
    }
    
    @Override
    public boolean isText() {
        return this.syncWrapNoEnter(this::_isText);
    }
    
    @Override
    public boolean isAttr() {
        return this.syncWrapNoEnter(this::_isAttr);
    }
    
    @Override
    public boolean isNamespace() {
        return this.syncWrapNoEnter(this::_isNamespace);
    }
    
    @Override
    public boolean isComment() {
        return this.syncWrapNoEnter(this::_isComment);
    }
    
    @Override
    public boolean isProcinst() {
        return this.syncWrapNoEnter(this::_isProcinst);
    }
    
    @Override
    public boolean isContainer() {
        return this.syncWrapNoEnter(this::_isContainer);
    }
    
    @Override
    public boolean isFinish() {
        return this.syncWrapNoEnter(this::_isFinish);
    }
    
    @Override
    public boolean isAnyAttr() {
        return this.syncWrapNoEnter(this::_isAnyAttr);
    }
    
    @Override
    public TokenType prevTokenType() {
        return this.syncWrap(this::_prevTokenType);
    }
    
    @Override
    public boolean hasNextToken() {
        return this.syncWrapNoEnter(this::_hasNextToken);
    }
    
    @Override
    public boolean hasPrevToken() {
        return this.syncWrap(this::_hasPrevToken);
    }
    
    @Override
    public TokenType toNextToken() {
        return this.syncWrap(this::_toNextToken);
    }
    
    @Override
    public TokenType toPrevToken() {
        return this.syncWrap(this::_toPrevToken);
    }
    
    @Override
    public TokenType toFirstContentToken() {
        return this.syncWrap(this::_toFirstContentToken);
    }
    
    @Override
    public TokenType toEndToken() {
        return this.syncWrap(this::_toEndToken);
    }
    
    @Override
    public int toNextChar(final int cch) {
        return this.syncWrap(() -> this._toNextChar(cch));
    }
    
    @Override
    public int toPrevChar(final int cch) {
        return this.syncWrap(() -> this._toPrevChar(cch));
    }
    
    public boolean ___toNextSibling() {
        if (!this._cur.hasParent()) {
            return false;
        }
        Xobj parent = this._cur.getParentNoRoot();
        if (parent == null) {
            this._cur._locale.enter();
            try {
                parent = this._cur.getParent();
            }
            finally {
                this._cur._locale.exit();
            }
        }
        return Locale.toNextSiblingElement(this._cur, parent);
    }
    
    @Override
    public boolean toNextSibling() {
        return this.syncWrapNoEnter(this::___toNextSibling);
    }
    
    @Override
    public boolean toPrevSibling() {
        return this.syncWrap(this::_toPrevSibling);
    }
    
    @Override
    public boolean toParent() {
        return this.syncWrap(this::_toParent);
    }
    
    @Override
    public boolean toFirstChild() {
        return this.syncWrapNoEnter(this::_toFirstChild);
    }
    
    @Override
    public boolean toLastChild() {
        return this.syncWrap(this::_toLastChild);
    }
    
    @Override
    public boolean toChild(final String name) {
        return this.syncWrap(() -> this._toChild(name));
    }
    
    @Override
    public boolean toChild(final String namespace, final String name) {
        return this.syncWrap(() -> this._toChild(namespace, name));
    }
    
    @Override
    public boolean toChild(final QName name) {
        return this.syncWrap(() -> this._toChild(name));
    }
    
    @Override
    public boolean toChild(final int index) {
        return this.syncWrap(() -> this._toChild(index));
    }
    
    @Override
    public boolean toChild(final QName name, final int index) {
        return this.syncWrap(() -> this._toChild(name, index));
    }
    
    @Override
    public boolean toNextSibling(final String name) {
        return this.syncWrap(() -> this._toNextSibling(name));
    }
    
    @Override
    public boolean toNextSibling(final String namespace, final String name) {
        return this.syncWrap(() -> this._toNextSibling(namespace, name));
    }
    
    @Override
    public boolean toNextSibling(final QName name) {
        return this.syncWrap(() -> this._toNextSibling(name));
    }
    
    @Override
    public boolean toFirstAttribute() {
        return this.syncWrapNoEnter(this::_toFirstAttribute);
    }
    
    @Override
    public boolean toLastAttribute() {
        return this.syncWrap(this::_toLastAttribute);
    }
    
    @Override
    public boolean toNextAttribute() {
        return this.syncWrap(this::_toNextAttribute);
    }
    
    @Override
    public boolean toPrevAttribute() {
        return this.syncWrap(this::_toPrevAttribute);
    }
    
    @Override
    public String getAttributeText(final QName attrName) {
        return this.syncWrap(() -> this._getAttributeText(attrName));
    }
    
    @Override
    public boolean setAttributeText(final QName attrName, final String value) {
        return this.syncWrap(() -> this._setAttributeText(attrName, value));
    }
    
    @Override
    public boolean removeAttribute(final QName attrName) {
        return this.syncWrap(() -> this._removeAttribute(attrName));
    }
    
    @Override
    public String getTextValue() {
        return this.syncWrap(this::_getTextValue);
    }
    
    @Override
    public int getTextValue(final char[] chars, final int offset, final int cch) {
        return this.syncWrap(() -> this._getTextValue(chars, offset, cch));
    }
    
    @Override
    public void setTextValue(final String text) {
        this.syncWrap(() -> this._setTextValue(text));
    }
    
    @Override
    public void setTextValue(final char[] sourceChars, final int offset, final int length) {
        this.syncWrap(() -> this._setTextValue(sourceChars, offset, length));
    }
    
    @Override
    public String getChars() {
        return this.syncWrap(this::_getChars);
    }
    
    @Override
    public int getChars(final char[] chars, final int offset, final int cch) {
        return this.syncWrap(() -> this._getChars(chars, offset, cch));
    }
    
    @Override
    public void toStartDoc() {
        this.syncWrapNoEnter(this::_toStartDoc);
    }
    
    @Override
    public void toEndDoc() {
        this.syncWrapNoEnter(this::_toEndDoc);
    }
    
    @Override
    public XmlCursor execQuery(final String query) {
        return this.syncWrap(() -> this._execQuery(query));
    }
    
    @Override
    public XmlCursor execQuery(final String query, final XmlOptions options) {
        return this.syncWrap(() -> this._execQuery(query, options));
    }
    
    @Override
    public ChangeStamp getDocChangeStamp() {
        return this.syncWrap(this::_getDocChangeStamp);
    }
    
    @Override
    public void setBookmark(final XmlBookmark bookmark) {
        this.syncWrap(() -> this._setBookmark(bookmark));
    }
    
    @Override
    public XmlBookmark getBookmark(final Object key) {
        return this.syncWrap(() -> this._getBookmark(key));
    }
    
    @Override
    public void clearBookmark(final Object key) {
        this.syncWrap(() -> this._clearBookmark(key));
    }
    
    @Override
    public void getAllBookmarkRefs(final Collection listToFill) {
        this.syncWrap(() -> this._getAllBookmarkRefs(listToFill));
    }
    
    @Override
    public boolean removeXml() {
        return this.syncWrap(this::_removeXml);
    }
    
    @Override
    public boolean removeXmlContents() {
        return this.syncWrap(this::_removeXmlContents);
    }
    
    @Override
    public int removeChars(final int cch) {
        return this.syncWrap(() -> this._removeChars(cch));
    }
    
    @Override
    public void insertChars(final String text) {
        this.syncWrap(() -> this._insertChars(text));
    }
    
    @Override
    public void insertElement(final QName name) {
        this.syncWrap(() -> this._insertElement(name));
    }
    
    @Override
    public void insertElement(final String localName) {
        this.syncWrap(() -> this._insertElement(localName));
    }
    
    @Override
    public void insertElement(final String localName, final String uri) {
        this.syncWrap(() -> this._insertElement(localName, uri));
    }
    
    @Override
    public void beginElement(final QName name) {
        this.syncWrap(() -> this._beginElement(name));
    }
    
    @Override
    public void beginElement(final String localName) {
        this.syncWrap(() -> this._beginElement(localName));
    }
    
    @Override
    public void beginElement(final String localName, final String uri) {
        this.syncWrap(() -> this._beginElement(localName, uri));
    }
    
    @Override
    public void insertElementWithText(final QName name, final String text) {
        this.syncWrap(() -> this._insertElementWithText(name, text));
    }
    
    @Override
    public void insertElementWithText(final String localName, final String text) {
        this.syncWrap(() -> this._insertElementWithText(localName, text));
    }
    
    @Override
    public void insertElementWithText(final String localName, final String uri, final String text) {
        this.syncWrap(() -> this._insertElementWithText(localName, uri, text));
    }
    
    @Override
    public void insertAttribute(final String localName) {
        this.syncWrap(() -> this._insertAttribute(localName));
    }
    
    @Override
    public void insertAttribute(final String localName, final String uri) {
        this.syncWrap(() -> this._insertAttribute(localName, uri));
    }
    
    @Override
    public void insertAttribute(final QName name) {
        this.syncWrap(() -> this._insertAttribute(name));
    }
    
    @Override
    public void insertAttributeWithValue(final String name, final String value) {
        this.syncWrap(() -> this._insertAttributeWithValue(name, value));
    }
    
    @Override
    public void insertAttributeWithValue(final String name, final String uri, final String value) {
        this.syncWrap(() -> this._insertAttributeWithValue(name, uri, value));
    }
    
    @Override
    public void insertAttributeWithValue(final QName name, final String value) {
        this.syncWrap(() -> this._insertAttributeWithValue(name, value));
    }
    
    @Override
    public void insertNamespace(final String prefix, final String namespace) {
        this.syncWrap(() -> this._insertNamespace(prefix, namespace));
    }
    
    @Override
    public void insertComment(final String text) {
        this.syncWrap(() -> this._insertComment(text));
    }
    
    @Override
    public void insertProcInst(final String target, final String text) {
        this.syncWrap(() -> this._insertProcInst(target, text));
    }
    
    @Override
    public void dump() {
        this.syncWrap(this::_dump);
    }
    
    private void syncWrap(final Runnable inner) {
        if (this.preCheck()) {
            this.syncWrapHelper(inner, true);
        }
        else {
            synchronized (this._cur._locale) {
                this.syncWrapHelper(inner, true);
            }
        }
    }
    
    private <T> T syncWrap(final Supplier<T> inner) {
        if (this.preCheck()) {
            return this.syncWrapHelper(inner, true);
        }
        synchronized (this._cur._locale) {
            return this.syncWrapHelper(inner, true);
        }
    }
    
    private <T> T syncWrapNoEnter(final Supplier<T> inner) {
        if (this.preCheck()) {
            return this.syncWrapHelper(inner, false);
        }
        synchronized (this._cur._locale) {
            return this.syncWrapHelper(inner, false);
        }
    }
    
    private void syncWrapNoEnter(final Runnable inner) {
        if (this.preCheck()) {
            this.syncWrapHelper(inner, false);
        }
        else {
            synchronized (this._cur._locale) {
                this.syncWrapHelper(inner, false);
            }
        }
    }
    
    private void syncWrapSAXEx(final WrapSAXEx inner) throws SAXException {
        if (this.preCheck()) {
            this.syncWrapHelper(inner);
        }
        else {
            synchronized (this._cur._locale) {
                this.syncWrapHelper(inner);
            }
        }
    }
    
    private void syncWrapIOEx(final WrapIOEx inner) throws IOException {
        if (this.preCheck()) {
            this.syncWrapHelper(inner);
        }
        else {
            synchronized (this._cur._locale) {
                this.syncWrapHelper(inner);
            }
        }
    }
    
    private void syncWrapHelper(final Runnable inner, final boolean enterLocale) {
        final Locale l = this._cur._locale;
        if (enterLocale) {
            l.enter();
        }
        try {
            inner.run();
        }
        finally {
            if (enterLocale) {
                l.exit();
            }
        }
    }
    
    private <T> T syncWrapHelper(final Supplier<T> inner, final boolean enterLocale) {
        final Locale l = this._cur._locale;
        if (enterLocale) {
            l.enter();
        }
        try {
            return inner.get();
        }
        finally {
            if (enterLocale) {
                l.exit();
            }
        }
    }
    
    private void syncWrapHelper(final WrapSAXEx inner) throws SAXException {
        final Locale l = this._cur._locale;
        l.enter();
        try {
            inner.run();
        }
        finally {
            l.exit();
        }
    }
    
    private void syncWrapHelper(final WrapIOEx inner) throws IOException {
        final Locale l = this._cur._locale;
        l.enter();
        try {
            inner.run();
        }
        finally {
            l.exit();
        }
    }
    
    private static final class ChangeStampImpl implements ChangeStamp
    {
        private final Locale _locale;
        private final long _versionStamp;
        
        ChangeStampImpl(final Locale l) {
            this._locale = l;
            this._versionStamp = this._locale.version();
        }
        
        @Override
        public boolean hasChanged() {
            return this._versionStamp != this._locale.version();
        }
    }
    
    private interface WrapIOEx
    {
        void run() throws IOException;
    }
    
    private interface WrapSAXEx
    {
        void run() throws SAXException;
    }
}
