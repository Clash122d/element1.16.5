// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core;

import java.io.ObjectStreamException;
import java.io.ObjectInput;
import java.io.IOException;
import java.io.ObjectOutput;
import java.io.Externalizable;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.io.NumberInput;
import java.io.Serializable;

public class JsonPointer implements Serializable
{
    public static final char ESC = '~';
    public static final String ESC_SLASH = "~1";
    public static final String ESC_TILDE = "~0";
    private static final long serialVersionUID = 1L;
    public static final char SEPARATOR = '/';
    protected static final JsonPointer EMPTY;
    protected final JsonPointer _nextSegment;
    protected volatile JsonPointer _head;
    protected final String _asString;
    protected final int _asStringOffset;
    protected final String _matchingPropertyName;
    protected final int _matchingElementIndex;
    protected int _hashCode;
    
    protected JsonPointer() {
        this._nextSegment = null;
        this._matchingPropertyName = null;
        this._matchingElementIndex = -1;
        this._asString = "";
        this._asStringOffset = 0;
    }
    
    protected JsonPointer(final String fullString, final int fullStringOffset, final String segment, final JsonPointer next) {
        this._asString = fullString;
        this._asStringOffset = fullStringOffset;
        this._nextSegment = next;
        this._matchingPropertyName = segment;
        this._matchingElementIndex = _parseIndex(segment);
    }
    
    protected JsonPointer(final String fullString, final int fullStringOffset, final String segment, final int matchIndex, final JsonPointer next) {
        this._asString = fullString;
        this._asStringOffset = fullStringOffset;
        this._nextSegment = next;
        this._matchingPropertyName = segment;
        this._matchingElementIndex = matchIndex;
    }
    
    public static JsonPointer compile(final String expr) throws IllegalArgumentException {
        if (expr == null || expr.length() == 0) {
            return JsonPointer.EMPTY;
        }
        if (expr.charAt(0) != '/') {
            throw new IllegalArgumentException("Invalid input: JSON Pointer expression must start with '/': \"" + expr + "\"");
        }
        return _parseTail(expr);
    }
    
    public static JsonPointer valueOf(final String expr) {
        return compile(expr);
    }
    
    public static JsonPointer empty() {
        return JsonPointer.EMPTY;
    }
    
    public static JsonPointer forPath(JsonStreamContext context, final boolean includeRoot) {
        if (context == null) {
            return JsonPointer.EMPTY;
        }
        if (!context.hasPathSegment() && (!includeRoot || !context.inRoot() || !context.hasCurrentIndex())) {
            context = context.getParent();
        }
        PointerSegment next = null;
        int approxLength = 0;
        while (context != null) {
            if (context.inObject()) {
                String propName = context.getCurrentName();
                if (propName == null) {
                    propName = "";
                }
                approxLength += 2 + propName.length();
                next = new PointerSegment(next, propName, -1);
            }
            else if (context.inArray() || includeRoot) {
                final int ix = context.getCurrentIndex();
                approxLength += 6;
                next = new PointerSegment(next, null, ix);
            }
            context = context.getParent();
        }
        if (next == null) {
            return JsonPointer.EMPTY;
        }
        final StringBuilder pathBuilder = new StringBuilder(approxLength);
        PointerSegment last = null;
        while (next != null) {
            last = next;
            next.pathOffset = pathBuilder.length();
            pathBuilder.append('/');
            if (next.property != null) {
                _appendEscaped(pathBuilder, next.property);
            }
            else {
                pathBuilder.append(next.index);
            }
            next = next.next;
        }
        final String fullPath = pathBuilder.toString();
        PointerSegment currSegment = last;
        JsonPointer currPtr = JsonPointer.EMPTY;
        while (currSegment != null) {
            if (currSegment.property != null) {
                currPtr = new JsonPointer(fullPath, currSegment.pathOffset, currSegment.property, currPtr);
            }
            else {
                final int index = currSegment.index;
                currPtr = new JsonPointer(fullPath, currSegment.pathOffset, String.valueOf(index), index, currPtr);
            }
            currSegment = currSegment.prev;
        }
        return currPtr;
    }
    
    private static void _appendEscaped(final StringBuilder sb, final String segment) {
        for (int i = 0, end = segment.length(); i < end; ++i) {
            final char c = segment.charAt(i);
            if (c == '/') {
                sb.append("~1");
            }
            else if (c == '~') {
                sb.append("~0");
            }
            else {
                sb.append(c);
            }
        }
    }
    
