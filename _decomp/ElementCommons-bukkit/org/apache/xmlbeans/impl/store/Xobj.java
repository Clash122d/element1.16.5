// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.apache.xmlbeans.impl.xpath.XPathFactory;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.ArrayList;
import org.apache.xmlbeans.XmlOptions;
import java.util.Map;
import java.util.List;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.impl.common.ValidatorListener;
import org.apache.xmlbeans.impl.values.TypeStoreVisitor;
import org.apache.xmlbeans.SchemaField;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.impl.common.XmlLocale;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.impl.values.NamespaceManager;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.values.TypeStoreUserFactory;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.CDataBookmark;
import java.io.PrintStream;
import org.apache.xmlbeans.impl.values.TypeStoreUser;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.impl.values.TypeStore;

abstract class Xobj implements TypeStore
{
    static final int VACANT = 256;
    static final int STABLE_USER = 512;
    static final int INHIBIT_DISCONNECT = 1024;
    Locale _locale;
    QName _name;
    Cur _embedded;
    Bookmark _bookmarks;
    int _bits;
    Xobj _parent;
    Xobj _nextSibling;
    Xobj _prevSibling;
    Xobj _firstChild;
    Xobj _lastChild;
    Object _srcValue;
    Object _srcAfter;
    int _offValue;
    int _offAfter;
    int _cchValue;
    int _cchAfter;
    CharNode _charNodesValue;
    CharNode _charNodesAfter;
    TypeStoreUser _user;
    
    Xobj(final Locale l, final int kind, final int domType) {
        assert kind == 5;
        this._locale = l;
        this._bits = (domType << 4) + kind;
    }
    
    final int kind() {
        return this._bits & 0xF;
    }
    
    final int domType() {
        return (this._bits & 0xF0) >> 4;
    }
    
    final boolean isRoot() {
        return this.kind() == 1;
    }
    
    final boolean isAttr() {
        return this.kind() == 3;
    }
    
    final boolean isElem() {
        return this.kind() == 2;
    }
    
    final boolean isProcinst() {
        return this.kind() == 5;
    }
    
    final boolean isComment() {
        return this.kind() == 4;
    }
    
    final boolean isContainer() {
        return Cur.kindIsContainer(this.kind());
    }
    
    final boolean isUserNode() {
        final int k = this.kind();
        return k == 2 || k == 1 || (k == 3 && !this.isXmlns());
    }
    
    final boolean isNormalAttr() {
        return this.isAttr() && !Locale.isXmlns(this._name);
    }
    
    final boolean isXmlns() {
        return this.isAttr() && Locale.isXmlns(this._name);
    }
    
    final int cchAfter() {
        return this._cchAfter;
    }
    
    final int posAfter() {
        return 2 + this._cchValue;
    }
    
    final int posMax() {
        return 2 + this._cchValue + this._cchAfter;
    }
    
    final String getXmlnsPrefix() {
        return Locale.xmlnsPrefix(this._name);
    }
    
    final String getXmlnsUri() {
        return this.getValueAsString();
    }
    
    final boolean hasTextEnsureOccupancy() {
        this.ensureOccupancy();
        return this.hasTextNoEnsureOccupancy();
    }
    
    final boolean hasTextNoEnsureOccupancy() {
        if (this._cchValue > 0) {
            return true;
        }
        final Xobj lastAttr = this.lastAttr();
        return lastAttr != null && lastAttr._cchAfter > 0;
    }
    
    final boolean hasAttrs() {
        return this._firstChild != null && this._firstChild.isAttr();
    }
    
    final boolean hasChildren() {
        return this._lastChild != null && !this._lastChild.isAttr();
    }
    
    protected final int getDomZeroOneChildren() {
        if (this._firstChild == null && this._srcValue == null && this._charNodesValue == null) {
            return 0;
        }
        if (this._lastChild != null && this._lastChild.isAttr() && this._lastChild._charNodesAfter == null && this._lastChild._srcAfter == null && this._srcValue == null && this._charNodesValue == null) {
            return 0;
        }
        if (this._firstChild == this._lastChild && this._firstChild != null && !this._firstChild.isAttr() && this._srcValue == null && this._charNodesValue == null && this._firstChild._srcAfter == null) {
            return 1;
        }
        if (this._firstChild == null && this._srcValue != null && (this._charNodesValue == null || (this._charNodesValue._next == null && this._charNodesValue._cch == this._cchValue))) {
            return 1;
        }
        final Xobj lastAttr = this.lastAttr();
        final Xobj node = (lastAttr == null) ? null : lastAttr._nextSibling;
        if (lastAttr != null && lastAttr._srcAfter == null && node != null && node._srcAfter == null && node._nextSibling == null) {
            return 1;
        }
        return 2;
    }
    
    protected final boolean isFirstChildPtrDomUsable() {
        if (this._firstChild == null && this._srcValue == null && this._charNodesValue == null) {
            return true;
        }
        if (this._firstChild == null || this._firstChild.isAttr() || this._srcValue != null || this._charNodesValue != null) {
            return false;
        }
        assert this._firstChild instanceof NodeXobj : "wrong node type";
        return true;
    }
    
    protected final boolean isNextSiblingPtrDomUsable() {
        if (this._charNodesAfter != null || this._srcAfter != null) {
            return false;
        }
        assert !(!(this._nextSibling instanceof NodeXobj)) : "wrong node type";
        return true;
    }
    
    protected final boolean isExistingCharNodesValueUsable() {
        return this._srcValue != null && this._charNodesValue != null && this._charNodesValue._next == null && this._charNodesValue._cch == this._cchValue;
    }
    
    protected final boolean isCharNodesValueUsable() {
        return this.isExistingCharNodesValueUsable() || (this._charNodesValue = Cur.updateCharNodes(this._locale, this, this._charNodesValue, this._cchValue)) != null;
    }
    
    protected final boolean isCharNodesAfterUsable() {
        return this._srcAfter != null && ((this._charNodesAfter != null && this._charNodesAfter._next == null && this._charNodesAfter._cch == this._cchAfter) || (this._charNodesAfter = Cur.updateCharNodes(this._locale, this, this._charNodesAfter, this._cchAfter)) != null);
    }
    
    final Xobj lastAttr() {
        if (this._firstChild == null || !this._firstChild.isAttr()) {
            return null;
        }
        Xobj lastAttr;
        for (lastAttr = this._firstChild; lastAttr._nextSibling != null && lastAttr._nextSibling.isAttr(); lastAttr = lastAttr._nextSibling) {}
        return lastAttr;
    }
    
