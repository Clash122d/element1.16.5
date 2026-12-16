// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.soap;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.PrefixResolver;
import org.apache.xmlbeans.impl.values.XmlValueOutOfRangeException;
import org.apache.xmlbeans.impl.common.XmlWhitespace;
import java.util.List;
import java.util.function.ToIntFunction;
import java.util.ArrayList;
import java.util.Arrays;
import javax.xml.namespace.QName;

public final class SOAPArrayType
{
    private QName _type;
    private int[] _ranks;
    private int[] _dimensions;
    private static final int[] EMPTY_INT_ARRAY;
    
    public boolean isSameRankAs(final SOAPArrayType otherType) {
        return Arrays.equals(this._ranks, otherType._ranks) && this._dimensions.length == otherType._dimensions.length;
    }
    
    private static int[] internalParseCommaIntString(final String csl) {
        final List<String> dimStrings = new ArrayList<String>();
        int i = 0;
        while (true) {
            final int j = csl.indexOf(44, i);
            if (j < 0) {
                break;
            }
            dimStrings.add(csl.substring(i, j));
            i = j + 1;
        }
        dimStrings.add(csl.substring(i));
        return dimStrings.stream().mapToInt((ToIntFunction<? super Object>)SOAPArrayType::collapseDimString).toArray();
    }
    
    private static int collapseDimString(final String dimString2) {
        final String dimString3 = XmlWhitespace.collapse(dimString2, 3);
        try {
            return ("*".equals(dimString3) || dimString3.isEmpty()) ? -1 : Integer.parseInt(dimString3);
        }
        catch (final Exception e) {
            throw new XmlValueOutOfRangeException("Malformed integer in SOAP array index");
        }
    }
    
    public SOAPArrayType(final String s, final PrefixResolver m) {
        final int firstbrace = s.indexOf(91);
        if (firstbrace < 0) {
            throw new XmlValueOutOfRangeException();
        }
        final String firstpart = XmlWhitespace.collapse(s.substring(0, firstbrace), 3);
        final int firstcolon = firstpart.indexOf(58);
        String prefix = "";
        if (firstcolon >= 0) {
            prefix = firstpart.substring(0, firstcolon);
        }
        final String uri = m.getNamespaceForPrefix(prefix);
        if (uri == null) {
            throw new XmlValueOutOfRangeException();
        }
        this._type = QNameHelper.forLNS(firstpart.substring(firstcolon + 1), uri);
        this.initDimensions(s, firstbrace);
    }
    
    public SOAPArrayType(final QName name, String dimensions) {
        final int firstbrace = dimensions.indexOf(91);
        if (firstbrace < 0) {
            this._type = name;
            this._ranks = SOAPArrayType.EMPTY_INT_ARRAY;
            dimensions = XmlWhitespace.collapse(dimensions, 3);
            final String[] dimStrings = dimensions.split(" ");
            for (int i = 0; i < dimStrings.length; ++i) {
                final String dimString = dimStrings[i];
                if (dimString.equals("*")) {
                    this._dimensions[i] = -1;
                }
                else {
                    try {
                        this._dimensions[i] = Integer.parseInt(dimStrings[i]);
                    }
                    catch (final Exception e) {
                        throw new XmlValueOutOfRangeException();
                    }
                }
            }
        }
        else {
            this._type = name;
            this.initDimensions(dimensions, firstbrace);
        }
    }
    
    public SOAPArrayType(final SOAPArrayType nested, final int[] dimensions) {
        this._type = nested._type;
        this._ranks = new int[nested._ranks.length + 1];
        System.arraycopy(nested._ranks, 0, this._ranks, 0, nested._ranks.length);
        this._ranks[this._ranks.length - 1] = nested._dimensions.length;
        System.arraycopy(dimensions, 0, this._dimensions = new int[dimensions.length], 0, dimensions.length);
    }
    