    public int length() {
        return this._asString.length() - this._asStringOffset;
    }
    
    public boolean matches() {
        return this._nextSegment == null;
    }
    
    public String getMatchingProperty() {
        return this._matchingPropertyName;
    }
    
    public int getMatchingIndex() {
        return this._matchingElementIndex;
    }
    
    public boolean mayMatchProperty() {
        return this._matchingPropertyName != null;
    }
    
    public boolean mayMatchElement() {
        return this._matchingElementIndex >= 0;
    }
    
    public JsonPointer last() {
        JsonPointer current = this;
        if (current == JsonPointer.EMPTY) {
            return null;
        }
        JsonPointer next;
        while ((next = current._nextSegment) != JsonPointer.EMPTY) {
            current = next;
        }
        return current;
    }
    
    public JsonPointer append(final JsonPointer tail) {
        if (this == JsonPointer.EMPTY) {
            return tail;
        }
        if (tail == JsonPointer.EMPTY) {
            return this;
        }
        final String currentJsonPointer = this.toString();
        return compile(currentJsonPointer + tail.toString());
    }
    
    public JsonPointer appendProperty(final String property) {
        if (property == null) {
            return this;
        }
        final StringBuilder sb = this.toStringBuilder(property.length() + 2).append('/');
        _appendEscaped(sb, property);
        return compile(sb.toString());
    }
    
    public JsonPointer appendIndex(final int index) {
        if (index < 0) {
            throw new IllegalArgumentException("Negative index cannot be appended");
        }
        return compile(this.toStringBuilder(8).append('/').append(index).toString());
    }
    
    public boolean matchesProperty(final String name) {
        return this._nextSegment != null && this._matchingPropertyName.equals(name);
    }
    
    public JsonPointer matchProperty(final String name) {
        if (this._nextSegment != null && this._matchingPropertyName.equals(name)) {
            return this._nextSegment;
        }
        return null;
    }
    
    public boolean matchesElement(final int index) {
        return index == this._matchingElementIndex && index >= 0;
    }
    
    public JsonPointer matchElement(final int index) {
        if (index != this._matchingElementIndex || index < 0) {
            return null;
        }
        return this._nextSegment;
    }
    
    public JsonPointer tail() {
        return this._nextSegment;
    }
    
    public JsonPointer head() {
        JsonPointer h = this._head;
        if (h == null) {
            if (this != JsonPointer.EMPTY) {
                h = this._constructHead();
            }
            this._head = h;
        }
        return h;
    }
    
    @Override
    public String toString() {
        if (this._asStringOffset <= 0) {
            return this._asString;
        }
        return this._asString.substring(this._asStringOffset);
    }
    
    protected StringBuilder toStringBuilder(final int slack) {
        if (this._asStringOffset <= 0) {
            return new StringBuilder(this._asString);
        }
        final int len = this._asString.length();
        final StringBuilder sb = new StringBuilder(len - this._asStringOffset + slack);
        sb.append(this._asString, this._asStringOffset, len);
        return sb;
    }
    