    abstract DomImpl.Dom getDom();
    
    abstract Xobj newNode(final Locale p0);
    
    final int cchLeft(int p) {
        if (this.isRoot() && p == 0) {
            return 0;
        }
        final Xobj x = this.getDenormal(p);
        p = this.posTemp();
        final int pa = x.posAfter();
        final int n;
        return n - (((n = p) < pa) ? 1 : pa);
    }
    
    final int cchRight(final int p) {
        assert p < this.posMax();
        if (p <= 0) {
            return 0;
        }
        final int pa = this.posAfter();
        return (p < pa) ? (pa - p - 1) : (this.posMax() - p);
    }
    
    public final Locale locale() {
        return this._locale;
    }
    
    public final int nodeType() {
        return this.domType();
    }
    
    public final QName getQName() {
        return this._name;
    }
    
    public final Cur tempCur() {
        final Cur c = this._locale.tempCur();
        c.moveTo(this);
        return c;
    }
    
    public void dump(final PrintStream o, final Object ref) {
        Cur.dump(o, this, ref);
    }
    
    public void dump(final PrintStream o) {
        Cur.dump(o, this, this);
    }
    
    public void dump() {
        this.dump(System.out);
    }
    
    final Cur getEmbedded() {
        this._locale.embedCurs();
        return this._embedded;
    }
    
    final boolean inChars(final int p, Xobj xIn, int pIn, final int cch, final boolean includeEnd) {
        assert p > 0 && p < this.posMax() && p != this.posAfter() - 1 && cch > 0;
        assert xIn.isNormal(pIn);
        int offset;
        if (includeEnd) {
            if (xIn.isRoot() && pIn == 0) {
                return false;
            }
            xIn = xIn.getDenormal(pIn);
            pIn = xIn.posTemp();
            offset = 1;
        }
        else {
            offset = 0;
        }
        return xIn == this && pIn >= p && pIn < p + cch + offset;
    }
    
    final boolean isJustAfterEnd(final Xobj x, final int p) {
        assert x.isNormal(p);
        return (!x.isRoot() || p != 0) && ((x == this) ? (p == this.posAfter()) : (x.getDenormal(p) == this && x.posTemp() == this.posAfter()));
    }
    
    final boolean isInSameTree(Xobj x) {
        if (this._locale != x._locale) {
            return false;
        }
        for (Xobj y = this; y != x; y = y._parent) {
            if (y._parent == null) {
                while (x != this) {
                    if (x._parent == null) {
                        return x == y;
                    }
                    x = x._parent;
                }
                return true;
            }
        }
        return true;
    }
    
    final boolean contains(final Cur c) {
        assert c.isNormal();
        return this.contains(c._xobj, c._pos);
    }
    
    final boolean contains(Xobj x, final int p) {
        assert x.isNormal(p);
        if (this == x) {
            return p == -1 || (p > 0 && p < this.posAfter());
        }
        if (this._firstChild == null) {
            return false;
        }
        while (x != null) {
            if (x == this) {
                return true;
            }
            x = x._parent;
        }
        return false;
    }
    
    final Bookmark setBookmark(final int p, final Object key, final Object value) {
        assert this.isNormal(p);
        Bookmark b = this._bookmarks;
        while (b != null) {
            if (p == b._pos && key == b._key) {
                if (value == null) {
                    this._bookmarks = b.listRemove(this._bookmarks);
                    return null;
                }
                b._value = value;
                return b;
            }
            else {
                b = b._next;
            }
        }
        if (value == null) {
            return null;
        }
        b = new Bookmark();
        b._xobj = this;
        b._pos = p;
        b._key = key;
        b._value = value;
        this._bookmarks = b.listInsert(this._bookmarks);
        return b;
    }
    
    final boolean hasBookmark(final Object key, final int pos) {
        for (Bookmark b = this._bookmarks; b != null; b = b._next) {
            if (b._pos == pos && key == b._key) {
                return true;
            }
        }
        return false;
    }
    
    final Xobj findXmlnsForPrefix(final String prefix) {
        assert this.isContainer() && prefix != null;
        for (Xobj c = this; c != null; c = c._parent) {
            for (Xobj a = c.firstAttr(); a != null; a = a.nextAttr()) {
                if (a.isXmlns() && a.getXmlnsPrefix().equals(prefix)) {
                    return a;
                }
            }
        }
        return null;
    }
    
    final boolean removeAttr(final QName name) {
        assert this.isContainer();
        Xobj a = this.getAttr(name);
        if (a == null) {
            return false;
        }
        final Cur c = a.tempCur();
        while (true) {
            c.moveNode(null);
            a = this.getAttr(name);
            if (a == null) {
                break;
            }
            c.moveTo(a);
        }
        c.release();
        return true;
    }
    
    final Xobj setAttr(final QName name, final String value) {
        assert this.isContainer();
        final Cur c = this.tempCur();
        if (c.toAttr(name)) {
            c.removeFollowingAttrs();
        }
        else {
            c.next();
            c.createAttr(name);
        }
        c.setValue(value);
        final Xobj a = c._xobj;
        c.release();
        return a;
    }
    
    final void setName(final QName newName) {
        assert this.isAttr() || this.isProcinst();
        assert newName != null;
        if (!this._name.equals(newName) || !this._name.getPrefix().equals(newName.getPrefix())) {
            this._locale.notifyChange();
            final QName oldName = this._name;
            this._name = newName;
            if (this instanceof NamedNodeXobj) {
                final NamedNodeXobj me = (NamedNodeXobj)this;
                me._canHavePrefixUri = true;
            }
            if (!this.isProcinst()) {
                Xobj disconnectFromHere = this;
                if (this.isAttr() && this._parent != null) {
                    if (oldName.equals(Locale._xsiType) || newName.equals(Locale._xsiType)) {
                        disconnectFromHere = this._parent;
                    }
                    if (oldName.equals(Locale._xsiNil) || newName.equals(Locale._xsiNil)) {
                        this._parent.invalidateNil();
                    }
                }
                disconnectFromHere.disconnectNonRootUsers();
            }
            final Locale locale = this._locale;
            ++locale._versionAll;
            final Locale locale2 = this._locale;
            ++locale2._versionSansText;
        }
    }
    
