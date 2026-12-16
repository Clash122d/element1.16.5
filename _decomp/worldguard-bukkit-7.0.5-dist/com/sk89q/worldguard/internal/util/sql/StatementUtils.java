// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.util.sql;

import java.sql.SQLException;
import java.sql.PreparedStatement;

public final class StatementUtils
{
    private StatementUtils() {
    }
    
    public static String preparePlaceHolders(final int length) {
        final StringBuilder builder = new StringBuilder();
        int i = 0;
        while (i < length) {
            builder.append("?");
            if (++i < length) {
                builder.append(",");
            }
        }
        return builder.toString();
    }
    
    public static void setValues(final PreparedStatement preparedStatement, final String... values) throws SQLException {
        for (int i = 0; i < values.length; ++i) {
            preparedStatement.setString(i + 1, values[i]);
        }
    }
}
