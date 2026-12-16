// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.library;

import com.dbsoftwares.djp.DonatorJoinCore;

public enum StandardLibrary
{
    SQLITE("org.sqlite.JDBC", "https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/{version}/sqlite-jdbc-{version}.jar", "3.30.1", checkType("SQLITE")), 
    H2("ru.elementcraft.commons.__libraries__.h2.jdbcx.JdbcDataSource", "https://repo1.maven.org/maven2/com/h2database/h2/{version}/h2-{version}.jar", "1.4.200", checkType("H2")), 
    HIKARIDB("ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.HikariDataSource", "https://repo1.maven.org/maven2/com/zaxxer/HikariCP/{version}/HikariCP-{version}.jar", "3.4.2", checkType("MYSQL", "SQLITE", "H2"));
    
    private final Library library;
    
    private StandardLibrary(final String className, final String downloadURL, final String version, final boolean load) {
        this.library = new Library(this.toString(), className, downloadURL, version, load);
    }
    
    private static boolean checkType(final String... types) {
        for (final String type : types) {
            final String storageType = DonatorJoinCore.getInstance().getConfiguration().getString("storage.type");
            if (storageType.equalsIgnoreCase(type)) {
                return true;
            }
            if (storageType.contains(":") && storageType.split(":")[0].equalsIgnoreCase(type)) {
                return true;
            }
        }
        return false;
    }
    
    public Library getLibrary() {
        return this.library;
    }
}