    final Xobj ensureParent() {
        assert !this.isRoot() && this.cchAfter() == 0;
        return (this._parent == null) ? new DocumentFragXobj(this._locale).appendXobj(this) : this._parent;
    }
    
    final Xobj firstAttr() {
        return (this._firstChild == null || !this._firstChild.isAttr()) ? null : this._firstChild;
    }
    
    final Xobj nextAttr() {
        if (this._firstChild != null && this._firstChild.isAttr()) {
            return this._firstChild;
        }
        if (this._nextSibling != null && this._nextSibling.isAttr()) {
            return this._nextSibling;
        }
        return null;
    }
    
    final boolean isValid() {
        return !this.isVacant() || (this._cchValue == 0 && this._user != null);
    }
    
    final int posTemp() {
        return this._locale._posTemp;
    }
    
    final Xobj getNormal(int p) {
        assert p >= 0 && p <= this.posMax();
        Xobj x = this;
        if (p == x.posMax()) {
            if (x._nextSibling != null) {
                x = x._nextSibling;
                p = 0;
            }
            else {
                x = x.ensureParent();
                p = -1;
            }
        }
        else if (p == x.posAfter() - 1) {
            p = -1;
        }
        this._locale._posTemp = p;
        return x;
    }
    
    final Xobj getDenormal(int p) {
        assert p > 0;
        Xobj x = this;
        if (p == 0) {
            if (x._prevSibling == null) {
                x = x.ensureParent();
                p = x.posAfter() - 1;
            }
            else {
                x = x._prevSibling;
                p = x.posMax();
            }
        }
        else if (p == -1) {
            if (x._lastChild == null) {
                p = x.posAfter() - 1;
            }
            else {
                x = x._lastChild;
                p = x.posMax();
            }
        }
        this._locale._posTemp = p;
        return x;
    }
    
    final boolean isNormal(final int p) {
        if (!this.isValid()) {
            return false;
        }
        if (p == -1 || p == 0) {
            return true;
        }
        if (p < 0 || p >= this.posMax()) {
            return false;
        }
        if (p >= this.posAfter()) {
            if (this.isRoot()) {
                return false;
            }
            if (this._nextSibling != null && this._nextSibling.isAttr()) {
                return false;
            }
            if (this._parent == null || !this._parent.isContainer()) {
                return false;
            }
        }
        return p != this.posAfter() - 1;
    }
    
    final Xobj walk(final Xobj root, final boolean walkChildren) {
        if (this._firstChild != null && walkChildren) {
            return this._firstChild;
        }
        for (Xobj x = this; x != root; x = x._parent) {
            if (x._nextSibling != null) {
                return x._nextSibling;
            }
        }
        return null;
    }
    
    final void removeXobj() {
        if (this._parent != null) {
            if (this._parent._firstChild == this) {
                this._parent._firstChild = this._nextSibling;
            }
            if (this._parent._lastChild == this) {
                this._parent._lastChild = this._prevSibling;
            }
            if (this._prevSibling != null) {
                this._prevSibling._nextSibling = this._nextSibling;
            }
            if (this._nextSibling != null) {
                this._nextSibling._prevSibling = this._prevSibling;
            }
            this._parent = null;
            this._prevSibling = null;
            this._nextSibling = null;
        }
    }
    
    final void insertXobj(final Xobj s) {
        assert this._locale == s._locale;
        assert !s.isRoot() && !this.isRoot();
        assert s._parent == null;
        assert s._prevSibling == null;
        assert s._nextSibling == null;
        this.ensureParent();
        s._parent = this._parent;
        s._prevSibling = this._prevSibling;
        s._nextSibling = this;
        if (this._prevSibling != null) {
            this._prevSibling._nextSibling = s;
        }
        else {
            this._parent._firstChild = s;
        }
        this._prevSibling = s;
    }
    
    final Xobj appendXobj(final Xobj c) {
        assert this._locale == c._locale;
        assert !c.isRoot();
        assert c._parent == null;
        assert c._prevSibling == null;
        assert c._nextSibling == null;
        assert this._firstChild != null;
        c._parent = this;
        c._prevSibling = this._lastChild;
        if (this._lastChild == null) {
            this._firstChild = c;
        }
        else {
            this._lastChild._nextSibling = c;
        }
        this._lastChild = c;
        return this;
    }
    
    final void removeXobjs(Xobj first, final Xobj last) {
        assert last._locale == first._locale;
        assert first._parent == this;
        assert last._parent == this;
        if (this._firstChild == first) {
            this._firstChild = last._nextSibling;
        }
        if (this._lastChild == last) {
            this._lastChild = first._prevSibling;
        }
        if (first._prevSibling != null) {
            first._prevSibling._nextSibling = last._nextSibling;
        }
        if (last._nextSibling != null) {
            last._nextSibling._prevSibling = first._prevSibling;
        }
        first._prevSibling = null;
        last._nextSibling = null;
        while (first != null) {
            first._parent = null;
            first = first._nextSibling;
        }
    }
    
    final void insertXobjs(Xobj first, final Xobj last) {
        assert this._locale == first._locale;
        assert last._locale == first._locale;
        assert first._parent == null && last._parent == null;
        assert first._prevSibling == null;
        assert last._nextSibling == null;
        first._prevSibling = this._prevSibling;
        last._nextSibling = this;
        if (this._prevSibling != null) {
            this._prevSibling._nextSibling = first;
        }
        else {
            this._parent._firstChild = first;
        }
        this._prevSibling = last;
        while (first != this) {
            first._parent = this._parent;
            first = first._nextSibling;
        }
    }
    
    final void appendXobjs(Xobj first, final Xobj last) {
        assert this._locale == first._locale;
        assert last._locale == first._locale;
        assert first._parent == null && last._parent == null;
        assert first._prevSibling == null;
        assert last._nextSibling == null;
        assert !first.isRoot();
        first._prevSibling = this._lastChild;
        if (this._lastChild == null) {
            this._firstChild = first;
        }
        else {
            this._lastChild._nextSibling = first;
        }
        this._lastChild = last;
        while (first != null) {
            first._parent = this;
            first = first._nextSibling;
        }
    }
    
    final void invalidateSpecialAttr(final Xobj newParent) {
        if (this.isAttr()) {
            if (this._name.equals(Locale._xsiType)) {
                if (this._parent != null) {
                    this._parent.disconnectNonRootUsers();
                }
                if (newParent != null) {
                    newParent.disconnectNonRootUsers();
                }
            }
            if (this._name.equals(Locale._xsiNil)) {
                if (this._parent != null) {
                    this._parent.invalidateNil();
                }
                if (newParent != null) {
                    newParent.invalidateNil();
                }
            }
        }
    }
    
