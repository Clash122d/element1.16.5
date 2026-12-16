// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.StringBuilderSqlAppender;
import java.time.format.DateTimeFormatterBuilder;
import java.util.TimeZone;
import java.sql.Time;
import java.util.Calendar;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.DateTimeUtils;
import java.util.Date;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.PrimitiveByteArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.SqlAppender;
import java.time.OffsetDateTime;
import java.time.Instant;
import java.time.temporal.TemporalAccessor;
import java.time.temporal.TemporalField;
import java.time.temporal.ChronoField;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.LocalDate;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.IntegerJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.CharSequenceHelper;
import java.util.ArrayList;
import java.sql.CallableStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.time.format.DateTimeFormatter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.StructJdbcType;

public abstract class AbstractPostgreSQLStructJdbcType implements StructJdbcType
{
    private static final DateTimeFormatter LOCAL_DATE_TIME;
    private static final DateTimeFormatter LOCAL_DATE;
    private final String typeName;
    private final int[] orderMapping;
    private final int[] inverseOrderMapping;
    private final EmbeddableMappingType embeddableMappingType;
    
    protected AbstractPostgreSQLStructJdbcType(final EmbeddableMappingType embeddableMappingType, final String typeName, final int[] orderMapping) {
        this.typeName = typeName;
        this.embeddableMappingType = embeddableMappingType;
        this.orderMapping = orderMapping;
        if (orderMapping == null) {
            this.inverseOrderMapping = null;
        }
        else {
            final int[] inverseOrderMapping = new int[orderMapping.length];
            for (int i = 0; i < orderMapping.length; ++i) {
                inverseOrderMapping[orderMapping[i]] = i;
            }
            this.inverseOrderMapping = inverseOrderMapping;
        }
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 2002;
    }
    
    @Override
    public String getStructTypeName() {
        return this.typeName;
    }
    
