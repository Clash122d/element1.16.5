// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util;

import java.io.IOException;
import java.io.InputStream;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import ru.elementcraft.commons.__libraries__.h2.store.FileLister;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.sql.SQLException;
import java.util.Properties;
import java.io.PrintStream;

public abstract class Tool
{
    protected PrintStream out;
    private Properties resources;
    
    public Tool() {
        this.out = System.out;
    }
    
    public void setOut(final PrintStream out) {
        this.out = out;
    }
    
    public abstract void runTool(final String... p0) throws SQLException;
    
    protected SQLException showUsageAndThrowUnsupportedOption(final String s) throws SQLException {
        this.showUsage();
        throw this.throwUnsupportedOption(s);
    }
    
    protected SQLException throwUnsupportedOption(final String s) throws SQLException {
        throw DbException.getJdbcSQLException(50100, s);
    }
    
    protected void printNoDatabaseFilesFound(String dir, final String str) {
        dir = FileLister.getDir(dir);
        StringBuilder sb;
        if (!FileUtils.isDirectory(dir)) {
            sb = new StringBuilder("Directory not found: ");
            sb.append(dir);
        }
        else {
            sb = new StringBuilder("No database files have been found");
            sb.append(" in directory ").append(dir);
            if (str != null) {
                sb.append(" for the database ").append(str);
            }
        }
        this.out.println(sb.toString());
    }
    
    protected void showUsage() {
        if (this.resources == null) {
            this.resources = new Properties();
            final String str = "/ru/elementcraft/commons/__libraries__/h2/res/javadoc.properties";
            try {
                final byte[] resource = Utils.getResource(str);
                if (resource != null) {
                    this.resources.load(new ByteArrayInputStream(resource));
                }
            }
            catch (final IOException ex) {
                this.out.println("Cannot load " + str);
            }
        }
        final String name = this.getClass().getName();
        this.out.println(this.resources.get(name));
        this.out.println("Usage: java " + this.getClass().getName() + " <options>");
        this.out.println(this.resources.get(name + ".main"));
        this.out.println("See also https://h2database.com/javadoc/" + name.replace('.', '/') + ".html");
    }
    
    public static boolean isOption(final String str, final String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.startsWith(str2)) {
            throw DbException.getUnsupportedException("expected: " + str2 + " got: " + str);
        }
        return false;
    }
}