    final void removeCharsHelper(final int p, final int cchRemove, final Xobj xTo, final int pTo, final boolean moveCurs, final boolean invalidate) {
        assert p > 0 && p < this.posMax() && p != this.posAfter() - 1;
        assert cchRemove > 0;
        assert this.cchRight(p) >= cchRemove;
        assert xTo != null;
        Cur next;
        for (Cur c = this.getEmbedded(); c != null; c = next) {
            next = c._next;
            assert c._xobj == this;
            if (c._pos >= p && c._pos < p + cchRemove) {
                if (moveCurs) {
                    c.moveToNoCheck(xTo, pTo + c._pos - p);
                }
                else {
                    c.nextChars(cchRemove - c._pos + p);
                }
            }
            if (c._xobj == this && c._pos >= p + cchRemove) {
                final Cur cur = c;
                cur._pos -= cchRemove;
            }
        }
        for (Bookmark b = this._bookmarks; b != null; b = b._next) {
            assert b._xobj == this;
            if (b._pos >= p && b._pos < p + cchRemove) {
                assert xTo != null;
                b.moveTo(xTo, pTo + b._pos - p);
            }
            if (b._xobj == this && b._pos >= p + cchRemove) {
                final Bookmark bookmark = b;
                bookmark._pos -= cchRemove;
            }
        }
        final int pa = this.posAfter();
        final CharUtil cu = this._locale.getCharUtil();
        if (p < pa) {
            this._srcValue = cu.removeChars(p - 1, cchRemove, this._srcValue, this._offValue, this._cchValue);
            this._offValue = cu._offSrc;
            this._cchValue = cu._cchSrc;
            if (invalidate) {
                this.invalidateUser();
                this.invalidateSpecialAttr(null);
            }
        }
        else {
            this._srcAfter = cu.removeChars(p - pa, cchRemove, this._srcAfter, this._offAfter, this._cchAfter);
            this._offAfter = cu._offSrc;
            this._cchAfter = cu._cchSrc;
            if (invalidate && this._parent != null) {
                this._parent.invalidateUser();
            }
        }
    }
    
    final void insertCharsHelper(final int p, final Object src, final int off, final int cch, final boolean invalidate) {
        assert p > 0;
        assert !(!this.isOccupied());
        final int pa = this.posAfter();
        if (p - ((p < pa) ? 1 : 2) < this._cchValue + this._cchAfter) {
            for (Cur c = this.getEmbedded(); c != null; c = c._next) {
                if (c._pos >= p) {
                    final Cur cur = c;
                    cur._pos += cch;
                }
            }
            for (Bookmark b = this._bookmarks; b != null; b = b._next) {
                if (b._pos >= p) {
                    final Bookmark bookmark = b;
                    bookmark._pos += cch;
                }
            }
        }
        final CharUtil cu = this._locale.getCharUtil();
        if (p < pa) {
            this._srcValue = cu.insertChars(p - 1, this._srcValue, this._offValue, this._cchValue, src, off, cch);
            this._offValue = cu._offSrc;
            this._cchValue = cu._cchSrc;
            if (invalidate) {
                this.invalidateUser();
                this.invalidateSpecialAttr(null);
            }
        }
        else {
            this._srcAfter = cu.insertChars(p - pa, this._srcAfter, this._offAfter, this._cchAfter, src, off, cch);
            this._offAfter = cu._offSrc;
            this._cchAfter = cu._cchSrc;
            if (invalidate && this._parent != null) {
                this._parent.invalidateUser();
            }
        }
    }
    
    Xobj copyNode(final Locale toLocale) {
        Xobj newParent = null;
        Xobj copy = null;
        Xobj x = this;
        while (true) {
            x.ensureOccupancy();
            final Xobj newX = x.newNode(toLocale);
            newX._srcValue = x._srcValue;
            newX._offValue = x._offValue;
            newX._cchValue = x._cchValue;
            newX._srcAfter = x._srcAfter;
            newX._offAfter = x._offAfter;
            newX._cchAfter = x._cchAfter;
            for (Bookmark b = x._bookmarks; b != null; b = b._next) {
                if (x.hasBookmark(CDataBookmark.CDATA_BOOKMARK.getKey(), b._pos)) {
                    newX.setBookmark(b._pos, CDataBookmark.CDATA_BOOKMARK.getKey(), CDataBookmark.CDATA_BOOKMARK);
                }
            }
            if (newParent == null) {
                copy = newX;
            }
            else {
                newParent.appendXobj(newX);
            }
            Xobj y = x;
            if ((x = x.walk(this, true)) == null) {
                break;
            }
            if (y == x._parent) {
                newParent = newX;
            }
            else {
                while (y._parent != x._parent) {
                    newParent = newParent._parent;
                    y = y._parent;
                }
            }
        }
        copy._srcAfter = null;
        copy._offAfter = 0;
        copy._cchAfter = 0;
        return copy;
    }
    
    String getCharsAsString(final int p, final int cch, final int wsr) {
        if (this.cchRight(p) == 0) {
            return "";
        }
        final Object src = this.getChars(p, cch);
        if (wsr == 1) {
            return CharUtil.getString(src, this._locale._offSrc, this._locale._cchSrc);
        }
        final Locale.ScrubBuffer scrub = Locale.getScrubBuffer(wsr);
        scrub.scrub(src, this._locale._offSrc, this._locale._cchSrc);
        return scrub.getResultAsString();
    }
    
    String getCharsAfterAsString(final int off, final int cch) {
        int offset = off + this._cchValue + 2;
        if (offset == this.posMax()) {
            offset = -1;
        }
        return this.getCharsAsString(offset, cch, 1);
    }
    
    String getCharsValueAsString(final int off, final int cch) {
        return this.getCharsAsString(off + 1, cch, 1);
    }
    