    @Override
    public int hashCode() {
        int h = this._hashCode;
        if (h == 0) {
            h = this.toString().hashCode();
            if (h == 0) {
                h = -1;
            }
            this._hashCode = h;
        }
        return h;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof JsonPointer)) {
            return false;
        }
        final JsonPointer other = (JsonPointer)o;
        return this._compare(this._asString, this._asStringOffset, other._asString, other._asStringOffset);
    }
    
    private final boolean _compare(final String str1, int offset1, final String str2, int offset2) {
        final int end1 = str1.length();
        if (end1 - offset1 != str2.length() - offset2) {
            return false;
        }
        while (offset1 < end1) {
            if (str1.charAt(offset1++) != str2.charAt(offset2++)) {
                return false;
            }
        }
        return true;
    }
    
    private static final int _parseIndex(final String str) {
        final int len = str.length();
        if (len == 0 || len > 10) {
            return -1;
        }
        char c = str.charAt(0);
        if (c <= '0') {
            return (len == 1 && c == '0') ? 0 : -1;
        }
        if (c > '9') {
            return -1;
        }
        for (int i = 1; i < len; ++i) {
            c = str.charAt(i);
            if (c > '9' || c < '0') {
                return -1;
            }
        }
        if (len != 10) {
            return NumberInput.parseInt(str);
        }
        final long l = Long.parseLong(str);
        if (l > 2147483647L) {
            return -1;
        }
        return (int)l;
    }
    
    protected static JsonPointer _parseTail(final String fullPath) {
        PointerParent parent = null;
        int i = 1;
        final int end = fullPath.length();
        int startOffset = 0;
        while (i < end) {
            final char c = fullPath.charAt(i);
            if (c == '/') {
                parent = new PointerParent(parent, startOffset, fullPath.substring(startOffset + 1, i));
                startOffset = i;
                ++i;
            }
            else {
                ++i;
                if (c != '~' || i >= end) {
                    continue;
                }
                final StringBuilder sb = new StringBuilder(32);
                i = _extractEscapedSegment(fullPath, startOffset + 1, i, sb);
                final String segment = sb.toString();
                if (i < 0) {
                    return _buildPath(fullPath, startOffset, segment, parent);
                }
                parent = new PointerParent(parent, startOffset, segment);
                startOffset = i;
                ++i;
            }
        }
        return _buildPath(fullPath, startOffset, fullPath.substring(startOffset + 1), parent);
    }
    
    private static JsonPointer _buildPath(final String fullPath, final int fullPathOffset, final String segment, PointerParent parent) {
        JsonPointer curr = new JsonPointer(fullPath, fullPathOffset, segment, JsonPointer.EMPTY);
        while (parent != null) {
            curr = new JsonPointer(fullPath, parent.fullPathOffset, parent.segment, curr);
            parent = parent.parent;
        }
        return curr;
    }
    
    protected static int _extractEscapedSegment(final String input, final int firstCharOffset, int i, final StringBuilder sb) {
        final int end = input.length();
        final int toCopy = i - 1 - firstCharOffset;
        if (toCopy > 0) {
            sb.append(input, firstCharOffset, i - 1);
        }
        _appendEscape(sb, input.charAt(i++));
        while (i < end) {
            final char c = input.charAt(i);
            if (c == '/') {
                return i;
            }
            ++i;
            if (c == '~' && i < end) {
                _appendEscape(sb, input.charAt(i++));
            }
            else {
                sb.append(c);
            }
        }
        return -1;
    }
    
    private static void _appendEscape(final StringBuilder sb, char c) {
        if (c == '0') {
            c = '~';
        }
        else if (c == '1') {
            c = '/';
        }
        else {
            sb.append('~');
        }
        sb.append(c);
    }
    
    protected JsonPointer _constructHead() {
        final JsonPointer last = this.last();
        if (last == this) {
            return JsonPointer.EMPTY;
        }
        final int suffixLength = last.length();
        final JsonPointer next = this._nextSegment;
        final String fullString = this.toString();
        return new JsonPointer(fullString.substring(0, fullString.length() - suffixLength), 0, this._matchingPropertyName, this._matchingElementIndex, next._constructHead(suffixLength, last));
    }
    
    protected JsonPointer _constructHead(final int suffixLength, final JsonPointer last) {
        if (this == last) {
            return JsonPointer.EMPTY;
        }
        final JsonPointer next = this._nextSegment;
        final String str = this.toString();
        return new JsonPointer(str.substring(0, str.length() - suffixLength), 0, this._matchingPropertyName, this._matchingElementIndex, next._constructHead(suffixLength, last));
    }
    
    private Object writeReplace() {
        return new Serialization(this.toString());
    }
    
    static {
        EMPTY = new JsonPointer();
    }
    
    private static class PointerParent
    {
        public final PointerParent parent;
        public final int fullPathOffset;
        public final String segment;
        
        PointerParent(final PointerParent pp, final int fpo, final String sgm) {
            this.parent = pp;
            this.fullPathOffset = fpo;
            this.segment = sgm;
        }
    }
    
    private static class PointerSegment
    {
        public final PointerSegment next;
        public final String property;
        public final int index;
        public int pathOffset;
        public PointerSegment prev;
        
        public PointerSegment(final PointerSegment next, final String pn, final int ix) {
            this.next = next;
            this.property = pn;
            this.index = ix;
            if (next != null) {
                next.prev = this;
            }
        }
    }
    
    static class Serialization implements Externalizable
    {
        private String _fullPath;
        
        public Serialization() {
        }
        
        Serialization(final String fullPath) {
            this._fullPath = fullPath;
        }
        
        @Override
        public void writeExternal(final ObjectOutput out) throws IOException {
            out.writeUTF(this._fullPath);
        }
        
        @Override
        public void readExternal(final ObjectInput in) throws IOException, ClassNotFoundException {
            this._fullPath = in.readUTF();
        }
        
        private Object readResolve() throws ObjectStreamException {
            return JsonPointer.compile(this._fullPath);
        }
    }
}
