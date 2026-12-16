// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import java.util.Objects;
import java.math.RoundingMode;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlTypedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.ResultSet;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public final class IdentifierGeneratorHelper
{
    private static final CoreMessageLogger LOG;
    @Deprecated(forRemoval = true, since = "6.2")
    public static final Serializable SHORT_CIRCUIT_INDICATOR;
    @Deprecated(forRemoval = true, since = "6.2")
    public static final Serializable POST_INSERT_INDICATOR;
    
    @Deprecated(since = "6.5", forRemoval = true)
    public static Object getGeneratedIdentity(final String path, final ResultSet resultSet, final PostInsertIdentityPersister persister, final WrapperOptions wrapperOptions) throws SQLException {
        if (!resultSet.next()) {
            throw new HibernateException("The database returned no natively generated identity value : " + path);
        }
        final JdbcMapping identifierType = ((SqlTypedMapping)persister.getIdentifierMapping()).getJdbcMapping();
        final Object id = identifierType.getJdbcValueExtractor().extract(resultSet, columnIndex(resultSet, persister), wrapperOptions);
        IdentifierGeneratorHelper.LOG.debugf("Natively generated identity (%s) : %s", path, id);
        return id;
    }
    
    private static int columnIndex(final ResultSet resultSet, final PostInsertIdentityPersister persister) {
        try {
            final ResultSetMetaData metaData = resultSet.getMetaData();
            final String keyColumnName = persister.getRootTableKeyColumnNames()[0];
            final Dialect dialect = persister.getFactory().getJdbcServices().getDialect();
            for (int i = 1; i <= metaData.getColumnCount(); ++i) {
                if (equal(keyColumnName, metaData.getColumnName(i), dialect)) {
                    return i;
                }
            }
        }
        catch (final SQLException e) {
            IdentifierGeneratorHelper.LOG.debugf("Could not determine column index from JDBC metadata", e);
        }
        return 1;
    }
    
    private static boolean equal(final String keyColumnName, final String alias, final Dialect dialect) {
        return alias.equalsIgnoreCase(keyColumnName) || alias.equalsIgnoreCase(StringHelper.unquote(keyColumnName, dialect));
    }
    
    public static IntegralDataTypeHolder getIntegralDataTypeHolder(final Class<?> integralType) {
        if (integralType == Long.class || integralType == Integer.class || integralType == Short.class) {
            return new BasicHolder(integralType);
        }
        if (integralType == BigInteger.class) {
            return new BigIntegerHolder();
        }
        if (integralType == BigDecimal.class) {
            return new BigDecimalHolder();
        }
        throw new IdentifierGenerationException("Unknown integral data type for ids : " + integralType.getName());
    }
    
    public static long extractLong(final IntegralDataTypeHolder holder) {
        if (holder.getClass() == BasicHolder.class) {
            ((BasicHolder)holder).checkInitialized();
            return ((BasicHolder)holder).value;
        }
        if (holder.getClass() == BigIntegerHolder.class) {
            ((BigIntegerHolder)holder).checkInitialized();
            return ((BigIntegerHolder)holder).value.longValue();
        }
        if (holder.getClass() == BigDecimalHolder.class) {
            ((BigDecimalHolder)holder).checkInitialized();
            return ((BigDecimalHolder)holder).value.longValue();
        }
        throw new IdentifierGenerationException("Unknown IntegralDataTypeHolder impl [" + holder);
    }
    
    public static BigInteger extractBigInteger(final IntegralDataTypeHolder holder) {
        if (holder.getClass() == BasicHolder.class) {
            ((BasicHolder)holder).checkInitialized();
            return BigInteger.valueOf(((BasicHolder)holder).value);
        }
        if (holder.getClass() == BigIntegerHolder.class) {
            ((BigIntegerHolder)holder).checkInitialized();
            return ((BigIntegerHolder)holder).value;
        }
        if (holder.getClass() == BigDecimalHolder.class) {
            ((BigDecimalHolder)holder).checkInitialized();
            return ((BigDecimalHolder)holder).value.toBigInteger();
        }
        throw new IdentifierGenerationException("Unknown IntegralDataTypeHolder impl [" + holder);
    }
    
    public static BigDecimal extractBigDecimal(final IntegralDataTypeHolder holder) {
        if (holder.getClass() == BasicHolder.class) {
            ((BasicHolder)holder).checkInitialized();
            return BigDecimal.valueOf(((BasicHolder)holder).value);
        }
        if (holder.getClass() == BigIntegerHolder.class) {
            ((BigIntegerHolder)holder).checkInitialized();
            return new BigDecimal(((BigIntegerHolder)holder).value);
        }
        if (holder.getClass() == BigDecimalHolder.class) {
            ((BigDecimalHolder)holder).checkInitialized();
            return ((BigDecimalHolder)holder).value;
        }
        throw new IdentifierGenerationException("Unknown IntegralDataTypeHolder impl [" + holder);
    }
    
    private IdentifierGeneratorHelper() {
    }
    
    static {
        LOG = CoreLogging.messageLogger(IdentifierGeneratorHelper.class);
        SHORT_CIRCUIT_INDICATOR = new Serializable() {
            @Override
            public String toString() {
                return "SHORT_CIRCUIT_INDICATOR";
            }
        };
        POST_INSERT_INDICATOR = new Serializable() {
            @Override
            public String toString() {
                return "POST_INSERT_INDICATOR";
            }
        };
    }
    
    @Internal
    public static class BasicHolder implements IntegralDataTypeHolder
    {
        private final Class<?> exactType;
        private long value;
        
        public BasicHolder(final Class<?> exactType) {
            this.value = Long.MIN_VALUE;
            this.exactType = exactType;
            if (exactType != Long.class && exactType != Integer.class && exactType != Short.class) {
                throw new IdentifierGenerationException("Invalid type for basic integral holder : " + exactType);
            }
        }
        
        public long getActualLongValue() {
            return this.value;
        }
        
        @Override
        public IntegralDataTypeHolder initialize(final long value) {
            this.value = value;
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder initialize(final ResultSet resultSet, final long defaultValue) throws SQLException {
            long value = resultSet.getLong(1);
            if (resultSet.wasNull()) {
                value = defaultValue;
            }
            return this.initialize(value);
        }
        
        @Override
        public void bind(final PreparedStatement preparedStatement, final int position) throws SQLException {
            IdentifierGeneratorHelper.LOG.tracef("binding parameter [%s] - [%s]", (long)position, this.value);
            preparedStatement.setLong(position, this.value);
        }
        
        @Override
        public IntegralDataTypeHolder increment() {
            this.checkInitialized();
            ++this.value;
            return this;
        }
        
        private void checkInitialized() {
            if (this.value == Long.MIN_VALUE) {
                throw new IdentifierGenerationException("integral holder was not initialized");
            }
        }
        
        @Override
        public IntegralDataTypeHolder add(final long addend) {
            this.checkInitialized();
            this.value += addend;
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder decrement() {
            this.checkInitialized();
            --this.value;
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder subtract(final long subtrahend) {
            this.checkInitialized();
            this.value -= subtrahend;
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder multiplyBy(final IntegralDataTypeHolder factor) {
            return this.multiplyBy(IdentifierGeneratorHelper.extractLong(factor));
        }
        
        @Override
        public IntegralDataTypeHolder multiplyBy(final long factor) {
            this.checkInitialized();
            this.value *= factor;
            return this;
        }
        
        @Override
        public boolean eq(final IntegralDataTypeHolder other) {
            return this.eq(IdentifierGeneratorHelper.extractLong(other));
        }
        
        @Override
        public boolean eq(final long value) {
            this.checkInitialized();
            return this.value == value;
        }
        
        @Override
        public boolean lt(final IntegralDataTypeHolder other) {
            return this.lt(IdentifierGeneratorHelper.extractLong(other));
        }
        
        @Override
        public boolean lt(final long value) {
            this.checkInitialized();
            return this.value < value;
        }
        
        @Override
        public boolean gt(final IntegralDataTypeHolder other) {
            return this.gt(IdentifierGeneratorHelper.extractLong(other));
        }
        
        @Override
        public boolean gt(final long value) {
            this.checkInitialized();
            return this.value > value;
        }
        
        @Override
        public IntegralDataTypeHolder copy() {
            final BasicHolder copy = new BasicHolder(this.exactType);
            copy.value = this.value;
            return copy;
        }
        
        @Override
        public Number makeValue() {
            this.checkInitialized();
            if (this.exactType == Long.class) {
                return this.value;
            }
            if (this.exactType == Integer.class) {
                return (int)this.value;
            }
            return (short)this.value;
        }
        
        @Override
        public Number makeValueThenIncrement() {
            final Number result = this.makeValue();
            ++this.value;
            return result;
        }
        
        @Override
        public Number makeValueThenAdd(final long addend) {
            final Number result = this.makeValue();
            this.value += addend;
            return result;
        }
        
        @Override
        public String toString() {
            return "BasicHolder[" + this.exactType.getName() + "[" + this.value + "]]";
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final BasicHolder that = (BasicHolder)o;
            return this.value == that.value;
        }
        
        @Override
        public int hashCode() {
            return (int)(this.value ^ this.value >>> 32);
        }
    }
    
    public static class BigIntegerHolder implements IntegralDataTypeHolder
    {
        private BigInteger value;
        
        @Override
        public IntegralDataTypeHolder initialize(final long value) {
            this.value = BigInteger.valueOf(value);
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder initialize(final ResultSet resultSet, final long defaultValue) throws SQLException {
            final BigDecimal rsValue = resultSet.getBigDecimal(1);
            if (resultSet.wasNull()) {
                return this.initialize(defaultValue);
            }
            this.value = rsValue.setScale(0, RoundingMode.UNNECESSARY).toBigInteger();
            return this;
        }
        
        @Override
        public void bind(final PreparedStatement preparedStatement, final int position) throws SQLException {
            preparedStatement.setBigDecimal(position, new BigDecimal(this.value));
        }
        
        @Override
        public IntegralDataTypeHolder increment() {
            this.checkInitialized();
            this.value = this.value.add(BigInteger.ONE);
            return this;
        }
        
        private void checkInitialized() {
            if (this.value == null) {
                throw new IdentifierGenerationException("integral holder was not initialized");
            }
        }
        
        @Override
        public IntegralDataTypeHolder add(final long increment) {
            this.checkInitialized();
            this.value = this.value.add(BigInteger.valueOf(increment));
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder decrement() {
            this.checkInitialized();
            this.value = this.value.subtract(BigInteger.ONE);
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder subtract(final long subtrahend) {
            this.checkInitialized();
            this.value = this.value.subtract(BigInteger.valueOf(subtrahend));
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder multiplyBy(final IntegralDataTypeHolder factor) {
            this.checkInitialized();
            this.value = this.value.multiply(IdentifierGeneratorHelper.extractBigInteger(factor));
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder multiplyBy(final long factor) {
            this.checkInitialized();
            this.value = this.value.multiply(BigInteger.valueOf(factor));
            return this;
        }
        
        @Override
        public boolean eq(final IntegralDataTypeHolder other) {
            this.checkInitialized();
            return this.value.compareTo(IdentifierGeneratorHelper.extractBigInteger(other)) == 0;
        }
        
        @Override
        public boolean eq(final long value) {
            this.checkInitialized();
            return this.value.compareTo(BigInteger.valueOf(value)) == 0;
        }
        
        @Override
        public boolean lt(final IntegralDataTypeHolder other) {
            this.checkInitialized();
            return this.value.compareTo(IdentifierGeneratorHelper.extractBigInteger(other)) < 0;
        }
        
        @Override
        public boolean lt(final long value) {
            this.checkInitialized();
            return this.value.compareTo(BigInteger.valueOf(value)) < 0;
        }
        
        @Override
        public boolean gt(final IntegralDataTypeHolder other) {
            this.checkInitialized();
            return this.value.compareTo(IdentifierGeneratorHelper.extractBigInteger(other)) > 0;
        }
        
        @Override
        public boolean gt(final long value) {
            this.checkInitialized();
            return this.value.compareTo(BigInteger.valueOf(value)) > 0;
        }
        
        @Override
        public IntegralDataTypeHolder copy() {
            final BigIntegerHolder copy = new BigIntegerHolder();
            copy.value = this.value;
            return copy;
        }
        
        @Override
        public Number makeValue() {
            this.checkInitialized();
            return this.value;
        }
        
        @Override
        public Number makeValueThenIncrement() {
            final Number result = this.makeValue();
            this.value = this.value.add(BigInteger.ONE);
            return result;
        }
        
        @Override
        public Number makeValueThenAdd(final long addend) {
            final Number result = this.makeValue();
            this.value = this.value.add(BigInteger.valueOf(addend));
            return result;
        }
        
        @Override
        public String toString() {
            return "BigIntegerHolder[" + this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final BigIntegerHolder that = (BigIntegerHolder)o;
            return Objects.equals(this.value, that.value);
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.value);
        }
    }
    
    public static class BigDecimalHolder implements IntegralDataTypeHolder
    {
        private BigDecimal value;
        
        @Override
        public IntegralDataTypeHolder initialize(final long value) {
            this.value = BigDecimal.valueOf(value);
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder initialize(final ResultSet resultSet, final long defaultValue) throws SQLException {
            final BigDecimal rsValue = resultSet.getBigDecimal(1);
            if (resultSet.wasNull()) {
                return this.initialize(defaultValue);
            }
            this.value = rsValue.setScale(0, RoundingMode.UNNECESSARY);
            return this;
        }
        
        @Override
        public void bind(final PreparedStatement preparedStatement, final int position) throws SQLException {
            preparedStatement.setBigDecimal(position, this.value);
        }
        
        @Override
        public IntegralDataTypeHolder increment() {
            this.checkInitialized();
            this.value = this.value.add(BigDecimal.ONE);
            return this;
        }
        
        private void checkInitialized() {
            if (this.value == null) {
                throw new IdentifierGenerationException("integral holder was not initialized");
            }
        }
        
        @Override
        public IntegralDataTypeHolder add(final long increment) {
            this.checkInitialized();
            this.value = this.value.add(BigDecimal.valueOf(increment));
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder decrement() {
            this.checkInitialized();
            this.value = this.value.subtract(BigDecimal.ONE);
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder subtract(final long subtrahend) {
            this.checkInitialized();
            this.value = this.value.subtract(BigDecimal.valueOf(subtrahend));
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder multiplyBy(final IntegralDataTypeHolder factor) {
            this.checkInitialized();
            this.value = this.value.multiply(IdentifierGeneratorHelper.extractBigDecimal(factor));
            return this;
        }
        
        @Override
        public IntegralDataTypeHolder multiplyBy(final long factor) {
            this.checkInitialized();
            this.value = this.value.multiply(BigDecimal.valueOf(factor));
            return this;
        }
        
        @Override
        public boolean eq(final IntegralDataTypeHolder other) {
            this.checkInitialized();
            return this.value.compareTo(IdentifierGeneratorHelper.extractBigDecimal(other)) == 0;
        }
        
        @Override
        public boolean eq(final long value) {
            this.checkInitialized();
            return this.value.compareTo(BigDecimal.valueOf(value)) == 0;
        }
        
        @Override
        public boolean lt(final IntegralDataTypeHolder other) {
            this.checkInitialized();
            return this.value.compareTo(IdentifierGeneratorHelper.extractBigDecimal(other)) < 0;
        }
        
        @Override
        public boolean lt(final long value) {
            this.checkInitialized();
            return this.value.compareTo(BigDecimal.valueOf(value)) < 0;
        }
        
        @Override
        public boolean gt(final IntegralDataTypeHolder other) {
            this.checkInitialized();
            return this.value.compareTo(IdentifierGeneratorHelper.extractBigDecimal(other)) > 0;
        }
        
        @Override
        public boolean gt(final long value) {
            this.checkInitialized();
            return this.value.compareTo(BigDecimal.valueOf(value)) > 0;
        }
        
        @Override
        public IntegralDataTypeHolder copy() {
            final BigDecimalHolder copy = new BigDecimalHolder();
            copy.value = this.value;
            return copy;
        }
        
        @Override
        public Number makeValue() {
            this.checkInitialized();
            return this.value;
        }
        
        @Override
        public Number makeValueThenIncrement() {
            final Number result = this.makeValue();
            this.value = this.value.add(BigDecimal.ONE);
            return result;
        }
        
        @Override
        public Number makeValueThenAdd(final long addend) {
            final Number result = this.makeValue();
            this.value = this.value.add(BigDecimal.valueOf(addend));
            return result;
        }
        
        @Override
        public String toString() {
            return "BigDecimalHolder[" + this.value;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final BigDecimalHolder that = (BigDecimalHolder)o;
            return Objects.equals(this.value, that.value);
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.value);
        }
    }
}