    @Override
    public EmbeddableMappingType getEmbeddableMappingType() {
        return this.embeddableMappingType;
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer precision, final Integer scale, final TypeConfiguration typeConfiguration) {
        if (this.embeddableMappingType == null) {
            return typeConfiguration.getJavaTypeRegistry().getDescriptor(Object[].class);
        }
        return (JavaType<T>)this.embeddableMappingType.getMappedJavaType();
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getObject(rs.getObject(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getObject(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getObject(statement.getObject(name), options);
            }
            
            private X getObject(final Object object, final WrapperOptions options) throws SQLException {
                if (object == null) {
                    return null;
                }
                return ((AbstractPostgreSQLStructJdbcType)this.getJdbcType()).fromString(object.toString(), this.getJavaType(), options);
            }
        };
    }
    
    protected <X> X fromString(final String string, final JavaType<X> javaType, final WrapperOptions options) throws SQLException {
        if (string == null) {
            return null;
        }
        final boolean returnEmbeddable = javaType.getJavaTypeClass() != Object[].class;
        int end;
        Object[] array;
        if (this.embeddableMappingType == null) {
            assert !returnEmbeddable;
            final ArrayList<Object> values = new ArrayList<Object>(8);
            end = this.deserializeStruct(string, 0, string.length() - 1, values);
            array = values.toArray();
        }
        else {
            array = new Object[this.embeddableMappingType.getJdbcValueCount() + (this.embeddableMappingType.isPolymorphic() ? 1 : 0)];
            end = this.deserializeStruct(string, 0, 0, array, returnEmbeddable, options);
        }
        assert end == string.length();
        if (returnEmbeddable) {
            final StructAttributeValues attributeValues = this.getAttributeValues(this.embeddableMappingType, this.orderMapping, array, options);
            return (X)StructHelper.instantiate(this.embeddableMappingType, attributeValues, options.getSessionFactory());
        }
        if (this.inverseOrderMapping != null) {
            StructHelper.orderJdbcValues(this.embeddableMappingType, this.inverseOrderMapping, array.clone(), array);
        }
        return (X)array;
    }
    
    private int deserializeStruct(final String string, final int begin, final int end, final ArrayList<Object> values) {
        int column = 0;
        boolean inQuote = false;
        boolean hasEscape = false;
        assert string.charAt(begin) == '(';
        int start = begin + 1;
        int element = 1;
        for (int i = start; i < string.length(); ++i) {
            final char c = string.charAt(i);
            switch (c) {
                case '\"': {
                    if (inQuote) {
                        if (i + 1 != end && string.charAt(i + 1) == '\"') {
                            ++i;
                            hasEscape = true;
                            break;
                        }
                        if (hasEscape) {
                            values.add(unescape(string, start, i));
                        }
                        else {
                            values.add(string.substring(start, i));
                        }
                        ++column;
                        inQuote = false;
                    }
                    else {
                        inQuote = true;
                    }
                    hasEscape = false;
                    start = i + 1;
                    break;
                }
                case ',': {
                    if (!inQuote) {
                        if (column < element) {
                            if (start == i) {
                                values.add(null);
                            }
                            else {
                                values.add(string.substring(start, i));
                            }
                            ++column;
                        }
                        start = i + 1;
                        ++element;
                        break;
                    }
                    break;
                }
                case ')': {
                    if (!inQuote) {
                        if (column < element) {
                            if (start == i) {
                                values.add(null);
                            }
                            else {
                                values.add(string.substring(start, i));
                            }
                        }
                        return i + 1;
                    }
                    break;
                }
            }
        }
        throw new IllegalArgumentException("Struct not properly formed: " + string.subSequence(start, end));
    }
    
    private int deserializeStruct(final String string, final int begin, final int quotes, final Object[] values, final boolean returnEmbeddable, final WrapperOptions options) throws SQLException {
        int column = 0;
        boolean inQuote = false;
        StringBuilder escapingSb = null;
        assert string.charAt(begin) == '(';
        int i;
        int start;
        for (start = (i = begin + 1); i < string.length(); ++i) {
            final char c = string.charAt(i);
            final int expectedQuoteCount;
            switch (c) {
                case '\\':
                    Label_0307: {
                        if (!inQuote) {
                            break Label_0307;
                        }
                        expectedQuoteCount = 1 << quotes;
                        if (!repeatsChar(string, i, expectedQuoteCount, '\\')) {
                            break Label_0307;
                        }
                        if (isDoubleQuote(string, i + expectedQuoteCount, expectedQuoteCount)) {
                            if (escapingSb == null) {
                                escapingSb = new StringBuilder();
                            }
                            escapingSb.append(string, start, i);
                            escapingSb.append('\"');
                            i += expectedQuoteCount + expectedQuoteCount - 1;
                            start = i + 1;
                            break;
                        }
                        assert repeatsChar(string, i + expectedQuoteCount, expectedQuoteCount, '\\');
                        if (i != start || !this.isBinary(column)) {
                            if (escapingSb == null) {
                                escapingSb = new StringBuilder();
                            }
                            escapingSb.append(string, start, i);
                            escapingSb.append('\\');
                            start = i + expectedQuoteCount + expectedQuoteCount;
                        }
                        i += expectedQuoteCount + expectedQuoteCount - 1;
                        break;
                    }
                case '\"': {
                    if (inQuote) {
                        if (isDoubleQuote(string, i, 1 << quotes + 1)) {
                            if (escapingSb == null) {
                                escapingSb = new StringBuilder();
                            }
                            escapingSb.append(string, start, i);
                            escapingSb.append('\"');
                            i += (1 << quotes + 1) - 1;
                            start = i + 1;
                            break;
                        }
                        assert isDoubleQuote(string, i, 1 << quotes);
                        final JdbcMapping jdbcMapping = this.getJdbcValueSelectable(column).getJdbcMapping();
                        switch (jdbcMapping.getJdbcType().getDefaultSqlTypeCode()) {
                            case 91: {
                                values[column] = fromRawObject(jdbcMapping, this.parseDate(CharSequenceHelper.subSequence(string, start, i)), options);
                                break;
                            }
                            case 92:
                            case 2013:
                            case 3007: {
                                values[column] = fromRawObject(jdbcMapping, this.parseTime(CharSequenceHelper.subSequence(string, start, i)), options);
                                break;
                            }
                            case 93: {
                                values[column] = fromRawObject(jdbcMapping, this.parseTimestamp(CharSequenceHelper.subSequence(string, start, i), jdbcMapping.getJdbcJavaType()), options);
                                break;
                            }
                            case 2014:
                            case 3003: {
                                values[column] = fromRawObject(jdbcMapping, this.parseTimestampWithTimeZone(CharSequenceHelper.subSequence(string, start, i), jdbcMapping.getJdbcJavaType()), options);
                                break;
                            }
                            case -4:
                            case -3:
                            case -2:
                            case 4003: {
                                final int backslashes = 1 << quotes + 1;
                                assert repeatsChar(string, start, backslashes, '\\');
                                final int xCharPosition = start + backslashes;
                                assert string.charAt(xCharPosition) == 'x';
                                values[column] = fromString(jdbcMapping, string, xCharPosition + 1, i);
                                break;
                            }
                            default: {
                                if (escapingSb == null || escapingSb.length() == 0) {
                                    values[column] = fromString(jdbcMapping, string, start, i);
                                    break;
                                }
                                escapingSb.append(string, start, i);
                                values[column] = fromString(jdbcMapping, escapingSb, 0, escapingSb.length());
                                escapingSb.setLength();
                                break;
                            }
                        }
                        ++column;
                        inQuote = false;
                        i += 1 << quotes;
                        if (string.charAt(i) == ')') {
                            assert column == values.length;
                            return i + 1;
                        }
                        else {
                            assert string.charAt(i) == ',';
                        }
                    }
                    else {
                        final int expectedQuotes = 1 << quotes;
                        assert isDoubleQuote(string, i, expectedQuotes);
                        i += expectedQuotes - 1;
                        if (string.charAt(i + 1) == '(') {
                            final JdbcMapping jdbcMapping2 = this.getJdbcValueSelectable(column).getJdbcMapping();
                            if (jdbcMapping2.getJdbcType() instanceof AbstractPostgreSQLStructJdbcType) {
                                final AbstractPostgreSQLStructJdbcType structJdbcType = (AbstractPostgreSQLStructJdbcType)jdbcMapping2.getJdbcType();
                                final Object[] subValues = new Object[structJdbcType.embeddableMappingType.getJdbcValueCount()];
                                final int subEnd = structJdbcType.deserializeStruct(string, i + 1, quotes + 1, subValues, returnEmbeddable, options);
                                if (returnEmbeddable) {
                                    final StructAttributeValues attributeValues = structJdbcType.getAttributeValues(structJdbcType.embeddableMappingType, structJdbcType.orderMapping, subValues, options);
                                    final Object subValue = StructHelper.instantiate(structJdbcType.embeddableMappingType, attributeValues, options.getSessionFactory());
                                    values[column] = subValue;
                                }
                                else {
                                    if (structJdbcType.inverseOrderMapping != null) {
                                        StructHelper.orderJdbcValues(structJdbcType.embeddableMappingType, structJdbcType.inverseOrderMapping, subValues.clone(), subValues);
                                    }
                                    values[column] = subValues;
                                }
                                ++column;
                                assert isDoubleQuote(string, subEnd, expectedQuotes);
                                i = subEnd + expectedQuotes;
                                if (string.charAt(i) == ')') {
                                    assert column == values.length;
                                    return i + 1;
                                }
                                else {
                                    assert string.charAt(i) == ',';
                                }
                            }
                            else {
                                inQuote = true;
                            }
                        }
                        else if (string.charAt(i + 1) == '{') {
                            final JdbcMapping jdbcMapping2 = this.getJdbcValueSelectable(column).getJdbcMapping();
                            if (jdbcMapping2 instanceof BasicPluralType) {
                                final BasicPluralType<?, ?> pluralType = (BasicPluralType<?, ?>)jdbcMapping2;
                                final ArrayList<Object> arrayList = new ArrayList<Object>();
                                final int subEnd = this.deserializeArray(string, i + 1, quotes + 1, arrayList, (BasicType<Object>)pluralType.getElementType(), returnEmbeddable, options);
                                assert string.charAt(subEnd - 1) == '}';
                                values[column] = pluralType.getJdbcJavaType().wrap(arrayList, options);
                                ++column;
                                assert isDoubleQuote(string, subEnd, expectedQuotes);
                                i = subEnd + expectedQuotes;
                                if (string.charAt(i) == ')') {
                                    assert column == values.length;
                                    return i + 1;
                                }
                                else {
                                    assert string.charAt(i) == ',';
                                }
                            }
                            else {
                                inQuote = true;
                            }
                        }
                        else {
                            inQuote = true;
                        }
                    }
                    start = i + 1;
                    break;
                }
                case ',': {
                    if (!inQuote) {
                        if (start == i) {
                            values[column] = null;
                        }
                        else {
                            final JdbcMapping jdbcMapping = this.getJdbcValueSelectable(column).getJdbcMapping();
                            if (jdbcMapping.getJdbcType().getDefaultSqlTypeCode() == 16) {
                                values[column] = fromRawObject(jdbcMapping, string.charAt(start) == 't', options);
                            }
                            else if (jdbcMapping.getJavaTypeDescriptor().getJavaTypeClass().isEnum() && jdbcMapping.getJdbcType().isInteger()) {
                                values[column] = fromRawObject(jdbcMapping, ((JavaType<Object>)IntegerJavaType.INSTANCE).fromEncodedString(string, start, i), options);
                            }
                            else {
                                values[column] = fromString(jdbcMapping, string, start, i);
                            }
                        }
                        ++column;
                        start = i + 1;
                        break;
                    }
                    break;
                }
                case ')': {
                    if (!inQuote) {
                        if (column < values.length) {
                            if (start == i) {
                                values[column] = null;
                            }
                            else {
                                final JdbcMapping jdbcMapping = this.getJdbcValueSelectable(column).getJdbcMapping();
                                if (jdbcMapping.getJdbcType().getDefaultSqlTypeCode() == 16) {
                                    values[column] = fromRawObject(jdbcMapping, string.charAt(start) == 't', options);
                                }
                                else if (jdbcMapping.getJavaTypeDescriptor().getJavaTypeClass().isEnum() && jdbcMapping.getJdbcType().isInteger()) {
                                    values[column] = fromRawObject(jdbcMapping, ((JavaType<Object>)IntegerJavaType.INSTANCE).fromEncodedString(string, start, i), options);
                                }
                                else {
                                    values[column] = fromString(jdbcMapping, string, start, i);
                                }
                            }
                        }
                        return i + 1;
                    }
                    break;
                }
                case '{': {
                    if (inQuote) {
                        break;
                    }
                    final BasicPluralType<?, ?> pluralType2 = (BasicPluralType<?, ?>)this.getJdbcValueSelectable(column).getJdbcMapping();
                    final ArrayList<Object> arrayList2 = new ArrayList<Object>();
                    i = this.deserializeArray(string, i, quotes + 1, arrayList2, (BasicType<Object>)pluralType2.getElementType(), returnEmbeddable, options);
                    assert string.charAt(i - 1) == '}';
                    values[column] = pluralType2.getJdbcJavaType().wrap(arrayList2, options);
                    ++column;
                    if (string.charAt(i) == ')') {
                        assert column == values.length;
                        return i + 1;
                    }
                    else {
                        assert string.charAt(i) == ',';
                        start = i + 1;
                        break;
                    }
                    break;
                }
            }
        }
        throw new IllegalArgumentException("Struct not properly formed: " + string.substring(start));
    }
    
    private boolean isBinary(final int column) {
        return isBinary(this.getJdbcValueSelectable(column).getJdbcMapping());
    }
    
    private static boolean isBinary(final JdbcMapping jdbcMapping) {
        switch (jdbcMapping.getJdbcType().getDefaultSqlTypeCode()) {
            case -4:
            case -3:
            case -2:
            case 4003: {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    private int deserializeArray(final String string, final int begin, final int quotes, final ArrayList<Object> values, final BasicType<Object> elementType, final boolean returnEmbeddable, final WrapperOptions options) throws SQLException {
        boolean inQuote = false;
        StringBuilder escapingSb = null;
        assert string.charAt(begin) == '{';
        int i;
        int start;
        for (start = (i = begin + 1); i < string.length(); ++i) {
            final char c = string.charAt(i);
            final int expectedQuoteCount;
            switch (c) {
                case '\\':
                    Label_0294: {
                        if (!inQuote) {
                            break Label_0294;
                        }
                        expectedQuoteCount = 1 << quotes;
                        if (!repeatsChar(string, i, expectedQuoteCount, '\\')) {
                            break Label_0294;
                        }
                        if (isDoubleQuote(string, i + expectedQuoteCount, expectedQuoteCount)) {
                            if (escapingSb == null) {
                                escapingSb = new StringBuilder();
                            }
                            escapingSb.append(string, start, i);
                            escapingSb.append('\"');
                            i += expectedQuoteCount + expectedQuoteCount - 1;
                            start = i + 1;
                            break;
                        }
                        assert repeatsChar(string, i + expectedQuoteCount, expectedQuoteCount, '\\');
                        if (i != start || !isBinary(elementType)) {
                            if (escapingSb == null) {
                                escapingSb = new StringBuilder();
                            }
                            escapingSb.append(string, start, i);
                            escapingSb.append('\\');
                            start = i + expectedQuoteCount + expectedQuoteCount;
                        }
                        i += expectedQuoteCount + expectedQuoteCount - 1;
                        break;
                    }
                case '\"': {
                    if (inQuote) {
                        if (isDoubleQuote(string, i, 1 << quotes + 1)) {
                            if (escapingSb == null) {
                                escapingSb = new StringBuilder();
                            }
                            escapingSb.append(string, start, i);
                            escapingSb.append('\"');
                            i += (1 << quotes + 1) - 1;
                            start = i + 1;
                            break;
                        }
                        assert isDoubleQuote(string, i, 1 << quotes);
                        switch (elementType.getJdbcType().getDefaultSqlTypeCode()) {
                            case 91: {
                                values.add(fromRawObject(elementType, this.parseDate(CharSequenceHelper.subSequence(string, start, i)), options));
                                break;
                            }
                            case 92:
                            case 2013:
                            case 3007: {
                                values.add(fromRawObject(elementType, this.parseTime(CharSequenceHelper.subSequence(string, start, i)), options));
                                break;
                            }
                            case 93: {
                                values.add(fromRawObject(elementType, this.parseTimestamp(CharSequenceHelper.subSequence(string, start, i), elementType.getJdbcJavaType()), options));
                                break;
                            }
                            case 2014:
                            case 3003: {
                                values.add(fromRawObject(elementType, this.parseTimestampWithTimeZone(CharSequenceHelper.subSequence(string, start, i), elementType.getJdbcJavaType()), options));
                                break;
                            }
                            case -4:
                            case -3:
                            case -2:
                            case 4003: {
                                final int backslashes = 1 << quotes + 1;
                                assert repeatsChar(string, start, backslashes, '\\');
                                final int xCharPosition = start + backslashes;
                                assert string.charAt(xCharPosition) == 'x';
                                values.add(fromString(elementType, string, xCharPosition + 1, i));
                                break;
                            }
                            default: {
                                if (escapingSb == null || escapingSb.length() == 0) {
                                    values.add(fromString(elementType, string, start, i));
                                    break;
                                }
                                escapingSb.append(string, start, i);
                                values.add(fromString(elementType, escapingSb, 0, escapingSb.length()));
                                escapingSb.setLength();
                                break;
                            }
                        }
                        inQuote = false;
                        i += 1 << quotes;
                        if (string.charAt(i) == '}') {
                            return i + 1;
                        }
                        assert string.charAt(i) == ',';
                    }
                    else {
                        final int expectedQuotes = 1 << quotes;
                        assert isDoubleQuote(string, i, expectedQuotes);
                        i += expectedQuotes - 1;
                        if (string.charAt(i + 1) == '(') {
                            if (elementType.getJdbcType() instanceof AbstractPostgreSQLStructJdbcType) {
                                final AbstractPostgreSQLStructJdbcType structJdbcType = (AbstractPostgreSQLStructJdbcType)elementType.getJdbcType();
                                final Object[] subValues = new Object[structJdbcType.embeddableMappingType.getJdbcValueCount()];
                                final int subEnd = structJdbcType.deserializeStruct(string, i + 1, quotes + 1, subValues, returnEmbeddable, options);
                                if (returnEmbeddable) {
                                    final StructAttributeValues attributeValues = structJdbcType.getAttributeValues(structJdbcType.embeddableMappingType, structJdbcType.orderMapping, subValues, options);
                                    final Object subValue = StructHelper.instantiate(structJdbcType.embeddableMappingType, attributeValues, options.getSessionFactory());
                                    values.add(subValue);
                                }
                                else {
                                    if (structJdbcType.inverseOrderMapping != null) {
                                        StructHelper.orderJdbcValues(structJdbcType.embeddableMappingType, structJdbcType.inverseOrderMapping, subValues.clone(), subValues);
                                    }
                                    values.add(subValues);
                                }
                                assert isDoubleQuote(string, subEnd, expectedQuotes);
                                i = subEnd + expectedQuotes;
                                if (string.charAt(i) == '}') {
                                    return i + 1;
                                }
                                assert string.charAt(i) == ',';
                            }
                            else {
                                inQuote = true;
                            }
                        }
                        else {
                            inQuote = true;
                        }
                    }
                    start = i + 1;
                    switch (elementType.getJdbcType().getDefaultSqlTypeCode()) {
                        case -4:
                        case -3:
                        case -2:
                        case 4003: {
                            final int backslashes = 1 << quotes + 1;
                            assert repeatsChar(string, start, backslashes, '\\');
                            i += backslashes;
                            break;
                        }
                    }
                    break;
                }
                case ',': {
                    if (!inQuote) {
                        if (start == i) {
                            values.add(null);
                        }
                        else if (elementType.getJdbcType().getDefaultSqlTypeCode() == 16) {
                            values.add(fromRawObject(elementType, string.charAt(start) == 't', options));
                        }
                        else if (elementType.getJavaTypeDescriptor().getJavaTypeClass().isEnum() && elementType.getJdbcType().isInteger()) {
                            values.add(fromRawObject(elementType, ((JavaType<Object>)IntegerJavaType.INSTANCE).fromEncodedString(string, start, i), options));
                        }
                        else {
                            values.add(fromString(elementType, string, start, i));
                        }
                        start = i + 1;
                        break;
                    }
                    break;
                }
                case '}': {
                    if (!inQuote) {
                        if (start == i) {
                            values.add(null);
                        }
                        else if (elementType.getJdbcType().getDefaultSqlTypeCode() == 16) {
                            values.add(fromRawObject(elementType, string.charAt(start) == 't', options));
                        }
                        else if (elementType.getJavaTypeDescriptor().getJavaTypeClass().isEnum() && elementType.getJdbcType().isInteger()) {
                            values.add(fromRawObject(elementType, ((JavaType<Object>)IntegerJavaType.INSTANCE).fromEncodedString(string, start, i), options));
                        }
                        else {
                            values.add(fromString(elementType, string, start, i));
                        }
                        return i + 1;
                    }
                    break;
                }
            }
        }
        throw new IllegalArgumentException("Array not properly formed: " + string.substring(start));
    }
    
    private SelectableMapping getJdbcValueSelectable(final int jdbcValueSelectableIndex) {
        if (this.orderMapping != null) {
            final int numberOfAttributeMappings = this.embeddableMappingType.getNumberOfAttributeMappings();
            final int size = numberOfAttributeMappings + (this.embeddableMappingType.isPolymorphic() ? 1 : 0);
            int count = 0;
            for (int i = 0; i < size; ++i) {
                final ValuedModelPart modelPart = StructHelper.getEmbeddedPart(this.embeddableMappingType, this.orderMapping[i]);
                final MappingType mappedType = modelPart.getMappedType();
                if (mappedType instanceof EmbeddableMappingType) {
                    final EmbeddableMappingType embeddableMappingType = (EmbeddableMappingType)mappedType;
                    final SelectableMapping aggregateMapping = embeddableMappingType.getAggregateMapping();
                    if (aggregateMapping == null) {
                        final SelectableMapping subSelectable = embeddableMappingType.getJdbcValueSelectable(jdbcValueSelectableIndex - count);
                        if (subSelectable != null) {
                            return subSelectable;
                        }
                        count += embeddableMappingType.getJdbcValueCount();
                    }
                    else {
                        if (count == jdbcValueSelectableIndex) {
                            return aggregateMapping;
                        }
                        ++count;
                    }
                }
                else {
                    if (count == jdbcValueSelectableIndex) {
                        return (SelectableMapping)modelPart;
                    }
                    count += modelPart.getJdbcTypeCount();
                }
            }
            return null;
        }
        return this.embeddableMappingType.getJdbcValueSelectable(jdbcValueSelectableIndex);
    }
    
    private static boolean repeatsChar(final String string, int start, final int times, final char expectedChar) {
        final int end = start + times;
        if (end < string.length()) {
            while (start < end) {
                if (string.charAt(start) != expectedChar) {
                    return false;
                }
                ++start;
            }
            return true;
        }
        return false;
    }
    
    private static boolean isDoubleQuote(final String string, int start, final int escapes) {
        if (escapes == 1) {
            return string.charAt(start) == '\"';
        }
        assert (escapes & 0x1) == 0x0 : "Only an even number of escapes allowed";
        final int end = start + escapes;
        if (end < string.length()) {
            while (start < end) {
                final char c1 = string.charAt(start);
                final char c2 = string.charAt(start + 1);
                switch (c1) {
                    case '\\': {
                        if (c2 != '\\' && c2 != '\"') {
                            return false;
                        }
                        break;
                    }
                    case '\"': {
                        if (c2 != '\"') {
                            return false;
                        }
                        break;
                    }
                    default: {
                        return false;
                    }
                }
                start += 2;
            }
            return string.charAt(end - 1) == '\"';
        }
        return false;
    }
    
    private Object fromString(final int selectableIndex, final String string, final int start, final int end) {
        return fromString(this.getJdbcValueSelectable(selectableIndex).getJdbcMapping(), string, start, end);
    }
    
    private static Object fromString(final JdbcMapping jdbcMapping, final CharSequence charSequence, final int start, final int end) {
        return jdbcMapping.getJdbcJavaType().fromEncodedString(charSequence, start, end);
    }
    
    private static Object fromRawObject(final JdbcMapping jdbcMapping, final Object raw, final WrapperOptions options) {
        return jdbcMapping.getJdbcJavaType().wrap(raw, options);
    }
    
    private Object parseDate(final CharSequence subSequence) {
        return AbstractPostgreSQLStructJdbcType.LOCAL_DATE.parse(subSequence, LocalDate::from);
    }
    
    private Object parseTime(final CharSequence subSequence) {
        return DateTimeFormatter.ISO_LOCAL_TIME.parse(subSequence, LocalTime::from);
    }
    
    private Object parseTimestamp(final CharSequence subSequence, final JavaType<?> jdbcJavaType) {
        final TemporalAccessor temporalAccessor = AbstractPostgreSQLStructJdbcType.LOCAL_DATE_TIME.parse(subSequence);
        final LocalDateTime localDateTime = LocalDateTime.from(temporalAccessor);
        final Timestamp timestamp = Timestamp.valueOf(localDateTime);
        timestamp.setNanos(temporalAccessor.get(ChronoField.NANO_OF_SECOND));
        return timestamp;
    }
    
    private Object parseTimestampWithTimeZone(final CharSequence subSequence, final JavaType<?> jdbcJavaType) {
        final TemporalAccessor temporalAccessor = AbstractPostgreSQLStructJdbcType.LOCAL_DATE_TIME.parse(subSequence);
        if (!temporalAccessor.isSupported(ChronoField.OFFSET_SECONDS)) {
            return LocalDateTime.from(temporalAccessor);
        }
        if (jdbcJavaType.getJavaTypeClass() == Instant.class) {
            return Instant.from(temporalAccessor);
        }
        return OffsetDateTime.from(temporalAccessor);
    }
    
    private static String unescape(final CharSequence string, final int start, final int end) {
        final StringBuilder sb = new StringBuilder(end - start);
        for (int i = start; i < end; ++i) {
            final char c = string.charAt(i);
            if (c == '\\' || c == '\"') {
                ++i;
                sb.append(string.charAt(i));
            }
            else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
    
    @Override
    public Object createJdbcValue(final Object domainValue, final WrapperOptions options) throws SQLException {
        assert this.embeddableMappingType != null;
        final StringBuilder sb = new StringBuilder();
        this.serializeStructTo(new PostgreSQLAppender(sb), domainValue, options);
        return sb.toString();
    }
    
    @Override
    public Object[] extractJdbcValues(final Object rawJdbcValue, final WrapperOptions options) throws SQLException {
        assert this.embeddableMappingType != null;
        final Object[] array = new Object[this.embeddableMappingType.getJdbcValueCount()];
        this.deserializeStruct(this.getRawStructFromJdbcValue(rawJdbcValue), 0, 0, array, true, options);
        if (this.inverseOrderMapping != null) {
            StructHelper.orderJdbcValues(this.embeddableMappingType, this.inverseOrderMapping, array.clone(), array);
        }
        return array;
    }
    
    protected String getRawStructFromJdbcValue(final Object rawJdbcValue) {
        return rawJdbcValue.toString();
    }
    
    protected <X> String toString(final X value, final JavaType<X> javaType, final WrapperOptions options) throws SQLException {
        if (value == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder();
        this.serializeStructTo(new PostgreSQLAppender(sb), value, options);
        return sb.toString();
    }
    
    private void serializeStructTo(final PostgreSQLAppender appender, final Object value, final WrapperOptions options) throws SQLException {
        this.serializeDomainValueTo(appender, options, value, '(');
        appender.append(')');
    }
    
    private void serializeDomainValueTo(final PostgreSQLAppender appender, final WrapperOptions options, final Object domainValue, final char separator) throws SQLException {
        this.serializeJdbcValuesTo(appender, options, StructHelper.getJdbcValues(this.embeddableMappingType, this.orderMapping, domainValue, options), separator);
    }
    
    private void serializeJdbcValuesTo(final PostgreSQLAppender appender, final WrapperOptions options, final Object[] jdbcValues, char separator) throws SQLException {
        for (int i = 0; i < jdbcValues.length; ++i) {
            appender.append(separator);
            separator = ',';
            final Object jdbcValue = jdbcValues[i];
            if (jdbcValue != null) {
                final SelectableMapping selectableMapping = (this.orderMapping == null) ? this.embeddableMappingType.getJdbcValueSelectable(i) : this.embeddableMappingType.getJdbcValueSelectable(this.orderMapping[i]);
                final JdbcMapping jdbcMapping = selectableMapping.getJdbcMapping();
                if (jdbcMapping.getJdbcType() instanceof AbstractPostgreSQLStructJdbcType) {
                    appender.quoteStart();
                    ((AbstractPostgreSQLStructJdbcType)jdbcMapping.getJdbcType()).serializeJdbcValuesTo(appender, options, (Object[])jdbcValue, '(');
                    appender.append(')');
                    appender.quoteEnd();
                }
                else {
                    this.serializeConvertedBasicTo(appender, options, jdbcMapping, jdbcValue);
                }
            }
        }
    }
    
    private void serializeConvertedBasicTo(final PostgreSQLAppender appender, final WrapperOptions options, final JdbcMapping jdbcMapping, final Object subValue) throws SQLException {
        final JavaType<Object> jdbcJavaType = (JavaType<Object>)jdbcMapping.getJdbcJavaType();
        switch (jdbcMapping.getJdbcType().getDefaultSqlTypeCode()) {
            case -6:
            case 4:
            case 5: {
                if (subValue instanceof Boolean) {
                    appender.append(subValue ? '1' : '0');
                    break;
                }
                if (subValue instanceof Enum) {
                    appender.appendSql(((Enum)subValue).ordinal());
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
                appender.append(subValue.toString());
                break;
            }
            case -15:
            case -9:
            case 1:
            case 12: {
                if (subValue instanceof Boolean) {
                    appender.append(subValue ? 'Y' : 'N');
                    break;
                }
            }
            case -16:
            case -1:
            case 4001:
            case 4002:
            case 6000:
            case 6001: {
                appender.quoteStart();
                appender.append((CharSequence)subValue);
                appender.quoteEnd();
                break;
            }
            case 91:
            case 92:
            case 93:
            case 2013:
            case 2014:
            case 3003:
            case 3007: {
                this.appendTemporal(appender, jdbcMapping, subValue, options);
                break;
            }
            case -4:
            case -3:
            case -2:
            case 4003: {
                final byte[] bytes = jdbcJavaType.unwrap(subValue, byte[].class, options);
                appender.ensureCanFit(appender.quote + 1 + (bytes.length << 1));
                appender.append('\\');
                appender.append('\\');
                appender.append('x');
                PrimitiveByteArrayJavaType.INSTANCE.appendString(appender, bytes);
                break;
            }
            case 3000: {
                appender.append(subValue.toString());
                break;
            }
            case 2003: {
                if (subValue != null) {
                    final int length = Array.getLength(subValue);
                    if (length == 0) {
                        appender.append("{}");
                    }
                    else {
                        final BasicType<Object> elementType = ((BasicPluralType)jdbcMapping).getElementType();
                        appender.quoteStart();
                        appender.append('{');
                        Object arrayElement = Array.get(subValue, 0);
                        if (arrayElement == null) {
                            appender.appendNull();
                        }
                        else {
                            this.serializeConvertedBasicTo(appender, options, elementType, arrayElement);
                        }
                        for (int i = 1; i < length; ++i) {
                            arrayElement = Array.get(subValue, i);
                            appender.append(',');
                            if (arrayElement == null) {
                                appender.appendNull();
                            }
                            else {
                                this.serializeConvertedBasicTo(appender, options, elementType, arrayElement);
                            }
                        }
                        appender.append('}');
                        appender.quoteEnd();
                    }
                    break;
                }
                break;
            }
            case 2002: {
                if (subValue != null) {
                    final AbstractPostgreSQLStructJdbcType structJdbcType = (AbstractPostgreSQLStructJdbcType)jdbcMapping.getJdbcType();
                    appender.quoteStart();
                    structJdbcType.serializeJdbcValuesTo(appender, options, (Object[])subValue, '(');
                    appender.append(')');
                    appender.quoteEnd();
                    break;
                }
                break;
            }
            default: {
                throw new UnsupportedOperationException("Unsupported JdbcType nested in struct: " + jdbcMapping.getJdbcType());
            }
        }
    }
    
    private StructAttributeValues getAttributeValues(final EmbeddableMappingType embeddableMappingType, final int[] orderMapping, final Object[] rawJdbcValues, final WrapperOptions options) throws SQLException {
        final int numberOfAttributeMappings = embeddableMappingType.getNumberOfAttributeMappings();
        final int size = numberOfAttributeMappings + (embeddableMappingType.isPolymorphic() ? 1 : 0);
        final StructAttributeValues attributeValues = new StructAttributeValues(numberOfAttributeMappings, (Object[])((orderMapping != null) ? null : rawJdbcValues));
        int jdbcIndex = 0;
        for (int i = 0; i < size; ++i) {
            int attributeIndex;
            if (orderMapping == null) {
                attributeIndex = i;
            }
            else {
                attributeIndex = orderMapping[i];
            }
            jdbcIndex += this.injectAttributeValue(StructHelper.getEmbeddedPart(embeddableMappingType, attributeIndex), attributeValues, attributeIndex, rawJdbcValues, jdbcIndex, options);
        }
        return attributeValues;
    }
    
    private int injectAttributeValue(final ValuedModelPart modelPart, final StructAttributeValues attributeValues, final int attributeIndex, final Object[] rawJdbcValues, final int jdbcIndex, final WrapperOptions options) throws SQLException {
        final MappingType mappedType = modelPart.getMappedType();
        final Object rawJdbcValue = rawJdbcValues[jdbcIndex];
        int jdbcValueCount;
        if (mappedType instanceof EmbeddableMappingType) {
            final EmbeddableMappingType embeddableMappingType = (EmbeddableMappingType)mappedType;
            if (embeddableMappingType.getAggregateMapping() != null) {
                jdbcValueCount = 1;
                attributeValues.setAttributeValue(attributeIndex, rawJdbcValue);
            }
            else {
                jdbcValueCount = embeddableMappingType.getJdbcValueCount();
                final Object[] subJdbcValues = new Object[jdbcValueCount];
                System.arraycopy(rawJdbcValues, jdbcIndex, subJdbcValues, 0, subJdbcValues.length);
                final StructAttributeValues subValues = this.getAttributeValues(embeddableMappingType, null, subJdbcValues, options);
                attributeValues.setAttributeValue(attributeIndex, StructHelper.instantiate(embeddableMappingType, subValues, options.getSessionFactory()));
            }
        }
        else {
            assert modelPart.getJdbcTypeCount() == 1;
            jdbcValueCount = 1;
            final JdbcMapping jdbcMapping = modelPart.getSingleJdbcMapping();
            final Object jdbcValue = jdbcMapping.getJdbcJavaType().wrap(rawJdbcValue, options);
            attributeValues.setAttributeValue(attributeIndex, jdbcMapping.convertToDomainValue(jdbcValue));
        }
        return jdbcValueCount;
    }
    
    private void appendTemporal(final SqlAppender appender, final JdbcMapping jdbcMapping, final Object value, final WrapperOptions options) {
        final TimeZone jdbcTimeZone = getJdbcTimeZone(options);
        final JavaType<Object> javaType = (JavaType<Object>)jdbcMapping.getJdbcJavaType();
        appender.append('\"');
        switch (jdbcMapping.getJdbcType().getJdbcTypeCode()) {
            case 91: {
                if (value instanceof Date) {
                    DateTimeUtils.appendAsDate(appender, (Date)value);
                    break;
                }
                if (value instanceof Calendar) {
                    DateTimeUtils.appendAsDate(appender, (Calendar)value);
                    break;
                }
                if (value instanceof TemporalAccessor) {
                    DateTimeUtils.appendAsDate(appender, (TemporalAccessor)value);
                    break;
                }
                DateTimeUtils.appendAsDate(appender, javaType.unwrap(value, Date.class, options));
                break;
            }
            case 92:
            case 2013:
            case 3007: {
                if (value instanceof Date) {
                    DateTimeUtils.appendAsTime(appender, (Date)value, jdbcTimeZone);
                    break;
                }
                if (value instanceof Calendar) {
                    DateTimeUtils.appendAsTime(appender, (Calendar)value, jdbcTimeZone);
                    break;
                }
                if (value instanceof TemporalAccessor) {
                    final TemporalAccessor temporalAccessor = (TemporalAccessor)value;
                    if (temporalAccessor.isSupported(ChronoField.OFFSET_SECONDS)) {
                        DateTimeUtils.appendAsTime(appender, temporalAccessor, true, jdbcTimeZone);
                    }
                    else {
                        DateTimeUtils.appendAsLocalTime(appender, temporalAccessor);
                    }
                    break;
                }
                DateTimeUtils.appendAsTime(appender, javaType.unwrap(value, Time.class, options), jdbcTimeZone);
                break;
            }
            case 93:
            case 2014:
            case 3003: {
                if (value instanceof Date) {
                    DateTimeUtils.appendAsTimestampWithMicros(appender, (Date)value, jdbcTimeZone);
                    break;
                }
                if (value instanceof Calendar) {
                    DateTimeUtils.appendAsTimestampWithMillis(appender, (Calendar)value, jdbcTimeZone);
                    break;
                }
                if (value instanceof TemporalAccessor) {
                    final TemporalAccessor temporalAccessor = (TemporalAccessor)value;
                    DateTimeUtils.appendAsTimestampWithMicros(appender, temporalAccessor, temporalAccessor.isSupported(ChronoField.OFFSET_SECONDS), jdbcTimeZone);
                    break;
                }
                DateTimeUtils.appendAsTimestampWithMicros(appender, javaType.unwrap(value, Date.class, options), jdbcTimeZone);
                break;
            }
            default: {
                throw new IllegalArgumentException();
            }
        }
        appender.append('\"');
    }
    
    private static TimeZone getJdbcTimeZone(final WrapperOptions options) {
        return (options == null || options.getJdbcTimeZone() == null) ? TimeZone.getDefault() : options.getJdbcTimeZone();
    }
    
    protected <X> Object getBindValue(final X value, final WrapperOptions options) throws SQLException {
        return StructHelper.getJdbcValues(this.embeddableMappingType, this.orderMapping, value, options);
    }
    
    static {
        LOCAL_DATE_TIME = new DateTimeFormatterBuilder().parseCaseInsensitive().append(DateTimeFormatter.ISO_LOCAL_DATE).appendLiteral(' ').append(DateTimeFormatter.ISO_LOCAL_TIME).optionalStart().appendOffset("+HH:mm", "+00").toFormatter();
        LOCAL_DATE = new DateTimeFormatterBuilder().parseCaseInsensitive().append(DateTimeFormatter.ISO_LOCAL_DATE).optionalStart().appendLiteral(' ').append(DateTimeFormatter.ISO_LOCAL_TIME).optionalStart().appendOffset("+HH:mm", "+00").toFormatter();
    }
    
    private static class PostgreSQLAppender extends StringBuilderSqlAppender
    {
        private int quote;
        
        public PostgreSQLAppender(final StringBuilder sb) {
            super(sb);
            this.quote = 1;
        }
        
        public void quoteStart() {
            this.append('\"');
            this.quote <<= 1;
        }
        
        public void quoteEnd() {
            this.quote >>= 1;
            this.append('\"');
        }
        
        public void appendNull() {
            this.sb.append("NULL");
        }
        
        @Override
        public PostgreSQLAppender append(final char fragment) {
            if (this.quote != 1) {
                this.appendWithQuote(fragment);
            }
            else {
                this.sb.append(fragment);
            }
            return this;
        }
        
        @Override
        public PostgreSQLAppender append(final CharSequence csq) {
            return this.append(csq, 0, csq.length());
        }
        
        @Override
        public PostgreSQLAppender append(final CharSequence csq, final int start, final int end) {
            if (this.quote != 1) {
                final int len = end - start;
                this.sb.ensureCapacity();
                for (int i = start; i < end; ++i) {
                    this.appendWithQuote(csq.charAt(i));
                }
            }
            else {
                this.sb.append(csq, start, end);
            }
            return this;
        }
        
        private void appendWithQuote(final char fragment) {
            if (fragment == '\"' || fragment == '\\') {
                this.sb.ensureCapacity();
                for (int i = 1; i < this.quote; ++i) {
                    this.sb.append('\\');
                }
            }
            this.sb.append(fragment);
        }
        
        public void ensureCanFit(final int lengthIncrease) {
            this.sb.ensureCapacity();
        }
    }
}
