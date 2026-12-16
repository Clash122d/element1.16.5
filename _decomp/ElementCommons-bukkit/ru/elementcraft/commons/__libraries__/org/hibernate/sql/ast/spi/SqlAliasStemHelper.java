// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;

public class SqlAliasStemHelper
{
    public static final SqlAliasStemHelper INSTANCE;
    
    public String generateStemFromEntityName(final String entityName) {
        return this.acronym(this.toSimpleEntityName(entityName));
    }
    
    private String toSimpleEntityName(final String entityName) {
        String simpleName = StringHelper.unqualify(entityName);
        if (simpleName.contains("$")) {
            simpleName = simpleName.substring(simpleName.lastIndexOf(36) + 1);
        }
        if (StringHelper.isEmpty(simpleName)) {
            throw new AssertionFailure("Could not determine simple name as base for alias [" + entityName);
        }
        return simpleName;
    }
    
    public String generateStemFromAttributeName(final String attributeName) {
        return this.acronym(attributeName);
    }
    
    private String acronym(final String name) {
        final StringBuilder string = new StringBuilder();
        char last = '\0';
        for (int i = 0; i < name.length(); ++i) {
            final char ch = name.charAt(i);
            if (Character.isLetter(ch) && (string.length() == 0 || (Character.isUpperCase(ch) && !Character.isUpperCase(last)))) {
                string.append(Character.toLowerCase(ch));
            }
            last = ch;
        }
        return (string.length() == 0) ? "z" : string.toString();
    }
    
    static {
        INSTANCE = new SqlAliasStemHelper();
    }
}
