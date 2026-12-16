// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

public class CamelCaseToUnderscoresNamingStrategy implements PhysicalNamingStrategy
{
    @Override
    public Identifier toPhysicalCatalogName(final Identifier logicalName, final JdbcEnvironment jdbcEnvironment) {
        return this.apply(logicalName, jdbcEnvironment);
    }
    
    @Override
    public Identifier toPhysicalSchemaName(final Identifier logicalName, final JdbcEnvironment jdbcEnvironment) {
        return this.apply(logicalName, jdbcEnvironment);
    }
    
    @Override
    public Identifier toPhysicalTableName(final Identifier logicalName, final JdbcEnvironment jdbcEnvironment) {
        return this.apply(logicalName, jdbcEnvironment);
    }
    
    @Override
    public Identifier toPhysicalSequenceName(final Identifier logicalName, final JdbcEnvironment jdbcEnvironment) {
        return this.apply(logicalName, jdbcEnvironment);
    }
    
    @Override
    public Identifier toPhysicalColumnName(final Identifier logicalName, final JdbcEnvironment jdbcEnvironment) {
        return this.apply(logicalName, jdbcEnvironment);
    }
    
    private Identifier apply(final Identifier name, final JdbcEnvironment jdbcEnvironment) {
        if (name == null) {
            return null;
        }
        final StringBuilder builder = new StringBuilder(name.getText().replace('.', '_'));
        for (int i = 1; i < builder.length() - 1; ++i) {
            if (this.isUnderscoreRequired(builder.charAt(), builder.charAt(), builder.charAt())) {
                builder.insert(i++, '_');
            }
        }
        return this.getIdentifier(builder.toString(), name.isQuoted(), jdbcEnvironment);
    }
    
    protected Identifier getIdentifier(String name, final boolean quoted, final JdbcEnvironment jdbcEnvironment) {
        if (this.isCaseInsensitive(jdbcEnvironment)) {
            name = name.toLowerCase(Locale.ROOT);
        }
        return new Identifier(name, quoted);
    }
    
    protected boolean isCaseInsensitive(final JdbcEnvironment jdbcEnvironment) {
        return true;
    }
    
    private boolean isUnderscoreRequired(final char before, final char current, final char after) {
        return Character.isLowerCase(before) && Character.isUpperCase(current) && Character.isLowerCase(after);
    }
}
