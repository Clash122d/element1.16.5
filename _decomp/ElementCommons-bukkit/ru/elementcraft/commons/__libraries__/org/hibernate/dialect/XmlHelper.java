// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.io.IOException;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.time.OffsetDateTime;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import java.sql.Timestamp;
import java.sql.Time;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.CharSequenceHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;
import java.util.Base64;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.OffsetDateTimeJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcTimestampJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcTimeJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcDateJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.IntegerJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class XmlHelper
{
    public static final String ROOT_TAG = "e";
    private static final String START_TAG = "<e>";
    private static final String END_TAG = "</e>";
    
    private static Object fromEscapedString(final JdbcMapping jdbcMapping, final String string, final int start, final int end) {
        final String unescaped = unescape(string, start, end);
        return fromString(jdbcMapping, unescaped, 0, unescaped.length());
    }
    
    private static Object fromString(final JdbcMapping jdbcMapping, final String string, final int start, final int end) {
        return jdbcMapping.getJdbcJavaType().fromEncodedString(string, start, end);
    }
    
    private static Object fromRawObject(final JdbcMapping jdbcMapping, final Object raw, final WrapperOptions options) {
        return jdbcMapping.getJdbcJavaType().wrap(raw, options);
    }
    
    private static String unescape(final String string, final int start, final int end) {
        final StringBuilder sb = new StringBuilder(end - start);
        for (int i = start; i < end; ++i) {
            final char c = string.charAt(i);
            switch (c) {
                case '<': {
                    sb.append("&lt;");
                    break;
                }
                case '&': {
                    if (i + 3 < end) {
                        final char c2 = string.charAt(i + 1);
                        switch (c2) {
                            case 'l': {
                                if (string.charAt(i + 2) == 't' && string.charAt(i + 3) == ';') {
                                    sb.append('<');
                                    i += 3;
                                    continue;
                                }
                                continue;
                            }
                            case 'a': {
                                if (i + 4 < end && string.charAt(i + 2) == 'm' && string.charAt(i + 3) == 'p' && string.charAt(i + 4) == ';') {
                                    sb.append('&');
                                    i += 4;
                                    continue;
                                }
                                continue;
                            }
                            case 'g': {
                                if (string.charAt(i + 2) == 't' && string.charAt(i + 3) == ';') {
                                    sb.append('>');
                                    i += 3;
                                    continue;
                                }
                                continue;
                            }
                        }
                    }
                    throw new IllegalArgumentException("Illegal XML content: " + string.substring(start, end));
                }
                default: {
                    sb.append(c);
                    break;
                }
            }
        }
        return sb.toString();
    }
    
    private static Object fromString(final EmbeddableMappingType embeddableMappingType, final String string, final WrapperOptions options, final int selectableIndex, final int start, final int end) {
        final JdbcMapping jdbcMapping = embeddableMappingType.getJdbcValueSelectable(selectableIndex).getJdbcMapping();
        switch (jdbcMapping.getJdbcType().getDefaultSqlTypeCode()) {
            case -7:
            case -6:
            case -5:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 16: {
                final Class<?> javaTypeClass = jdbcMapping.getMappedJavaType().getJavaTypeClass();
                if (javaTypeClass.isEnum()) {
                    return javaTypeClass.getEnumConstants()[IntegerJavaType.INSTANCE.fromEncodedString(string, start, end)];
                }
                return fromString(jdbcMapping, string, start, end);
            }
            case 91: {
                return fromRawObject(jdbcMapping, JdbcDateJavaType.INSTANCE.fromEncodedString(string, start, end), options);
            }
            case 92:
            case 2013:
            case 3007: {
                return fromRawObject(jdbcMapping, JdbcTimeJavaType.INSTANCE.fromEncodedString(string, start, end), options);
            }
            case 93: {
                return fromRawObject(jdbcMapping, JdbcTimestampJavaType.INSTANCE.fromEncodedString(string, start, end), options);
            }
            case 2014:
            case 3003: {
                return fromRawObject(jdbcMapping, OffsetDateTimeJavaType.INSTANCE.fromEncodedString(string, start, end), options);
            }
            case -4:
            case -3:
            case -2:
            case 3000:
            case 4003: {
                return fromRawObject(jdbcMapping, Base64.getDecoder().decode(string.substring(start, end)), options);
            }
            default: {
                return fromEscapedString(jdbcMapping, string, start, end);
            }
        }
    }
    
    public static <X> X fromString(final EmbeddableMappingType embeddableMappingType, final String string, final boolean returnEmbeddable, final WrapperOptions options) throws SQLException {
        if (!string.startsWith("<e>") || !string.endsWith("</e>")) {
            throw new IllegalArgumentException("Illegal XML for struct: " + string);
        }
        int end;
        Object[] array;
        if (embeddableMappingType == null) {
            assert !returnEmbeddable;
            final List<Object> values = new ArrayList<Object>(8);
            end = fromString(string, values, "<e>".length());
            array = values.toArray();
        }
        else {
            array = new Object[embeddableMappingType.getJdbcValueCount() + (embeddableMappingType.isPolymorphic() ? 1 : 0)];
            end = fromString(embeddableMappingType, string, returnEmbeddable, options, array, "<e>".length());
        }
        assert end + "</e>".length() == string.length();
        if (returnEmbeddable) {
            final StructAttributeValues attributeValues = StructHelper.getAttributeValues(embeddableMappingType, array, options);
            return (X)StructHelper.instantiate(embeddableMappingType, attributeValues, options.getSessionFactory());
        }
        return (X)array;
    }
    
    private static int fromString(final String string, final List<Object> values, final int start) {
        int tagNameStart = -1;
        int contentStart = -1;
        String tagName = null;
        for (int i = start; i < string.length(); ++i) {
            final char c = string.charAt(i);
            switch (c) {
                case '<': {
                    if (tagNameStart == -1) {
                        if (string.charAt(i + 1) != '/') {
                            tagNameStart = i + 1;
                            break;
                        }
                        assert tagName == null;
                        assert contentStart == -1;
                        return i;
                    }
                    else {
                        assert contentStart != -1;
                        if (string.charAt(i + 1) == '/') {
                            assert tagName != null;
                            values.add(unescape(string, contentStart, i));
                        }
                        else {
                            final List<Object> subValues = new ArrayList<Object>(8);
                            final int end = fromString(string, subValues, i);
                            values.add(subValues.toArray());
                            assert string.charAt(end) == '<';
                            assert string.charAt(end + 1) == '/';
                            assert string.regionMatches(end + 2, tagName, 0, tagName.length());
                            i = end;
                        }
                        i += tagName.length() + 2;
                        tagNameStart = -1;
                        contentStart = -1;
                        tagName = null;
                        break;
                    }
                    break;
                }
                case '>': {
                    if (tagName == null) {
                        assert contentStart == -1;
                        assert tagNameStart != -1;
                        tagName = string.substring(tagNameStart, i);
                        contentStart = i + 1;
                        break;
                    }
                    else {
                        assert contentStart != -1;
                        break;
                    }
                    break;
                }
                case '/': {
                    if (tagName == null) {
                        values.add(null);
                        ++i;
                        tagNameStart = -1;
                        assert string.charAt(i) == '>';
                        break;
                    }
                    else {
                        assert contentStart != -1;
                        break;
                    }
                    break;
                }
            }
        }
        throw new IllegalArgumentException("XML not properly formed: " + string.substring(start));
    }
    
    private static int fromString(final EmbeddableMappingType embeddableMappingType, final String string, final boolean returnEmbeddable, final WrapperOptions options, final Object[] values, final int start) throws SQLException {
        int tagNameStart = -1;
        int contentStart = -1;
        String tagName = null;
        for (int i = start; i < string.length(); ++i) {
            final char c = string.charAt(i);
            switch (c) {
                case '<': {
                    if (tagNameStart == -1) {
                        if (string.charAt(i + 1) != '/') {
                            tagNameStart = i + 1;
                            break;
                        }
                        assert tagName == null;
                        assert contentStart == -1;
                        return i;
                    }
                    else {
                        assert contentStart != -1;
                        if (string.charAt(i + 1) == '/') {
                            assert tagName != null;
                            final int selectableMapping = getSelectableMapping(embeddableMappingType, tagName);
                            values[selectableMapping] = fromString(embeddableMappingType, string, options, selectableMapping, contentStart, i);
                        }
                        else {
                            final int selectableIndex = getSelectableMapping(embeddableMappingType, tagName);
                            final SelectableMapping selectable = embeddableMappingType.getJdbcValueSelectable(selectableIndex);
                            if (!(selectable.getJdbcMapping().getJdbcType() instanceof AggregateJdbcType)) {
                                throw new IllegalArgumentException(String.format("XML starts sub-object for a non-aggregate type at index %d. Selectable [%s] is of type [%s]", i, selectable.getSelectableName(), selectable.getJdbcMapping().getJdbcType().getClass().getName()));
                            }
                            final AggregateJdbcType aggregateJdbcType = (AggregateJdbcType)selectable.getJdbcMapping().getJdbcType();
                            final EmbeddableMappingType subMappingType = aggregateJdbcType.getEmbeddableMappingType();
                            Object[] subValues;
                            int end;
                            if (aggregateJdbcType.getJdbcTypeCode() == 2009 || aggregateJdbcType.getDefaultSqlTypeCode() == 2009) {
                                subValues = new Object[subMappingType.getJdbcValueCount()];
                                end = fromString(subMappingType, string, returnEmbeddable, options, subValues, i);
                            }
                            else {
                                while (string.charAt(i) != '<') {
                                    ++i;
                                }
                                end = i;
                                subValues = aggregateJdbcType.extractJdbcValues(CharSequenceHelper.subSequence(string, start, end), options);
                            }
                            if (returnEmbeddable) {
                                final StructAttributeValues attributeValues = StructHelper.getAttributeValues(subMappingType, subValues, options);
                                values[selectableIndex] = StructHelper.instantiate(subMappingType, attributeValues, options.getSessionFactory());
                            }
                            else {
                                values[selectableIndex] = subValues;
                            }
                            assert string.charAt(end) == '<';
                            assert string.charAt(end + 1) == '/';
                            assert string.regionMatches(end + 2, tagName, 0, tagName.length());
                            i = end;
                        }
                        i += tagName.length() + 2;
                        tagNameStart = -1;
                        contentStart = -1;
                        tagName = null;
                        break;
                    }
                    break;
                }
                case '>': {
                    if (tagName == null) {
                        assert contentStart == -1;
                        assert tagNameStart != -1;
                        tagName = string.substring(tagNameStart, i);
                        contentStart = i + 1;
                        break;
                    }
                    else {
                        assert contentStart != -1;
                        break;
                    }
                    break;
                }
                case '/': {
                    if (tagName == null) {
                        ++i;
                        tagNameStart = -1;
                        assert string.charAt(i) == '>';
                        break;
                    }
                    else {
                        assert contentStart != -1;
                        break;
                    }
                    break;
                }
            }
        }
        throw new IllegalArgumentException("XML not properly formed: " + string.substring(start));
    }
    
    public static String toString(final EmbeddableMappingType embeddableMappingType, final Object value, final WrapperOptions options) {
        final StringBuilder sb = new StringBuilder();
        sb.append("<e>");
        toString(embeddableMappingType, value, options, new XMLAppender(sb));
        sb.append("</e>");
        return sb.toString();
    }
    
    private static void toString(final EmbeddableMappingType embeddableMappingType, final Object value, final WrapperOptions options, final XMLAppender sb) {
        final Object[] array = embeddableMappingType.getValues(value);
        final int numberOfAttributes = embeddableMappingType.getNumberOfAttributeMappings();
        for (int i = 0; i < array.length; ++i) {
            if (array[i] != null) {
                final ValuedModelPart attributeMapping = StructHelper.getEmbeddedPart(embeddableMappingType, i);
                if (attributeMapping instanceof SelectableMapping) {
                    final SelectableMapping selectable = (SelectableMapping)attributeMapping;
                    final String tagName = selectable.getSelectableName();
                    sb.append('<');
                    sb.append(tagName);
                    sb.append('>');
                    serializeValueTo(sb, selectable, array[i], options);
                    sb.append('<');
                    sb.append('/');
                    sb.append(tagName);
                    sb.append('>');
                }
                else {
                    if (!(attributeMapping instanceof EmbeddedAttributeMapping)) {
                        throw new UnsupportedOperationException("Unsupported attribute mapping: " + attributeMapping);
                    }
                    final EmbeddableMappingType mappingType = (EmbeddableMappingType)attributeMapping.getMappedType();
                    final SelectableMapping aggregateMapping = mappingType.getAggregateMapping();
                    if (aggregateMapping == null) {
                        toString(mappingType, array[i], options, sb);
                    }
                    else {
                        final String tagName2 = aggregateMapping.getSelectableName();
                        sb.append('<');
                        sb.append(tagName2);
                        sb.append('>');
                        toString(mappingType, array[i], options, sb);
                        sb.append('<');
                        sb.append('/');
                        sb.append(tagName2);
                        sb.append('>');
                    }
                }
            }
        }
    }
    
    private static void serializeValueTo(final XMLAppender appender, final SelectableMapping selectable, final Object value, final WrapperOptions options) {
        final JdbcMapping jdbcMapping = selectable.getJdbcMapping();
        final JavaType<Object> jdbcJavaType = (JavaType<Object>)jdbcMapping.getJdbcJavaType();
        final Object relationalValue = jdbcMapping.convertToRelationalValue(value);
        switch (jdbcMapping.getJdbcType().getDefaultSqlTypeCode()) {
            case -6:
            case 4:
            case 5: {
                if (relationalValue instanceof Boolean) {
                    appender.append(relationalValue ? '1' : '0');
                    break;
                }
            }
            case -7:
            case -5:
            case 2:
            case 3:
            case 6:
            case 7:
            case 8:
            case 16:
            case 3015: {
                jdbcJavaType.appendEncodedString(appender, jdbcJavaType.unwrap(relationalValue, jdbcJavaType.getJavaTypeClass(), options));
                break;
            }
            case -15:
            case -9:
            case 1:
            case 12: {
                if (relationalValue instanceof Boolean) {
                    appender.append(relationalValue ? 'Y' : 'N');
                    break;
                }
            }
            case -16:
            case -1:
            case 4001:
            case 4002: {
                appender.startEscaping();
                jdbcJavaType.appendEncodedString(appender, jdbcJavaType.unwrap(relationalValue, jdbcJavaType.getJavaTypeClass(), options));
                appender.endEscaping();
                break;
            }
            case 91: {
                JdbcDateJavaType.INSTANCE.appendEncodedString(appender, jdbcJavaType.unwrap(value, java.sql.Date.class, options));
                break;
            }
            case 92:
            case 2013:
            case 3007: {
                JdbcTimeJavaType.INSTANCE.appendEncodedString(appender, jdbcJavaType.unwrap(value, Time.class, options));
                break;
            }
            case 93: {
                JdbcTimestampJavaType.INSTANCE.appendEncodedString(appender, jdbcJavaType.unwrap(value, Timestamp.class, options));
                break;
            }
            case 2014:
            case 3003: {
                DateTimeFormatter.ISO_OFFSET_DATE_TIME.formatTo(jdbcJavaType.unwrap(value, OffsetDateTime.class, options), appender);
                break;
            }
            case -4:
            case -3:
            case -2:
            case 3000:
            case 4003: {
                appender.writeBase64(jdbcJavaType.unwrap(relationalValue, byte[].class, options));
                break;
            }
            default: {
                throw new UnsupportedOperationException("Unsupported JdbcType nested in struct: " + jdbcMapping.getJdbcType());
            }
        }
    }
    
    private static int getSelectableMapping(final EmbeddableMappingType embeddableMappingType, final String name) {
        final int selectableIndex = embeddableMappingType.getSelectableIndex(name);
        if (selectableIndex == -1) {
            throw new IllegalArgumentException(String.format("Could not find selectable [%s] in embeddable type [%s] for JSON processing.", name, embeddableMappingType.getMappedJavaType().getJavaTypeClass().getName()));
        }
        return selectableIndex;
    }
    
    private static class XMLAppender extends OutputStream implements SqlAppender
    {
        private static final char[] HEX_ARRAY;
        private final StringBuilder sb;
        private boolean escape;
        private OutputStream base64OutputStream;
        
        public XMLAppender(final StringBuilder sb) {
            this.sb = sb;
        }
        
        @Override
        public void appendSql(final String fragment) {
            this.append(fragment);
        }
        
        @Override
        public void appendSql(final char fragment) {
            this.append(fragment);
        }
        
        @Override
        public void appendSql(final int value) {
            this.sb.append(value);
        }
        
        @Override
        public void appendSql(final long value) {
            this.sb.append(value);
        }
        
        @Override
        public void appendSql(final boolean value) {
            this.sb.append(value);
        }
        
        @Override
        public String toString() {
            return this.sb.toString();
        }
        
        public void startEscaping() {
            assert !this.escape;
            this.escape = true;
        }
        
        public void endEscaping() {
            assert this.escape;
            this.escape = false;
        }
        
        @Override
        public XMLAppender append(final char fragment) {
            if (this.escape) {
                this.appendEscaped(fragment);
            }
            else {
                this.sb.append(fragment);
            }
            return this;
        }
        
        @Override
        public XMLAppender append(final CharSequence csq) {
            return this.append(csq, 0, csq.length());
        }
        
        @Override
        public XMLAppender append(final CharSequence csq, final int start, final int end) {
            if (this.escape) {
                final int len = end - start;
                this.sb.ensureCapacity();
                for (int i = start; i < end; ++i) {
                    this.appendEscaped(csq.charAt(i));
                }
            }
            else {
                this.sb.append(csq, start, end);
            }
            return this;
        }
        
        private void appendEscaped(final char fragment) {
            switch (fragment) {
                case '<': {
                    this.sb.append("&lt;");
                    break;
                }
                case '&': {
                    this.sb.append("&amp;");
                    break;
                }
                default: {
                    this.sb.append(fragment);
                    break;
                }
            }
        }
        
        @Override
        public void write(final int v) {
            final String hex = Integer.toHexString(v);
            this.sb.ensureCapacity();
            if ((hex.length() & 0x1) == 0x1) {
                this.sb.append('0');
            }
            this.sb.append(hex);
        }
        
        @Override
        public void write(final byte[] bytes) {
            this.write(bytes, 0, bytes.length);
        }
        
        @Override
        public void write(final byte[] bytes, final int off, final int len) {
            this.sb.ensureCapacity();
            for (int i = 0; i < len; ++i) {
                final int v = bytes[off + i] & 0xFF;
                this.sb.append(XMLAppender.HEX_ARRAY[v >>> 4]);
                this.sb.append(XMLAppender.HEX_ARRAY[v & 0xF]);
            }
        }
        
        public void writeBase64(final byte[] bytes) {
            if (this.base64OutputStream == null) {
                this.base64OutputStream = Base64.getEncoder().wrap(this);
            }
            try {
                this.base64OutputStream.write(bytes);
            }
            catch (final IOException e) {
                throw new RuntimeException(e);
            }
        }
        
        static {
            HEX_ARRAY = "0123456789ABCDEF".toCharArray();
        }
    }
}