    private void initDimensions(final String s, final int firstbrace) {
        final List<String> braces = new ArrayList<String>();
        int lastbrace = -1;
        for (int i = firstbrace; i >= 0; i = s.indexOf(91, lastbrace)) {
            lastbrace = s.indexOf(93, i);
            if (lastbrace < 0) {
                throw new XmlValueOutOfRangeException();
            }
            braces.add(s.substring(i + 1, lastbrace));
        }
        final String trailer = s.substring(lastbrace + 1);
        if (!XmlWhitespace.isAllSpace(trailer)) {
            throw new XmlValueOutOfRangeException();
        }
        this._ranks = new int[braces.size() - 1];
        for (int j = 0; j < this._ranks.length; ++j) {
            final String commas = braces.get(j);
            int commacount = 0;
            for (int k = 0; k < commas.length(); ++k) {
                final char ch = commas.charAt(k);
                if (ch == ',') {
                    ++commacount;
                }
                else if (!XmlWhitespace.isSpace(ch)) {
                    throw new XmlValueOutOfRangeException();
                }
            }
            this._ranks[j] = commacount + 1;
        }
        this._dimensions = internalParseCommaIntString(braces.get(braces.size() - 1));
    }
    
    public QName getQName() {
        return this._type;
    }
    
    public int[] getRanks() {
        final int[] result = new int[this._ranks.length];
        System.arraycopy(this._ranks, 0, result, 0, result.length);
        return result;
    }
    
    public int[] getDimensions() {
        final int[] result = new int[this._dimensions.length];
        System.arraycopy(this._dimensions, 0, result, 0, result.length);
        return result;
    }
    
    public boolean containsNestedArrays() {
        return this._ranks.length > 0;
    }
    
    public String soap11DimensionString() {
        return this.soap11DimensionString(this._dimensions);
    }
    
    public String soap11DimensionString(final int[] actualDimensions) {
        final StringBuilder sb = new StringBuilder();
        for (final int rank : this._ranks) {
            sb.append('[');
            for (int j = 1; j < rank; ++j) {
                sb.append(',');
            }
            sb.append(']');
        }
        final int i;
        sb.append(IntStream.of(actualDimensions).mapToObj(i -> (i >= 0) ? Integer.toString(i) : "").collect((Collector<? super Object, ?, String>)Collectors.joining(",", "[", "]")));
        return sb.toString();
    }
    
    private SOAPArrayType() {
    }
    
    public static SOAPArrayType newSoap12Array(final QName itemType, String arraySize) {
        arraySize = XmlWhitespace.collapse(arraySize, 3);
        final String[] dimStrings = arraySize.split(" ");
        final int[] dimensions = new int[dimStrings.length];
        for (int i = 0; i < dimStrings.length; ++i) {
            final String dimString = dimStrings[i];
            if (i == 0 && dimString.equals("*")) {
                dimensions[i] = -1;
            }
            else {
                try {
                    dimensions[i] = Integer.parseInt(dimStrings[i]);
                }
                catch (final Exception e) {
                    throw new XmlValueOutOfRangeException();
                }
            }
        }
        final SOAPArrayType sot = new SOAPArrayType();
        sot._ranks = SOAPArrayType.EMPTY_INT_ARRAY;
        sot._type = itemType;
        sot._dimensions = dimensions;
        return sot;
    }
    
    public String soap12DimensionString(final int[] actualDimensions) {
        return IntStream.of(actualDimensions).mapToObj(i -> (i >= 0) ? Integer.toString(i) : "").collect((Collector<? super Object, ?, String>)Collectors.joining(" "));
    }
    
    public SOAPArrayType nestedArrayType() {
        if (!this.containsNestedArrays()) {
            throw new IllegalStateException();
        }
        final SOAPArrayType result = new SOAPArrayType();
        result._type = this._type;
        result._ranks = new int[this._ranks.length - 1];
        System.arraycopy(this._ranks, 0, result._ranks, 0, result._ranks.length);
        Arrays.fill(result._dimensions = new int[this._ranks[this._ranks.length - 1]], -1);
        return result;
    }
    
    @Override
    public int hashCode() {
        return this._type.hashCode() + this._dimensions.length + this._ranks.length + ((this._dimensions.length == 0) ? 0 : this._dimensions[0]);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SOAPArrayType)) {
            return false;
        }
        final SOAPArrayType sat = (SOAPArrayType)obj;
        return this._type.equals(sat._type) && Arrays.equals(this._ranks, sat._ranks) && Arrays.equals(this._dimensions, sat._dimensions);
    }
    
    static {
        EMPTY_INT_ARRAY = new int[0];
    }
}
