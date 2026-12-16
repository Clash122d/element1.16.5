// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.sql.Statement;
import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.h2.util.JdbcUtils;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class Script extends Tool
{
    public static void main(final String... array) throws SQLException {
        new Script().runTool(array);
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        String s = null;
        String s2 = "";
        String s3 = "";
        String s4 = "backup.sql";
        String string = "";
        String string2 = "";
        for (int i = 0; array != null && i < array.length; ++i) {
            final String s5 = array[i];
            if (s5.equals("-url")) {
                s = array[++i];
            }
            else if (s5.equals("-user")) {
                s2 = array[++i];
            }
            else if (s5.equals("-password")) {
                s3 = array[++i];
            }
            else if (s5.equals("-script")) {
                s4 = array[++i];
            }
            else if (s5.equals("-options")) {
                final StringBuilder sb = new StringBuilder();
                final StringBuilder sb2 = new StringBuilder();
                ++i;
                while (i < array.length) {
                    final String upperEnglish = StringUtils.toUpperEnglish(array[i]);
                    if ("SIMPLE".equals(upperEnglish) || upperEnglish.startsWith("NO") || "DROP".equals(upperEnglish)) {
                        sb.append(' ');
                        sb.append(array[i]);
                    }
                    else if ("BLOCKSIZE".equals(upperEnglish)) {
                        sb.append(' ');
                        sb.append(array[i]);
                        ++i;
                        sb.append(' ');
                        sb.append(array[i]);
                    }
                    else {
                        sb2.append(' ');
                        sb2.append(array[i]);
                    }
                    ++i;
                }
                string = sb.toString();
                string2 = sb2.toString();
            }
            else {
                if (s5.equals("-help") || s5.equals("-?")) {
                    this.showUsage();
                    return;
                }
                this.showUsageAndThrowUnsupportedOption(s5);
            }
        }
        if (s == null) {
            this.showUsage();
            throw new SQLException("URL not set");
        }
        process(s, s2, s3, s4, string, string2);
    }
    
    public static void process(final String s, final String s2, final String s3, final String s4, final String s5, final String s6) throws SQLException {
        try (final Connection connection = JdbcUtils.getConnection(null, s, s2, s3)) {
            process(connection, s4, s5, s6);
        }
    }
    
    public static void process(final Connection connection, final String str, final String str2, final String str3) throws SQLException {
        try (final Statement statement = connection.createStatement()) {
            statement.execute("SCRIPT " + str2 + " TO '" + str + "' " + str3);
        }
    }
}