    String getValueAsString(final int wsr) {
        if (this.hasChildren()) {
            final Locale.ScrubBuffer scrub = Locale.getScrubBuffer(wsr);
            final Cur c = this.tempCur();
            c.push();
            c.next();
            while (!c.isAtEndOfLastPush()) {
                if (c.isText()) {
                    scrub.scrub(c.getChars(-1), c._offSrc, c._cchSrc);
                }
                if (c.isComment() || c.isProcinst()) {
                    c.skip();
                }
                else {
                    c.next();
                }
            }
            final String s = scrub.getResultAsString();
            c.release();
            return s;
        }
        final Object src = this.getFirstChars();
        if (wsr == 1) {
            final String s2 = CharUtil.getString(src, this._locale._offSrc, this._locale._cchSrc);
            final int cch = s2.length();
            if (cch > 0) {
                final Xobj lastAttr = this.lastAttr();
                assert ((lastAttr == null) ? this._cchValue : lastAttr._cchAfter) == cch;
                if (lastAttr != null) {
                    lastAttr._srcAfter = s2;
                    lastAttr._offAfter = 0;
                }
                else {
                    this._srcValue = s2;
                    this._offValue = 0;
                }
            }
            return s2;
        }
        final Locale.ScrubBuffer scrub2 = Locale.getScrubBuffer(wsr);
        scrub2.scrub(src, this._locale._offSrc, this._locale._cchSrc);
        return scrub2.getResultAsString();
    }
    
    String getValueAsString() {
        return this.getValueAsString(1);
    }
    
    Object getFirstChars() {
        this.ensureOccupancy();
        if (this._cchValue > 0) {
            return this.getChars(1, -1);
        }
        final Xobj lastAttr = this.lastAttr();
        if (lastAttr == null || lastAttr._cchAfter <= 0) {
            this._locale._offSrc = 0;
            this._locale._cchSrc = 0;
            return null;
        }
        return lastAttr.getChars(lastAttr.posAfter(), -1);
    }
    
    Object getChars(final int pos, final int cch, final Cur c) {
        final Object src = this.getChars(pos, cch);
        c._offSrc = this._locale._offSrc;
        c._cchSrc = this._locale._cchSrc;
        return src;
    }
    
    Object getChars(final int pos, int cch) {
        assert this.isNormal(pos);
        final int cchRight = this.cchRight(pos);
        if (cch < 0 || cch > cchRight) {
            cch = cchRight;
        }
        if (cch == 0) {
            this._locale._offSrc = 0;
            this._locale._cchSrc = 0;
            return null;
        }
        return this.getCharsHelper(pos, cch);
    }
    
    Object getCharsHelper(final int pos, final int cch) {
        assert cch > 0 && this.cchRight(pos) >= cch;
        final int pa = this.posAfter();
        Object src;
        if (pos >= pa) {
            src = this._srcAfter;
            this._locale._offSrc = this._offAfter + pos - pa;
        }
        else {
            src = this._srcValue;
            this._locale._offSrc = this._offValue + pos - 1;
        }
        this._locale._cchSrc = cch;
        return src;
    }
    
    final void setBit(final int mask) {
        this._bits |= mask;
    }
    
    final void clearBit(final int mask) {
        this._bits &= ~mask;
    }
    
    final boolean bitIsSet(final int mask) {
        return (this._bits & mask) != 0x0;
    }
    
    final boolean bitIsClear(final int mask) {
        return (this._bits & mask) == 0x0;
    }
    
    final boolean isVacant() {
        return this.bitIsSet(256);
    }
    
    final boolean isOccupied() {
        return this.bitIsClear(256);
    }
    
    final boolean inhibitDisconnect() {
        return this.bitIsSet(1024);
    }
    
    final boolean isStableUser() {
        return this.bitIsSet(512);
    }
    
    void invalidateNil() {
        if (this._user != null) {
            this._user.invalidate_nilvalue();
        }
    }
    
    void setStableType(final SchemaType type) {
        this.setStableUser(((TypeStoreUserFactory)type).createTypeStoreUser());
    }
    
    void setStableUser(final TypeStoreUser user) {
        this.disconnectNonRootUsers();
        this.disconnectUser();
        assert this._user == null;
        (this._user = user).attach_store(this);
        this.setBit(512);
    }
    
    void disconnectUser() {
        if (this._user != null && !this.inhibitDisconnect()) {
            this.ensureOccupancy();
            this._user.disconnect_store();
            this._user = null;
        }
    }
    
    void disconnectNonRootUsers() {
        Xobj next;
        for (Xobj x = this; x != null; x = next) {
            next = x.walk(this, x._user != null);
            if (!x.isRoot()) {
                x.disconnectUser();
            }
        }
    }
    
    void disconnectChildrenUsers() {
        Xobj next;
        for (Xobj x = this.walk(this, this._user == null); x != null; x = next) {
            next = x.walk(this, x._user != null);
            x.disconnectUser();
        }
    }
    
    final String namespaceForPrefix(String prefix, final boolean defaultAlwaysMapped) {
        if (prefix == null) {
            prefix = "";
        }
        if (prefix.equals("xml")) {
            return "http://www.w3.org/XML/1998/namespace";
        }
        if (prefix.equals("xmlns")) {
            return "http://www.w3.org/2000/xmlns/";
        }
        for (Xobj x = this; x != null; x = x._parent) {
            for (Xobj a = x._firstChild; a != null && a.isAttr(); a = a._nextSibling) {
                if (a.isXmlns() && a.getXmlnsPrefix().equals(prefix)) {
                    return a.getXmlnsUri();
                }
            }
        }
        return (defaultAlwaysMapped && prefix.length() == 0) ? "" : null;
    }
    
    final String prefixForNamespace(String ns, String suggestion, final boolean createIfMissing) {
        if (ns == null) {
            ns = "";
        }
        if (ns.equals("http://www.w3.org/XML/1998/namespace")) {
            return "xml";
        }
        if (ns.equals("http://www.w3.org/2000/xmlns/")) {
            return "xmlns";
        }
        Xobj base;
        for (base = this; !base.isContainer(); base = base.ensureParent()) {}
        if (ns.length() == 0) {
            final Xobj a = base.findXmlnsForPrefix("");
            if (a == null || a.getXmlnsUri().length() == 0) {
                return "";
            }
            if (!createIfMissing) {
                return null;
            }
            base.setAttr(this._locale.createXmlns(null), "");
            return "";
        }
        else {
            for (Xobj c = base; c != null; c = c._parent) {
                for (Xobj a2 = c.firstAttr(); a2 != null; a2 = a2.nextAttr()) {
                    if (a2.isXmlns() && a2.getXmlnsUri().equals(ns) && base.findXmlnsForPrefix(a2.getXmlnsPrefix()) == a2) {
                        return a2.getXmlnsPrefix();
                    }
                }
            }
            if (!createIfMissing) {
                return null;
            }
            if (suggestion != null && (suggestion.length() == 0 || suggestion.toLowerCase(java.util.Locale.ROOT).startsWith("xml") || base.findXmlnsForPrefix(suggestion) != null)) {
                suggestion = null;
            }
            if (suggestion == null) {
                final String prefixBase = suggestion = QNameHelper.suggestPrefix(ns);
                for (int i = 1; base.findXmlnsForPrefix(suggestion) != null; suggestion = prefixBase + i++) {}
            }
            for (Xobj c = base; !c.isRoot() && !c.ensureParent().isRoot(); c = c._parent) {}
            base.setAttr(this._locale.createXmlns(suggestion), ns);
            return suggestion;
        }
    }
    
