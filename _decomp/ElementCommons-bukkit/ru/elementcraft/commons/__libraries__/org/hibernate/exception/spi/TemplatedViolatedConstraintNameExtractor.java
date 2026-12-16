// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.exception.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import java.sql.SQLException;
import java.util.function.Function;

public class TemplatedViolatedConstraintNameExtractor implements ViolatedConstraintNameExtractor
{
    private final Function<SQLException, String> extractConstraintName;
    
    public TemplatedViolatedConstraintNameExtractor(final Function<SQLException, String> extractConstraintName) {
        this.extractConstraintName = extractConstraintName;
    }
    
    @Override
    public String extractConstraintName(SQLException sqle) {
        try {
            String constraintName = null;
            do {
                constraintName = this.extractConstraintName.apply(sqle);
                if (sqle.getNextException() == null) {
                    break;
                }
                if (sqle.getNextException() == sqle) {
                    break;
                }
                sqle = NullnessUtil.castNonNull(sqle.getNextException());
            } while (constraintName == null);
            return constraintName;
        }
        catch (final NumberFormatException nfe) {
            return null;
        }
    }
    
    public static String extractUsingTemplate(final String templateStart, final String templateEnd, final String message) {
        final int templateStartPosition = message.indexOf(templateStart);
        if (templateStartPosition < 0) {
            return null;
        }
        final int start = templateStartPosition + templateStart.length();
        int end = message.indexOf(templateEnd, start);
        if (end < 0) {
            end = message.length();
        }
        return message.substring(start, end);
    }
}
