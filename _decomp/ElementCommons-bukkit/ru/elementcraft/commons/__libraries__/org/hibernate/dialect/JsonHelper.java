// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.util.NoSuchElementException;
import java.util.Iterator;
import java.util.Objects;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.util.Collection;
import java.util.AbstractCollection;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.CharSequenceHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.OffsetDateTimeJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.PrimitiveByteArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import java.lang.reflect.Array;
import java.time.OffsetDateTime;
import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import java.sql.Timestamp;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcTimestampJavaType;
import java.sql.Time;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcTimeJavaType;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JdbcDateJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddedAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class JsonHelper
{
    public static String toString(final EmbeddableMappingType embeddableMappingType, final Object value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder();
        toString(embeddableMappingType, value, options, new JsonAppender(sb));
        return sb.toString();
    }
    
    private static void toString(final EmbeddableMappingType embeddableMappingType, final Object value, final WrapperOptions options, final JsonAppender appender) {
        toString(embeddableMappingType, options, appender, value, '{');
        appender.append('}');
    }
    
    private static void toString(final EmbeddableMappingType embeddableMappingType, final WrapperOptions options, final JsonAppender appender, final Object domainValue, char separator) {
        final Object[] values = embeddableMappingType.getValues(domainValue);
        final int numberOfAttributes = embeddableMappingType.getNumberOfAttributeMappings();
        for (int i = 0; i < values.length; ++i) {
            final ValuedModelPart attributeMapping = StructHelper.getEmbeddedPart(embeddableMappingType, i);
            if (attributeMapping instanceof SelectableMapping) {
                final String name = ((SelectableMapping)attributeMapping).getSelectableName();
                appender.append(separator);
                appender.append('\"');
                appender.append(name);
                appender.append("\":");
                toString(attributeMapping.getMappedType(), values[i], options, appender);
            }
            else {
                if (!(attributeMapping instanceof EmbeddedAttributeMapping)) {
                    throw new UnsupportedOperationException("Support for attribute mapping type not yet implemented: " + attributeMapping.getClass().getName());
                }
                if (values[i] == null) {
                    continue;
                }
                final EmbeddableMappingType mappingType = (EmbeddableMappingType)attributeMapping.getMappedType();
                final SelectableMapping aggregateMapping = mappingType.getAggregateMapping();
                if (aggregateMapping == null) {
                    toString(mappingType, options, appender, values[i], separator);
                }
                else {
                    final String name2 = aggregateMapping.getSelectableName();
                    appender.append(separator);
                    appender.append('\"');
                    appender.append(name2);
                    appender.append("\":");
                    toString(mappingType, values[i], options, appender);
                }
            }
            separator = ',';
        }
    }
    
    private static void toString(final MappingType mappedType, final Object value, final WrapperOptions options, final JsonAppender appender) {
        if (value == null) {
            appender.append("null");
        }
        else if (mappedType instanceof EmbeddableMappingType) {
            toString((EmbeddableMappingType)mappedType, value, options, appender);
        }
        else {
            if (!(mappedType instanceof BasicType)) {
                throw new UnsupportedOperationException("Support for mapping type not yet implemented: " + mappedType.getClass().getName());
            }
            final BasicType<Object> basicType = (BasicType<Object>)mappedType;
            convertedBasicValueToString(basicType.convertToRelationalValue(value), options, appender, basicType);
        }
    }
    
    private static void convertedValueToString(final MappingType mappedType, final Object value, final WrapperOptions options, final JsonAppender appender) {
        if (value == null) {
            appender.append("null");
        }
        else if (mappedType instanceof EmbeddableMappingType) {
            toString((EmbeddableMappingType)mappedType, value, options, appender);
        }
        else {
            if (!(mappedType instanceof BasicType)) {
                throw new UnsupportedOperationException("Support for mapping type not yet implemented: " + mappedType.getClass().getName());
            }
            final BasicType<Object> basicType = (BasicType<Object>)mappedType;
            convertedBasicValueToString(value, options, appender, basicType);
        }
    }
    
    private static void convertedBasicValueToString(final Object value, final WrapperOptions options, final JsonAppender appender, final BasicType<Object> basicType) {
        final JavaType<Object> javaType = (JavaType<Object>)basicType.getJdbcJavaType();
        switch (basicType.getJdbcType().getDefaultSqlTypeCode()) {
            case -6:
            case 4:
            case 5: {
                if (value instanceof Boolean) {
                    appender.append(value ? '1' : '0');
                    break;
                }
                if (value instanceof Enum) {
                    appender.appendSql(((Enum)value).ordinal());
                    break;
                }
            }
            case -7:
            case -5:
            case 6:
            case 7:
            case 8:
            case 16: {
                javaType.appendEncodedString(appender, value);
                break;
            }
            case -15:
            case -9:
            case 1:
            case 12: {
                if (value instanceof Boolean) {
                    appender.append('\"');
                    appender.append(value ? 'Y' : 'N');
                    appender.append('\"');
                    break;
                }
            }
            case -16:
            case -1:
            case 2005:
            case 2011:
            case 3005:
            case 3006:
            case 4001:
            case 4002:
            case 6000:
            case 6001: {
                appender.append('\"');
                appender.startEscaping();
                javaType.appendEncodedString(appender, value);
                appender.endEscaping();
                appender.append('\"');
                break;
            }
            case 91: {
                appender.append('\"');
                JdbcDateJavaType.INSTANCE.appendEncodedString(appender, javaType.unwrap(value, java.sql.Date.class, options));
                appender.append('\"');
                break;
            }
            case 92:
            case 2013:
            case 3007: {
                appender.append('\"');
                JdbcTimeJavaType.INSTANCE.appendEncodedString(appender, javaType.unwrap(value, Time.class, options));
                appender.append('\"');
                break;
            }
            case 93: {
                appender.append('\"');
                JdbcTimestampJavaType.INSTANCE.appendEncodedString(appender, javaType.unwrap(value, Timestamp.class, options));
                appender.append('\"');
                break;
            }
            case 2014:
            case 3003: {
                appender.append('\"');
                DateTimeFormatter.ISO_OFFSET_DATE_TIME.formatTo(javaType.unwrap(value, OffsetDateTime.class, options), appender);
                appender.append('\"');
                break;
            }
            case 2:
            case 3:
            case 3000:
            case 3015: {
                appender.append('\"');
                javaType.appendEncodedString(appender, value);
                appender.append('\"');
                break;
            }
            case -4:
            case -3:
            case -2:
            case 2004:
            case 3004:
            case 4003: {
                appender.append('\"');
                appender.write(javaType.unwrap(value, byte[].class, options));
                appender.append('\"');
                break;
            }
            case 2003: {
                final int length = Array.getLength(value);
                appender.append('[');
                if (length != 0) {
                    final BasicType<Object> elementType = ((BasicPluralType)basicType).getElementType();
                    Object arrayElement = Array.get(value, 0);
                    convertedValueToString(elementType, arrayElement, options, appender);
                    for (int i = 1; i < length; ++i) {
                        arrayElement = Array.get(value, i);
                        appender.append(',');
                        convertedValueToString(elementType, arrayElement, options, appender);
                    }
                }
                appender.append(']');
                break;
            }
            default: {
                throw new UnsupportedOperationException("Unsupported JdbcType nested in JSON: " + basicType.getJdbcType());
            }
        }
    }
    
    public static <X> X fromString(final EmbeddableMappingType embeddableMappingType, final String string, final boolean returnEmbeddable, final WrapperOptions options) throws SQLException {
        if (string == null) {
            return null;
        }
        final int jdbcValueCount = embeddableMappingType.getJdbcValueCount();
        final Object[] values = new Object[jdbcValueCount + (embeddableMappingType.isPolymorphic() ? 1 : 0)];
        final int end = fromString(embeddableMappingType, string, 0, string.length(), values, returnEmbeddable, options);
        assert string.substring(end).isBlank();
        if (returnEmbeddable) {
            final StructAttributeValues attributeValues = StructHelper.getAttributeValues(embeddableMappingType, values, options);
            return (X)StructHelper.instantiate(embeddableMappingType, attributeValues, options.getSessionFactory());
        }
        return (X)values;
    }
    
    private static int fromString(final EmbeddableMappingType embeddableMappingType, final String string, final int begin, final int end, final Object[] values, final boolean returnEmbeddable, final WrapperOptions options) throws SQLException {
        boolean hasEscape = false;
        assert string.charAt(begin) == '{';
        int start = begin + 1;
        State s = State.KEY_START;
        int selectableIndex = -1;
        for (int i = start; i < string.length(); ++i) {
            final char c = string.charAt(i);
            switch (c) {
                case '\\': {
                    assert s == State.VALUE_QUOTE;
                    hasEscape = true;
                    ++i;
                    break;
                }
                case '\"': {
                    switch (s) {
                        case KEY_START: {
                            s = State.KEY_QUOTE;
                            selectableIndex = -1;
                            start = i + 1;
                            hasEscape = false;
                            continue;
                        }
                        case KEY_QUOTE: {
                            s = State.KEY_END;
                            selectableIndex = getSelectableMapping(embeddableMappingType, string, start, i, hasEscape);
                            start = -1;
                            hasEscape = false;
                            continue;
                        }
                        case VALUE_START: {
                            s = State.VALUE_QUOTE;
                            start = i + 1;
                            hasEscape = false;
                            continue;
                        }
                        case VALUE_QUOTE: {
                            s = State.VALUE_END;
                            values[selectableIndex] = fromString(embeddableMappingType.getJdbcValueSelectable(selectableIndex).getJdbcMapping(), string, start, i, hasEscape, returnEmbeddable, options);
                            selectableIndex = -1;
                            start = -1;
                            hasEscape = false;
                            continue;
                        }
                        default: {
                            throw syntaxError(string, s, i);
                        }
                    }
                    break;
                }
                case ':': {
                    switch (s) {
                        case KEY_QUOTE:
                        case VALUE_QUOTE: {
                            continue;
                        }
                        case KEY_END: {
                            s = State.VALUE_START;
                            continue;
                        }
                        default: {
                            throw syntaxError(string, s, i);
                        }
                    }
                    break;
                }
                case ',': {
                    switch (s) {
                        case KEY_QUOTE:
                        case VALUE_QUOTE: {
                            continue;
                        }
                        case VALUE_END: {
                            s = State.KEY_START;
                            continue;
                        }
                        default: {
                            throw syntaxError(string, s, i);
                        }
                    }
                    break;
                }
                case '{': {
                    switch (s) {
                        case KEY_QUOTE:
                        case VALUE_QUOTE: {
                            continue;
                        }
                        case VALUE_START: {
                            final SelectableMapping selectable = embeddableMappingType.getJdbcValueSelectable(selectableIndex);
                            if (!(selectable.getJdbcMapping().getJdbcType() instanceof AggregateJdbcType)) {
                                throw new IllegalArgumentException(String.format("JSON starts sub-object for a non-aggregate type at index %d. Selectable [%s] is of type [%s]", i, selectable.getSelectableName(), selectable.getJdbcMapping().getJdbcType().getClass().getName()));
                            }
                            final AggregateJdbcType aggregateJdbcType = (AggregateJdbcType)selectable.getJdbcMapping().getJdbcType();
                            final EmbeddableMappingType subMappingType = aggregateJdbcType.getEmbeddableMappingType();
                            assert aggregateJdbcType.getDefaultSqlTypeCode() == 3001;
                            final Object[] subValues = new Object[subMappingType.getJdbcValueCount()];
                            i = fromString(subMappingType, string, i, end, subValues, returnEmbeddable, options) - 1;
                            assert string.charAt(i) == '}';
                            if (returnEmbeddable) {
                                final StructAttributeValues attributeValues = StructHelper.getAttributeValues(subMappingType, subValues, options);
                                values[selectableIndex] = StructHelper.instantiate(embeddableMappingType, attributeValues, options.getSessionFactory());
                            }
                            else {
                                values[selectableIndex] = subValues;
                            }
                            s = State.VALUE_END;
                            selectableIndex = -1;
                            continue;
                        }
                        default: {
                            throw syntaxError(string, s, i);
                        }
                    }
                    break;
                }
                case '[': {
                    switch (s) {
                        case KEY_QUOTE:
                        case VALUE_QUOTE: {
                            continue;
                        }
                        case VALUE_START: {
                            final SelectableMapping selectable = embeddableMappingType.getJdbcValueSelectable(selectableIndex);
                            final JdbcMapping jdbcMapping = selectable.getJdbcMapping();
                            if (!(jdbcMapping instanceof BasicPluralType)) {
                                throw new IllegalArgumentException(String.format("JSON starts array for a non-plural type at index %d. Selectable [%s] is of type [%s]", i, selectable.getSelectableName(), jdbcMapping.getJdbcType().getClass().getName()));
                            }
                            final BasicPluralType<?, ?> pluralType = (BasicPluralType<?, ?>)jdbcMapping;
                            final BasicType<?> elementType = pluralType.getElementType();
                            final CustomArrayList arrayList = new CustomArrayList();
                            i = fromArrayString(string, returnEmbeddable, options, i, arrayList, elementType) - 1;
                            assert string.charAt(i) == ']';
                            values[selectableIndex] = pluralType.getJdbcJavaType().wrap(arrayList, options);
                            s = State.VALUE_END;
                            selectableIndex = -1;
                            continue;
                        }
                        default: {
                            throw syntaxError(string, s, i);
                        }
                    }
                    break;
                }
                case '}': {
                    switch (s) {
                        case KEY_QUOTE:
                        case VALUE_QUOTE: {
                            continue;
                        }
                        case VALUE_END: {
                            return i + 1;
                        }
                        default: {
                            throw syntaxError(string, s, i);
                        }
                    }
                    break;
                }
                default: {
                    switch (s) {
                        case KEY_QUOTE:
                        case VALUE_QUOTE: {
                            continue;
                        }
                        case VALUE_START: {
                            if (Character.isWhitespace(c)) {
                                continue;
                            }
                            final int endIdx = consumeLiteral(string, i, values, embeddableMappingType.getJdbcValueSelectable(selectableIndex).getJdbcMapping(), selectableIndex, returnEmbeddable, options);
                            if (endIdx != -1) {
                                i = endIdx;
                                s = State.VALUE_END;
                                selectableIndex = -1;
                                start = -1;
                                continue;
                            }
                            throw syntaxError(string, s, i);
                        }
                        case KEY_START:
                        case KEY_END:
                        case VALUE_END: {
                            if (Character.isWhitespace(c)) {
                                continue;
                            }
                            break;
                        }
                    }
                    throw syntaxError(string, s, i);
                }
            }
        }
        throw new IllegalArgumentException("JSON not properly formed: " + string.subSequence(start, end));
    }
    
    private static int fromArrayString(final String string, final boolean returnEmbeddable, final WrapperOptions options, final int begin, final CustomArrayList arrayList, final BasicType<?> elementType) throws SQLException {
        boolean hasEscape = false;
        assert string.charAt(begin) == '[';
        int start = begin + 1;
        State s = State.VALUE_START;
        for (int i = start; i < string.length(); ++i) {
            final char c = string.charAt(i);
            switch (c) {
                case '\\': {
                    assert s == State.VALUE_QUOTE;
                    hasEscape = true;
                    ++i;
                    break;
                }
                case '\"': {
                    switch (s) {
                        case VALUE_START: {
                            s = State.VALUE_QUOTE;
                            start = i + 1;
                            hasEscape = false;
                            continue;
                        }
                        case VALUE_QUOTE: {
                            s = State.VALUE_END;
                            arrayList.add(fromString(elementType, string, start, i, hasEscape, returnEmbeddable, options));
                            start = -1;
                            hasEscape = false;
                            continue;
                        }
                        default: {
                            throw syntaxError(string, s, i);
                        }
                    }
                    break;
                }
                case ',': {
                    switch (s) {
                        case VALUE_QUOTE: {
                            continue;
                        }
                        case VALUE_END: {
                            s = State.VALUE_START;
                            continue;
                        }
                        default: {
                            throw syntaxError(string, s, i);
                        }
                    }
                    break;
                }
                case '{': {
                    switch (s) {
                        case VALUE_QUOTE: {
                            continue;
                        }
                        default: {
                            throw syntaxError(string, s, i);
                        }
                    }
                    break;
                }
                case ']': {
                    switch (s) {
                        case VALUE_QUOTE: {
                            continue;
                        }
                        case VALUE_END: {
                            return i + 1;
                        }
                        default: {
                            throw syntaxError(string, s, i);
                        }
                    }
                    break;
                }
                default: {
                    switch (s) {
                        case VALUE_QUOTE: {
                            continue;
                        }
                        case VALUE_START: {
                            if (Character.isWhitespace(c)) {
                                continue;
                            }
                            final int elementIndex = arrayList.size();
                            arrayList.add(null);
                            final int endIdx = consumeLiteral(string, i, arrayList.getUnderlyingArray(), elementType, elementIndex, returnEmbeddable, options);
                            if (endIdx != -1) {
                                i = endIdx;
                                s = State.VALUE_END;
                                start = -1;
                                continue;
                            }
                            throw syntaxError(string, s, i);
                        }
                        case VALUE_END: {
                            if (Character.isWhitespace(c)) {
                                continue;
                            }
                            break;
                        }
                    }
                    throw syntaxError(string, s, i);
                }
            }
        }
        throw new IllegalArgumentException("JSON not properly formed: " + string.subSequence(start, string.length()));
    }
    
    private static int consumeLiteral(final String string, final int start, final Object[] values, final JdbcMapping jdbcMapping, final int selectableIndex, final boolean returnEmbeddable, final WrapperOptions options) throws SQLException {
        final char c = string.charAt(start);
        switch (c) {
            case 'n': {
                values[selectableIndex] = null;
                return consume(string, start, "null");
            }
            case 'f': {
                values[selectableIndex] = false;
                return consume(string, start, "false");
            }
            case 't': {
                values[selectableIndex] = true;
                return consume(string, start, "true");
            }
            case '0': {
                switch (string.charAt(start + 1)) {
                    case '.': {
                        return consumeFractional(string, start, start + 1, values, jdbcMapping, selectableIndex, returnEmbeddable, options);
                    }
                    case 'E':
                    case 'e': {
                        return consumeExponential(string, start, start + 1, values, jdbcMapping, selectableIndex, returnEmbeddable, options);
                    }
                    default: {
                        values[selectableIndex] = fromString(jdbcMapping, string, start, start + 1, returnEmbeddable, options);
                        return start;
                    }
                }
                break;
            }
            case '-':
            case '1':
            case '2':
            case '3':
            case '4':
            case '5':
            case '6':
            case '7':
            case '8':
            case '9': {
                int i = start + 1;
                while (i < string.length()) {
                    final char digit = string.charAt(i);
                    switch (digit) {
                        case '.': {
                            return consumeFractional(string, start, i, values, jdbcMapping, selectableIndex, returnEmbeddable, options);
                        }
                        case 'E':
                        case 'e': {
                            return consumeExponential(string, start, i, values, jdbcMapping, selectableIndex, returnEmbeddable, options);
                        }
                        case '0':
                        case '1':
                        case '2':
                        case '3':
                        case '4':
                        case '5':
                        case '6':
                        case '7':
                        case '8':
                        case '9': {
                            ++i;
                            continue;
                        }
                        default: {
                            values[selectableIndex] = fromString(jdbcMapping, string, start, i, returnEmbeddable, options);
                            return i - 1;
                        }
                    }
                }
                break;
            }
        }
        return -1;
    }
    
    private static int consumeFractional(final String string, final int start, final int dotIndex, final Object[] values, final JdbcMapping jdbcMapping, final int selectableIndex, final boolean returnEmbeddable, final WrapperOptions options) throws SQLException {
        int i = dotIndex + 1;
        while (i < string.length()) {
            final char digit = string.charAt(i);
            switch (digit) {
                case 'E':
                case 'e': {
                    return consumeExponential(string, start, i, values, jdbcMapping, selectableIndex, returnEmbeddable, options);
                }
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9': {
                    ++i;
                    continue;
                }
                default: {
                    values[selectableIndex] = fromString(jdbcMapping, string, start, i, returnEmbeddable, options);
                    return i - 1;
                }
            }
        }
        return start;
    }
    
    private static int consumeExponential(final String string, final int start, final int eIndex, final Object[] values, final JdbcMapping jdbcMapping, final int selectableIndex, final boolean returnEmbeddable, final WrapperOptions options) throws SQLException {
        int i = eIndex + 1;
        switch (string.charAt(i)) {
            case '+':
            case '-': {
                ++i;
                break;
            }
        }
        while (i < string.length()) {
            final char digit = string.charAt(i);
            switch (digit) {
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9': {
                    ++i;
                    continue;
                }
                default: {
                    values[selectableIndex] = fromString(jdbcMapping, string, start, i, returnEmbeddable, options);
                    return i - 1;
                }
            }
        }
        return start;
    }
    
    private static int consume(final String string, final int start, final String text) {
        if (!string.regionMatches(start + 1, text, 1, text.length() - 1)) {
            throw new IllegalArgumentException(String.format("Syntax error at position %d. Unexpected char [%s]. Expecting [%s]", start + 1, string.charAt(start + 1), text));
        }
        return start + text.length() - 1;
    }
    
    private static IllegalArgumentException syntaxError(final String string, final State s, final int charIndex) {
        return new IllegalArgumentException(String.format("Syntax error at position %d. Unexpected char [%s]. Expecting one of [%s]", charIndex, string.charAt(charIndex), s.expectedChars()));
    }
    
    private static int getSelectableMapping(final EmbeddableMappingType embeddableMappingType, final String string, final int start, final int end, final boolean hasEscape) {
        final String name = hasEscape ? unescape(string, start, end) : string.substring(start, end);
        final int selectableIndex = embeddableMappingType.getSelectableIndex(name);
        if (selectableIndex == -1) {
            throw new IllegalArgumentException(String.format("Could not find selectable [%s] in embeddable type [%s] for JSON processing.", name, embeddableMappingType.getMappedJavaType().getJavaTypeClass().getName()));
        }
        return selectableIndex;
    }
    
    private static Object fromString(final JdbcMapping jdbcMapping, final String string, final int start, final int end, final boolean hasEscape, final boolean returnEmbeddable, final WrapperOptions options) throws SQLException {
        if (hasEscape) {
            final String unescaped = unescape(string, start, end);
            return fromString(jdbcMapping, unescaped, 0, unescaped.length(), returnEmbeddable, options);
        }
        return fromString(jdbcMapping, string, start, end, returnEmbeddable, options);
    }
    
    private static Object fromString(final JdbcMapping jdbcMapping, final String string, final int start, final int end, final boolean returnEmbeddable, final WrapperOptions options) throws SQLException {
        final Class<?> javaTypeClass;
        switch (jdbcMapping.getJdbcType().getDefaultSqlTypeCode()) {
            case -4:
            case -3:
            case -2:
            case 4003: {
                return jdbcMapping.getJdbcJavaType().wrap(PrimitiveByteArrayJavaType.INSTANCE.fromEncodedString(string, start, end), options);
            }
            case 91: {
                return jdbcMapping.getJdbcJavaType().wrap(JdbcDateJavaType.INSTANCE.fromEncodedString(string, start, end), options);
            }
            case 92:
            case 2013:
            case 3007: {
                return jdbcMapping.getJdbcJavaType().wrap(JdbcTimeJavaType.INSTANCE.fromEncodedString(string, start, end), options);
            }
            case 93: {
                return jdbcMapping.getJdbcJavaType().wrap(JdbcTimestampJavaType.INSTANCE.fromEncodedString(string, start, end), options);
            }
            case 2014:
            case 3003: {
                return jdbcMapping.getJdbcJavaType().wrap(OffsetDateTimeJavaType.INSTANCE.fromEncodedString(string, start, end), options);
            }
            case -6:
            case 4:
            case 5:
                Label_0355: {
                    if (jdbcMapping.getValueConverter() != null) {
                        break Label_0355;
                    }
                    javaTypeClass = jdbcMapping.getJavaTypeDescriptor().getJavaTypeClass();
                    if (javaTypeClass == Boolean.class) {
                        return Integer.parseInt(string, start, end, 10) == 1;
                    }
                    if (javaTypeClass.isEnum()) {
                        return javaTypeClass.getEnumConstants()[Integer.parseInt(string, start, end, 10)];
                    }
                    break Label_0355;
                }
            case -15:
            case -9:
            case 1:
            case 12: {
                if (jdbcMapping.getValueConverter() == null && jdbcMapping.getJavaTypeDescriptor().getJavaTypeClass() == Boolean.class) {
                    return end == start + 1 && string.charAt(start) == 'Y';
                }
                break;
            }
        }
        if (!(jdbcMapping.getJdbcType() instanceof AggregateJdbcType)) {
            return jdbcMapping.getJdbcJavaType().fromEncodedString(string, start, end);
        }
        final AggregateJdbcType aggregateJdbcType = (AggregateJdbcType)jdbcMapping.getJdbcType();
        final Object[] subValues = aggregateJdbcType.extractJdbcValues(CharSequenceHelper.subSequence(string, start, end), options);
        if (returnEmbeddable) {
            final StructAttributeValues subAttributeValues = StructHelper.getAttributeValues(aggregateJdbcType.getEmbeddableMappingType(), subValues, options);
            final EmbeddableMappingType embeddableMappingType = aggregateJdbcType.getEmbeddableMappingType();
            return StructHelper.instantiate(embeddableMappingType, subAttributeValues, options.getSessionFactory());
        }
        return subValues;
    }
    
    private static String unescape(final String string, final int start, final int end) {
        final StringBuilder sb = new StringBuilder(end - start);
        for (int i = start; i < end; ++i) {
            final char c = string.charAt(i);
            if (c == '\\') {
                ++i;
                final char cNext = string.charAt(i);
                switch (cNext) {
                    case '\"':
                    case '/':
                    case '\\': {
                        sb.append(cNext);
                        break;
                    }
                    case 'b': {
                        sb.append('\b');
                        break;
                    }
                    case 'f': {
                        sb.append('\f');
                        break;
                    }
                    case 'n': {
                        sb.append('\n');
                        break;
                    }
                    case 'r': {
                        sb.append('\r');
                        break;
                    }
                    case 't': {
                        sb.append('\t');
                        break;
                    }
                    case 'u': {
                        sb.append((char)Integer.parseInt(string, i + 1, i + 5, 16));
                        i += 4;
                        break;
                    }
                }
            }
            else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    
    enum State
    {
        KEY_START("\"\\s"), 
        KEY_QUOTE(""), 
        KEY_END(":\\s"), 
        VALUE_START("\"\\s"), 
        VALUE_QUOTE(""), 
        VALUE_END(",}\\s");
        
        final String expectedChars;
        
        private State(final String expectedChars) {
            this.expectedChars = expectedChars;
        }
        
        String expectedChars() {
            return this.expectedChars;
        }
    }
    
    private static class JsonAppender extends OutputStream implements SqlAppender
    {
        private static final char[] HEX_ARRAY;
        private final StringBuilder sb;
        private boolean escape;
        
        public JsonAppender(final StringBuilder sb) {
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
        public JsonAppender append(final char fragment) {
            if (this.escape) {
                this.appendEscaped(fragment);
            }
            else {
                this.sb.append(fragment);
            }
            return this;
        }
        
        @Override
        public JsonAppender append(final CharSequence csq) {
            return this.append(csq, 0, csq.length());
        }
        
        @Override
        public JsonAppender append(final CharSequence csq, final int start, final int end) {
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
                this.sb.append(JsonAppender.HEX_ARRAY[v >>> 4]);
                this.sb.append(JsonAppender.HEX_ARRAY[v & 0xF]);
            }
        }
        
        private void appendEscaped(final char fragment) {
            switch (fragment) {
                case '\0':
                case '\u0001':
                case '\u0002':
                case '\u0003':
                case '\u0004':
                case '\u0005':
                case '\u0006':
                case '\u0007':
                case '\u000b':
                case '\u000e':
                case '\u000f':
                case '\u0010':
                case '\u0011':
                case '\u0012':
                case '\u0013':
                case '\u0014':
                case '\u0015':
                case '\u0016':
                case '\u0017':
                case '\u0018':
                case '\u0019':
                case '\u001a':
                case '\u001b':
                case '\u001c':
                case '\u001d':
                case '\u001e':
                case '\u001f': {
                    this.sb.append("\\u").append(Integer.toHexString(fragment));
                    break;
                }
                case '\b': {
                    this.sb.append("\\b");
                    break;
                }
                case '\t': {
                    this.sb.append("\\t");
                    break;
                }
                case '\n': {
                    this.sb.append("\\n");
                    break;
                }
                case '\f': {
                    this.sb.append("\\f");
                    break;
                }
                case '\r': {
                    this.sb.append("\\r");
                    break;
                }
                case '\"': {
                    this.sb.append("\\\"");
                    break;
                }
                case '\\': {
                    this.sb.append("\\\\");
                    break;
                }
                default: {
                    this.sb.append(fragment);
                    break;
                }
            }
        }
        
        static {
            HEX_ARRAY = "0123456789ABCDEF".toCharArray();
        }
    }
    
    private static class CustomArrayList extends AbstractCollection<Object> implements Collection<Object>
    {
        Object[] array;
        int size;
        
        private CustomArrayList() {
            this.array = ArrayHelper.EMPTY_OBJECT_ARRAY;
        }
        
        public void ensureCapacity(final int minCapacity) {
            final int oldCapacity = this.array.length;
            if (minCapacity > oldCapacity) {
                int newCapacity = oldCapacity + (oldCapacity >> 1);
                newCapacity = Math.max(Math.max(newCapacity, minCapacity), 10);
                this.array = Arrays.copyOf(this.array, newCapacity);
            }
        }
        
        public Object[] getUnderlyingArray() {
            return this.array;
        }
        
        @Override
        public int size() {
            return this.size;
        }
        
        @Override
        public boolean add(final Object o) {
            if (this.size == this.array.length) {
                this.ensureCapacity(this.size + 1);
            }
            this.array[this.size++] = o;
            return true;
        }
        
        @Override
        public boolean isEmpty() {
            return this.size == 0;
        }
        
        @Override
        public boolean contains(final Object o) {
            for (int i = 0; i < this.size; ++i) {
                if (Objects.equals(o, this.array[i])) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public Iterator<Object> iterator() {
            return new Iterator<Object>() {
                int index;
                
                @Override
                public boolean hasNext() {
                    return this.index != CustomArrayList.this.size;
                }
                
                @Override
                public Object next() {
                    if (this.index == CustomArrayList.this.size) {
                        throw new NoSuchElementException();
                    }
                    return CustomArrayList.this.array[this.index++];
                }
            };
        }
        
        @Override
        public Object[] toArray() {
            return Arrays.copyOf(this.array, this.size);
        }
        
        @Override
        public <T> T[] toArray(final T[] a) {
            final T[] r = (T[])((a.length >= this.size) ? a : ((Object[])Array.newInstance(a.getClass().getComponentType(), this.size)));
            for (int i = 0; i < this.size; ++i) {
                r[i] = (T)this.array[i];
            }
            return null;
        }
    }
}
