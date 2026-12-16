// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.org.apache.commons.math3.geometry;

import java.text.ParsePosition;
import java.text.FieldPosition;
import java.util.Locale;
import ia.sh.org.apache.commons.math3.util.CompositeFormat;
import java.text.NumberFormat;

public abstract class VectorFormat<S extends Space>
{
    public static final String DEFAULT_PREFIX = "{";
    public static final String DEFAULT_SUFFIX = "}";
    public static final String DEFAULT_SEPARATOR = "; ";
    private final String prefix;
    private final String suffix;
    private final String separator;
    private final String trimmedPrefix;
    private final String trimmedSuffix;
    private final String trimmedSeparator;
    private final NumberFormat format;
    
    protected VectorFormat() {
        this("{", "}", "; ", CompositeFormat.getDefaultNumberFormat());
    }
    
    protected VectorFormat(final NumberFormat numberFormat) {
        this("{", "}", "; ", numberFormat);
    }
    
    protected VectorFormat(final String s, final String s2, final String s3) {
        this(s, s2, s3, CompositeFormat.getDefaultNumberFormat());
    }
    
    protected VectorFormat(final String prefix, final String suffix, final String separator, final NumberFormat format) {
        this.prefix = prefix;
        this.suffix = suffix;
        this.separator = separator;
        this.trimmedPrefix = prefix.trim();
        this.trimmedSuffix = suffix.trim();
        this.trimmedSeparator = separator.trim();
        this.format = format;
    }
    
    public static Locale[] getAvailableLocales() {
        return NumberFormat.getAvailableLocales();
    }
    
    public String getPrefix() {
        return this.prefix;
    }
    
    public String getSuffix() {
        return this.suffix;
    }
    
    public String getSeparator() {
        return this.separator;
    }
    
    public NumberFormat getFormat() {
        return this.format;
    }
    
    public String format(final Vector<S> vector) {
        return this.format(vector, new StringBuffer(), new FieldPosition(0)).toString();
    }
    
    public abstract StringBuffer format(final Vector<S> p0, final StringBuffer p1, final FieldPosition p2);
    
    protected StringBuffer format(final StringBuffer sb, final FieldPosition fieldPosition, final double... array) {
        fieldPosition.setBeginIndex(0);
        fieldPosition.setEndIndex(0);
        sb.append(this.prefix);
        for (int i = 0; i < array.length; ++i) {
            if (i > 0) {
                sb.append(this.separator);
            }
            CompositeFormat.formatDouble(array[i], this.format, sb, fieldPosition);
        }
        sb.append(this.suffix);
        return sb;
    }
    
    public abstract Vector<S> parse(final String p0);
    
    public abstract Vector<S> parse(final String p0, final ParsePosition p1);
    
    protected double[] parseCoordinates(final int n, final String s, final ParsePosition parsePosition) {
        final int index = parsePosition.getIndex();
        final double[] array = new double[n];
        CompositeFormat.parseAndIgnoreWhitespace(s, parsePosition);
        if (!CompositeFormat.parseFixedstring(s, this.trimmedPrefix, parsePosition)) {
            return null;
        }
        for (int i = 0; i < n; ++i) {
            CompositeFormat.parseAndIgnoreWhitespace(s, parsePosition);
            if (i > 0 && !CompositeFormat.parseFixedstring(s, this.trimmedSeparator, parsePosition)) {
                return null;
            }
            CompositeFormat.parseAndIgnoreWhitespace(s, parsePosition);
            final Number number = CompositeFormat.parseNumber(s, this.format, parsePosition);
            if (number == null) {
                parsePosition.setIndex(index);
                return null;
            }
            array[i] = number.doubleValue();
        }
        CompositeFormat.parseAndIgnoreWhitespace(s, parsePosition);
        if (!CompositeFormat.parseFixedstring(s, this.trimmedSuffix, parsePosition)) {
            return null;
        }
        return array;
    }
}
