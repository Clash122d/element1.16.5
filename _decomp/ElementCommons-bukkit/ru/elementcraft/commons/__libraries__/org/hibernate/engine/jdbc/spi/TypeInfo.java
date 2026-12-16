// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.ArrayHelper;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedHashSet;
import java.sql.DatabaseMetaData;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreMessageLogger;

public class TypeInfo
{
    private static final CoreMessageLogger LOG;
    private final String typeName;
    private final int jdbcTypeCode;
    private final String[] createParams;
    private final boolean unsigned;
    private final int precision;
    private final short minimumScale;
    private final short maximumScale;
    private final boolean fixedPrecisionScale;
    private final String literalPrefix;
    private final String literalSuffix;
    private final boolean caseSensitive;
    private final TypeSearchability searchability;
    private final TypeNullability nullability;
    
    private TypeInfo(final String typeName, final int jdbcTypeCode, final String[] createParams, final boolean unsigned, final int precision, final short minimumScale, final short maximumScale, final boolean fixedPrecisionScale, final String literalPrefix, final String literalSuffix, final boolean caseSensitive, final TypeSearchability searchability, final TypeNullability nullability) {
        this.typeName = typeName;
        this.jdbcTypeCode = jdbcTypeCode;
        this.createParams = createParams;
        this.unsigned = unsigned;
        this.precision = precision;
        this.minimumScale = minimumScale;
        this.maximumScale = maximumScale;
        this.fixedPrecisionScale = fixedPrecisionScale;
        this.literalPrefix = literalPrefix;
        this.literalSuffix = literalSuffix;
        this.caseSensitive = caseSensitive;
        this.searchability = searchability;
        this.nullability = nullability;
    }
    
    public static LinkedHashSet<TypeInfo> extractTypeInfo(final DatabaseMetaData metaData) {
        final LinkedHashSet<TypeInfo> typeInfoSet = new LinkedHashSet<TypeInfo>();
        try {
            final ResultSet resultSet = metaData.getTypeInfo();
            try {
                while (resultSet.next()) {
                    typeInfoSet.add(new TypeInfo(resultSet.getString("TYPE_NAME"), resultSet.getInt("DATA_TYPE"), interpretCreateParams(resultSet.getString("CREATE_PARAMS")), resultSet.getBoolean("UNSIGNED_ATTRIBUTE"), resultSet.getInt("PRECISION"), resultSet.getShort("MINIMUM_SCALE"), resultSet.getShort("MAXIMUM_SCALE"), resultSet.getBoolean("FIXED_PREC_SCALE"), resultSet.getString("LITERAL_PREFIX"), resultSet.getString("LITERAL_SUFFIX"), resultSet.getBoolean("CASE_SENSITIVE"), TypeSearchability.interpret(resultSet.getShort("SEARCHABLE")), TypeNullability.interpret(resultSet.getShort("NULLABLE"))));
                }
            }
            catch (final SQLException e) {
                TypeInfo.LOG.unableToAccessTypeInfoResultSet(e.toString());
                try {
                    resultSet.close();
                }
                catch (final SQLException e) {
                    TypeInfo.LOG.unableToReleaseTypeInfoResultSet();
                }
            }
            finally {
                try {
                    resultSet.close();
                }
                catch (final SQLException e2) {
                    TypeInfo.LOG.unableToReleaseTypeInfoResultSet();
                }
            }
        }
        catch (final SQLException e3) {
            TypeInfo.LOG.unableToRetrieveTypeInfoResultSet(e3.toString());
        }
        return typeInfoSet;
    }
    
    private static String[] interpretCreateParams(final String value) {
        if (value == null || value.length() == 0) {
            return ArrayHelper.EMPTY_STRING_ARRAY;
        }
        return value.split(",");
    }
    
    public String getTypeName() {
        return this.typeName;
    }
    
    public int getJdbcTypeCode() {
        return this.jdbcTypeCode;
    }
    
    public String[] getCreateParams() {
        return this.createParams;
    }
    
    public boolean isUnsigned() {
        return this.unsigned;
    }
    
    public int getPrecision() {
        return this.precision;
    }
    
    public short getMinimumScale() {
        return this.minimumScale;
    }
    
    public short getMaximumScale() {
        return this.maximumScale;
    }
    
    public boolean isFixedPrecisionScale() {
        return this.fixedPrecisionScale;
    }
    
    public String getLiteralPrefix() {
        return this.literalPrefix;
    }
    
    public String getLiteralSuffix() {
        return this.literalSuffix;
    }
    
    public boolean isCaseSensitive() {
        return this.caseSensitive;
    }
    
    public TypeSearchability getSearchability() {
        return this.searchability;
    }
    
    public TypeNullability getNullability() {
        return this.nullability;
    }
    
    static {
        LOG = Logger.getMessageLogger(CoreMessageLogger.class, TypeInfo.class.getName());
    }
}