    final QName getValueAsQName() {
        assert !this.hasChildren();
        final String value = this.getValueAsString(3);
        final int firstcolon = value.indexOf(58);
        String prefix;
        String localname;
        if (firstcolon >= 0) {
            prefix = value.substring(0, firstcolon);
            localname = value.substring(firstcolon + 1);
        }
        else {
            prefix = "";
            localname = value;
        }
        final String uri = this.namespaceForPrefix(prefix, true);
        if (uri == null) {
            return null;
        }
        return new QName(uri, localname);
    }
    
    final Xobj getAttr(final QName name) {
        for (Xobj x = this._firstChild; x != null && x.isAttr(); x = x._nextSibling) {
            if (x._name.equals(name)) {
                return x;
            }
        }
        return null;
    }
    
    final QName getXsiTypeName() {
        assert this.isContainer();
        final Xobj a = this.getAttr(Locale._xsiType);
        return (a == null) ? null : a.getValueAsQName();
    }
    
    final XmlObject getObject() {
        return this.isUserNode() ? ((XmlObject)this.getUser()) : null;
    }
    
    final TypeStoreUser getUser() {
        assert this.isUserNode();
        assert !this.isRoot() && !this.isStableUser();
        if (this._user == null) {
            final TypeStoreUser parentUser = (this._parent == null) ? ((TypeStoreUserFactory)XmlBeans.NO_TYPE).createTypeStoreUser() : this._parent.getUser();
            (this._user = (this.isElem() ? parentUser.create_element_user(this._name, this.getXsiTypeName()) : parentUser.create_attribute_user(this._name))).attach_store(this);
        }
        return this._user;
    }
    
    final void invalidateUser() {
        assert this.isValid();
        assert !(!this.isUserNode());
        if (this._user != null) {
            this._user.invalidate_value();
        }
    }
    
    final void ensureOccupancy() {
        assert this.isValid();
        if (this.isVacant()) {
            assert this.isUserNode();
            this.clearBit(256);
            final TypeStoreUser user = this._user;
            this._user = null;
            final String value = user.build_text(this);
            final long saveVersion = this._locale._versionAll;
            final long saveVersionSansText = this._locale._versionSansText;
            this.setValue(value);
            assert saveVersionSansText == this._locale._versionSansText;
            this._locale._versionAll = saveVersion;
            assert this._user == null;
            this._user = user;
        }
    }
    
    private void setValue(final String val) {
        assert CharUtil.isValid(val, 0, val.length());
        if (val.length() <= 0) {
            return;
        }
        this._locale.notifyChange();
        final Xobj lastAttr = this.lastAttr();
        int startPos = 1;
        Xobj charOwner = this;
        if (lastAttr != null) {
            charOwner = lastAttr;
            startPos = charOwner.posAfter();
        }
        charOwner.insertCharsHelper(startPos, val, 0, val.length(), true);
    }
    
    @Override
    public SchemaTypeLoader get_schematypeloader() {
        return this._locale._schemaTypeLoader;
    }
    
    @Override
    public XmlLocale get_locale() {
        return this._locale;
    }
    
    @Override
    public Object get_root_object() {
        return this._locale;
    }
    
    @Override
    public boolean is_attribute() {
        assert this.isValid();
        return this.isAttr();
    }
    
    @Override
    public boolean validate_on_set() {
        assert this.isValid();
        return this._locale._validateOnSet;
    }
    
