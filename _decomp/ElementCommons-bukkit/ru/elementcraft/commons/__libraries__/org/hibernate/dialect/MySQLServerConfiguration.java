// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.DatabaseMetaData;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo;

public class MySQLServerConfiguration
{
    private final int bytesPerCharacter;
    private final boolean noBackslashEscapesEnabled;
    
    public MySQLServerConfiguration(final int bytesPerCharacter, final boolean noBackslashEscapesEnabled) {
        this.bytesPerCharacter = bytesPerCharacter;
        this.noBackslashEscapesEnabled = noBackslashEscapesEnabled;
    }
    
    public int getBytesPerCharacter() {
        return this.bytesPerCharacter;
    }
    
    public boolean isNoBackslashEscapesEnabled() {
        return this.noBackslashEscapesEnabled;
    }
    
    public static MySQLServerConfiguration fromDialectResolutionInfo(final DialectResolutionInfo info) {
        Integer bytesPerCharacter = null;
        Boolean noBackslashEscapes = null;
        final DatabaseMetaData databaseMetaData = info.getDatabaseMetadata();
        if (databaseMetaData != null) {
            try (final Statement s = databaseMetaData.getConnection().createStatement()) {
                final ResultSet rs = s.executeQuery("SELECT @@character_set_database, @@sql_mode");
                if (rs.next()) {
                    final String characterSet = rs.getString(1);
                    final int collationIndex = characterSet.indexOf(95);
                    final String s2 = (collationIndex == -1) ? characterSet : characterSet.substring(0, collationIndex);
                    switch (s2) {
                        case "utf16":
                        case "utf16le":
                        case "utf32":
                        case "utf8mb4":
                        case "gb18030": {
                            bytesPerCharacter = 4;
                        }
                        case "utf8":
                        case "utf8mb3":
                        case "eucjpms":
                        case "ujis": {
                            bytesPerCharacter = 3;
                            break;
                        }
                        case "ucs2":
                        case "cp932":
                        case "big5":
                        case "euckr":
                        case "gb2312":
                        case "gbk":
                        case "sjis": {
                            bytesPerCharacter = 2;
                            break;
                        }
                        default: {
                            bytesPerCharacter = 1;
                            break;
                        }
                    }
                    final String sqlMode = rs.getString(2);
                    noBackslashEscapes = sqlMode.toLowerCase().contains("no_backslash_escapes");
                }
            }
            catch (final SQLException ex) {}
        }
        if (bytesPerCharacter == null) {
            bytesPerCharacter = ConfigurationHelper.getInt("hibernate.dialect.mysql.bytes_per_character", info.getConfigurationValues(), 4);
        }
        if (noBackslashEscapes == null) {
            noBackslashEscapes = ConfigurationHelper.getBoolean("hibernate.dialect.mysql.no_backslash_escapes", info.getConfigurationValues(), false);
        }
        return new MySQLServerConfiguration(bytesPerCharacter, noBackslashEscapes);
    }
    
    @Deprecated(since = "6.4")
    public static MySQLServerConfiguration fromDatabaseMetadata(final DatabaseMetaData databaseMetaData) {
        int bytesPerCharacter = 4;
        boolean noBackslashEscapes = false;
        if (databaseMetaData != null) {
            try (final Statement s = databaseMetaData.getConnection().createStatement()) {
                final ResultSet rs = s.executeQuery("SELECT @@character_set_database, @@sql_mode");
                if (rs.next()) {
                    final String characterSet = rs.getString(1);
                    final int collationIndex = characterSet.indexOf(95);
                    final String s2 = (collationIndex == -1) ? characterSet : characterSet.substring(0, collationIndex);
                    switch (s2) {
                        case "utf16":
                        case "utf16le":
                        case "utf32":
                        case "utf8mb4":
                        case "gb18030": {
                            break;
                        }
                        case "utf8":
                        case "utf8mb3":
                        case "eucjpms":
                        case "ujis": {
                            bytesPerCharacter = 3;
                            break;
                        }
                        case "ucs2":
                        case "cp932":
                        case "big5":
                        case "euckr":
                        case "gb2312":
                        case "gbk":
                        case "sjis": {
                            bytesPerCharacter = 2;
                            break;
                        }
                        default: {
                            bytesPerCharacter = 1;
                            break;
                        }
                    }
                    final String sqlMode = rs.getString(2);
                    if (sqlMode.toLowerCase().contains("no_backslash_escapes")) {
                        noBackslashEscapes = true;
                    }
                }
            }
            catch (final SQLException ex) {}
        }
        return new MySQLServerConfiguration(bytesPerCharacter, noBackslashEscapes);
    }
}
