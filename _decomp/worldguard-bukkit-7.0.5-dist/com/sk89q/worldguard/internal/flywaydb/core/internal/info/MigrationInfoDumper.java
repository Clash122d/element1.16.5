// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.info;

import com.sk89q.worldguard.internal.flywaydb.core.internal.util.DateUtils;
import com.sk89q.worldguard.internal.flywaydb.core.internal.util.StringUtils;
import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationInfo;

public class MigrationInfoDumper
{
    private static final int MINIMUM_CONSOLE_WIDTH = 80;
    
    private MigrationInfoDumper() {
    }
    
    public static String dumpToAsciiTable(final MigrationInfo[] migrationInfos) {
        return dumpToAsciiTable(migrationInfos, 80);
    }
    
    public static String dumpToAsciiTable(final MigrationInfo[] migrationInfos, final int consoleWidth) {
        final int descriptionWidth = Math.max(consoleWidth, 80) - 54;
        final StringBuilder table = new StringBuilder();
        table.append("+----------------+-").append(StringUtils.trimOrPad("", descriptionWidth, '-')).append("-+---------------------+---------+\n");
        table.append("| Version        | ").append(StringUtils.trimOrPad("Description", descriptionWidth)).append(" | Installed on        | State   |\n");
        table.append("+----------------+-").append(StringUtils.trimOrPad("", descriptionWidth, '-')).append("-+---------------------+---------+\n");
        if (migrationInfos.length == 0) {
            table.append("| No migrations found                                                         |\n");
        }
        else {
            for (final MigrationInfo migrationInfo : migrationInfos) {
                table.append("| ").append(StringUtils.trimOrPad(migrationInfo.getVersion().toString(), 14));
                table.append(" | ").append(StringUtils.trimOrPad(migrationInfo.getDescription(), descriptionWidth));
                table.append(" | ").append(StringUtils.trimOrPad(DateUtils.formatDateAsIsoString(migrationInfo.getInstalledOn()), 19));
                table.append(" | ").append(StringUtils.trimOrPad(migrationInfo.getState().getDisplayName(), 7));
                table.append(" |\n");
            }
        }
        table.append("+----------------+-").append(StringUtils.trimOrPad("", descriptionWidth, '-')).append("-+---------------------+---------+");
        return table.toString();
    }
}