    @Override
    public void invalidate_text() {
        this._locale.enter();
        try {
            assert this.isValid();
            if (this.isOccupied()) {
                if (this.hasTextNoEnsureOccupancy() || this.hasChildren()) {
                    final TypeStoreUser user = this._user;
                    this._user = null;
                    final Cur c = this.tempCur();
                    c.moveNodeContents(null, false);
                    c.release();
                    assert this._user == null;
                    this._user = user;
                }
                this.setBit(256);
            }
            assert this.isValid();
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public String fetch_text(final int wsr) {
        this._locale.enter();
        try {
            assert this.isValid() && this.isOccupied();
            return this.getValueAsString(wsr);
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public XmlCursor new_cursor() {
        this._locale.enter();
        try {
            final Cur c = this.tempCur();
            final XmlCursor xc = new Cursor(c);
            c.release();
            return xc;
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public SchemaField get_schema_field() {
        assert this.isValid();
        if (this.isRoot()) {
            return null;
        }
        final TypeStoreUser parentUser = this.ensureParent().getUser();
        if (this.isAttr()) {
            return parentUser.get_attribute_field(this._name);
        }
        assert this.isElem();
        final TypeStoreVisitor visitor = parentUser.new_visitor();
        if (visitor == null) {
            return null;
        }
        Xobj x = this._parent._firstChild;
        while (true) {
            if (x.isElem()) {
                visitor.visit(x._name);
                if (x == this) {
                    break;
                }
            }
            x = x._nextSibling;
        }
        return visitor.get_schema_field();
    }
    
    @Override
    public void validate(final ValidatorListener eventSink) {
        this._locale.enter();
        try {
            final Cur c = this.tempCur();
            new Validate(c, eventSink);
            c.release();
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public TypeStoreUser change_type(final SchemaType type) {
        this._locale.enter();
        try {
            final Cur c = this.tempCur();
            c.setType(type, false);
            c.release();
        }
        finally {
            this._locale.exit();
        }
        return this.getUser();
    }
    
    @Override
    public TypeStoreUser substitute(final QName name, final SchemaType type) {
        this._locale.enter();
        try {
            final Cur c = this.tempCur();
            c.setSubstitution(name, type);
            c.release();
        }
        finally {
            this._locale.exit();
        }
        return this.getUser();
    }
    
    @Override
    public QName get_xsi_type() {
        return this.getXsiTypeName();
    }
    
    @Override
    public void store_text(final String text) {
        this._locale.enter();
        final TypeStoreUser user = this._user;
        this._user = null;
        try {
            final Cur c = this.tempCur();
            c.moveNodeContents(null, false);
            if (text != null && text.length() > 0) {
                c.next();
                c.insertString(text);
            }
            c.release();
        }
        finally {
            assert this._user == null;
            this._user = user;
            this._locale.exit();
        }
    }
    
    @Override
    public int compute_flags() {
        if (this.isRoot()) {
            return 0;
        }
        final TypeStoreUser parentUser = this.ensureParent().getUser();
        if (this.isAttr()) {
            return parentUser.get_attributeflags(this._name);
        }
        final int f = parentUser.get_elementflags(this._name);
        if (f != -1) {
            return f;
        }
        final TypeStoreVisitor visitor = parentUser.new_visitor();
        if (visitor == null) {
            return 0;
        }
        Xobj x = this._parent._firstChild;
        while (true) {
            if (x.isElem()) {
                visitor.visit(x._name);
                if (x == this) {
                    break;
                }
            }
            x = x._nextSibling;
        }
        return visitor.get_elementflags();
    }
    
    @Override
    public String compute_default_text() {
        if (this.isRoot()) {
            return null;
        }
        final TypeStoreUser parentUser = this.ensureParent().getUser();
        if (this.isAttr()) {
            return parentUser.get_default_attribute_text(this._name);
        }
        final String result = parentUser.get_default_element_text(this._name);
        if (result != null) {
            return result;
        }
        final TypeStoreVisitor visitor = parentUser.new_visitor();
        if (visitor == null) {
            return null;
        }
        Xobj x = this._parent._firstChild;
        while (true) {
            if (x.isElem()) {
                visitor.visit(x._name);
                if (x == this) {
                    break;
                }
            }
            x = x._nextSibling;
        }
        return visitor.get_default_text();
    }
    
    @Override
    public boolean find_nil() {
        if (this.isAttr()) {
            return false;
        }
        this._locale.enter();
        try {
            final Xobj a = this.getAttr(Locale._xsiNil);
            if (a == null) {
                return false;
            }
            final String value = a.getValueAsString(3);
            return value.equals("true") || value.equals("1");
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public void invalidate_nil() {
        if (this.isAttr()) {
            return;
        }
        this._locale.enter();
        try {
            if (!this._user.build_nil()) {
                this.removeAttr(Locale._xsiNil);
            }
            else {
                this.setAttr(Locale._xsiNil, "true");
            }
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public int count_elements(final QName name) {
        return this._locale.count(this, name, null);
    }
    
    @Override
    public int count_elements(final QNameSet names) {
        return this._locale.count(this, null, names);
    }
    
    @Override
    public TypeStoreUser find_element_user(final QName name, int i) {
        for (Xobj x = this._firstChild; x != null; x = x._nextSibling) {
            if (x.isElem() && x._name.equals(name) && --i < 0) {
                return x.getUser();
            }
        }
        return null;
    }
    
    @Override
    public TypeStoreUser find_element_user(final QNameSet names, int i) {
        for (Xobj x = this._firstChild; x != null; x = x._nextSibling) {
            if (x.isElem() && names.contains(x._name) && --i < 0) {
                return x.getUser();
            }
        }
        return null;
    }
    
    @Override
    public <T extends XmlObject> void find_all_element_users(final QName name, final List<T> fillMeUp) {
        for (Xobj x = this._firstChild; x != null; x = x._nextSibling) {
            if (x.isElem() && x._name.equals(name)) {
                fillMeUp.add((T)x.getUser());
            }
        }
    }
    
    @Override
    public <T extends XmlObject> void find_all_element_users(final QNameSet names, final List<T> fillMeUp) {
        for (Xobj x = this._firstChild; x != null; x = x._nextSibling) {
            if (x.isElem() && names.contains(x._name)) {
                fillMeUp.add((T)x.getUser());
            }
        }
    }
    
    private static TypeStoreUser insertElement(final QName name, final Xobj x, final int pos) {
        x._locale.enter();
        try {
            final Cur c = x._locale.tempCur();
            c.moveTo(x, pos);
            c.createElement(name);
            final TypeStoreUser user = c.getUser();
            c.release();
            return user;
        }
        finally {
            x._locale.exit();
        }
    }
    
    @Override
    public TypeStoreUser insert_element_user(final QName name, final int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (!this.isContainer()) {
            throw new IllegalStateException();
        }
        final Xobj x = this._locale.findNthChildElem(this, name, null, i);
        if (x != null) {
            return insertElement(name, x, 0);
        }
        if (i > this._locale.count(this, name, null) + 1) {
            throw new IndexOutOfBoundsException();
        }
        return this.add_element_user(name);
    }
    
    @Override
    public TypeStoreUser insert_element_user(final QNameSet names, final QName name, final int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (!this.isContainer()) {
            throw new IllegalStateException();
        }
        final Xobj x = this._locale.findNthChildElem(this, null, names, i);
        if (x != null) {
            return insertElement(name, x, 0);
        }
        if (i > this._locale.count(this, null, names) + 1) {
            throw new IndexOutOfBoundsException();
        }
        return this.add_element_user(name);
    }
    
    @Override
    public TypeStoreUser add_element_user(final QName name) {
        if (!this.isContainer()) {
            throw new IllegalStateException();
        }
        QNameSet endSet = null;
        boolean gotEndSet = false;
        Xobj candidate = null;
        for (Xobj x = this._lastChild; x != null; x = x._prevSibling) {
            if (x.isContainer()) {
                if (x._name.equals(name)) {
                    break;
                }
                if (!gotEndSet) {
                    endSet = this._user.get_element_ending_delimiters(name);
                    gotEndSet = true;
                }
                if (endSet == null || endSet.contains(x._name)) {
                    candidate = x;
                }
            }
        }
        return (candidate == null) ? insertElement(name, this, -1) : insertElement(name, candidate, 0);
    }
    
    private static void removeElement(final Xobj x) {
        if (x == null) {
            throw new IndexOutOfBoundsException();
        }
        x._locale.enter();
        try {
            final Cur c = x.tempCur();
            c.moveNode(null);
            c.release();
        }
        finally {
            x._locale.exit();
        }
    }
    
    @Override
    public void remove_element(final QName name, int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (!this.isContainer()) {
            throw new IllegalStateException();
        }
        Xobj x;
        for (x = this._firstChild; x != null && (!x.isElem() || !x._name.equals(name) || --i >= 0); x = x._nextSibling) {}
        removeElement(x);
    }
    
    @Override
    public void remove_element(final QNameSet names, int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (!this.isContainer()) {
            throw new IllegalStateException();
        }
        Xobj x;
        for (x = this._firstChild; x != null && (!x.isElem() || !names.contains(x._name) || --i >= 0); x = x._nextSibling) {}
        removeElement(x);
    }
    
    @Override
    public TypeStoreUser find_attribute_user(final QName name) {
        final Xobj a = this.getAttr(name);
        return (a == null) ? null : a.getUser();
    }
    
    @Override
    public TypeStoreUser add_attribute_user(final QName name) {
        if (this.getAttr(name) != null) {
            throw new IndexOutOfBoundsException();
        }
        this._locale.enter();
        try {
            return this.setAttr(name, "").getUser();
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public void remove_attribute(final QName name) {
        this._locale.enter();
        try {
            if (!this.removeAttr(name)) {
                throw new IndexOutOfBoundsException();
            }
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public TypeStoreUser copy_contents_from(final TypeStore source) {
        final Xobj xSrc = (Xobj)source;
        if (xSrc == this) {
            return this.getUser();
        }
        this._locale.enter();
        try {
            xSrc._locale.enter();
            final Cur c = this.tempCur();
            try {
                final Cur cSrc1 = xSrc.tempCur();
                final Map<String, String> sourceNamespaces = Locale.getAllNamespaces(cSrc1, null);
                cSrc1.release();
                if (this.isAttr()) {
                    final Cur cSrc2 = xSrc.tempCur();
                    final String value = Locale.getTextValue(cSrc2);
                    cSrc2.release();
                    c.setValue(value);
                }
                else {
                    this.disconnectChildrenUsers();
                    assert !this.inhibitDisconnect();
                    this.setBit(1024);
                    final QName xsiType = this.isContainer() ? this.getXsiTypeName() : null;
                    final Xobj copy = xSrc.copyNode(this._locale);
                    Cur.moveNodeContents(this, null, true);
                    c.next();
                    Cur.moveNodeContents(copy, c, true);
                    c.moveTo(this);
                    if (xsiType != null) {
                        c.setXsiType(xsiType);
                    }
                    assert this.inhibitDisconnect();
                    this.clearBit(1024);
                }
                if (sourceNamespaces != null) {
                    if (!c.isContainer()) {
                        c.toParent();
                    }
                    Locale.applyNamespaces(c, sourceNamespaces);
                }
            }
            finally {
                c.release();
                xSrc._locale.exit();
            }
        }
        finally {
            this._locale.exit();
        }
        return this.getUser();
    }
    
    @Override
    public TypeStoreUser copy(final SchemaTypeLoader stl, final SchemaType type, XmlOptions options) {
        options = XmlOptions.maskNull(options);
        SchemaType sType = options.getDocumentType();
        if (sType == null) {
            sType = ((type == null) ? XmlObject.type : type);
        }
        Locale locale = this.locale();
        if (options.isCopyUseNewSynchronizationDomain()) {
            locale = Locale.getLocale(stl, options);
        }
        final boolean isFragment = !sType.isDocumentType() && (!sType.isNoType() || !(this instanceof DocumentXobj));
        final Xobj destination = Cur.createDomDocumentRootXobj(locale, isFragment);
        locale.enter();
        try {
            final Cur c = destination.tempCur();
            c.setType(type);
            c.release();
        }
        finally {
            locale.exit();
        }
        return destination.copy_contents_from(this);
    }
    
    @Override
    public void array_setter(final XmlObject[] sources, final QName elementName) {
        this._locale.enter();
        try {
            final int m = sources.length;
            final List<Xobj> copies = new ArrayList<Xobj>();
            final List<SchemaType> types = new ArrayList<SchemaType>();
            Xobj x = null;
            for (final XmlObject source : sources) {
                if (source == null) {
                    throw new IllegalArgumentException("Array element null");
                }
                if (source.isImmutable()) {
                    copies.add(null);
                    types.add(null);
                }
                else {
                    x = (Xobj)((TypeStoreUser)source).get_store();
                    if (x._locale == this._locale) {
                        copies.add(x.copyNode(this._locale));
                    }
                    else {
                        x._locale.enter();
                        try {
                            copies.add(x.copyNode(this._locale));
                        }
                        finally {
                            x._locale.exit();
                        }
                    }
                    types.add(source.schemaType());
                }
            }
            int n;
            for (n = this.count_elements(elementName); n > m; --n) {
                this.remove_element(elementName, m);
            }
            while (m > n) {
                this.add_element_user(elementName);
                ++n;
            }
            assert m == n;
            final List<XmlObject> elementsUser = new ArrayList<XmlObject>();
            this.find_all_element_users(elementName, elementsUser);
            final List<Xobj> elements = elementsUser.stream().map(x -> (TypeStoreUser)x).map((Function<? super Object, ?>)TypeStoreUser::get_store).map(x -> x).collect((Collector<? super Object, ?, List<Xobj>>)Collectors.toList());
            assert elements.size() == n;
            final Cur c = this.tempCur();
            for (int i = 0; i < n; ++i) {
                final Xobj x2 = elements.get(i);
                if (sources[i].isImmutable()) {
                    x2.getObject().set(sources[i]);
                }
                else {
                    Cur.moveNodeContents(x2, null, true);
                    c.moveTo(x2);
                    c.next();
                    Cur.moveNodeContents(copies.get(i), c, true);
                    x2.change_type(types.get(i));
                }
            }
            c.release();
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public void visit_elements(final TypeStoreVisitor visitor) {
        throw new RuntimeException("Not implemeneted");
    }
    
    @Override
    public XmlObject[] exec_query(final String queryExpr, final XmlOptions options) {
        this._locale.enter();
        try {
            final Cur c = this.tempCur();
            final XmlObject[] result = XPathFactory.objectExecQuery(c, queryExpr, options);
            c.release();
            return result;
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public String find_prefix_for_nsuri(final String nsuri, final String suggested_prefix) {
        this._locale.enter();
        try {
            return this.prefixForNamespace(nsuri, suggested_prefix, true);
        }
        finally {
            this._locale.exit();
        }
    }
    
    @Override
    public String getNamespaceForPrefix(final String prefix) {
        return this.namespaceForPrefix(prefix, true);
    }
}
