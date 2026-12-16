// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.c;

import java.util.function.BiConsumer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.LinkedList;
import java.sql.ResultSet;
import java.sql.Date;
import java.time.LocalDate;
import java.sql.SQLException;
import java.sql.DriverManager;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.bungee.PlHideProBungee;
import org.jetbrains.annotations.Nullable;
import java.sql.Connection;

public class b
{
    private static b a;
    private Connection b;
    
    private b() {
        (eu.nononitas.plhidepro.bungee.c.b.a = this).c();
        this.a("CREATE TABLE IF NOT EXISTS plugin_commands_info (PLUGIN varchar(250), COMMAND varchar(250), DATE DATE, HASH integer, UNIQUE (HASH))");
        this.e();
        this.f();
    }
    
    public static void a() {
        b.a = new b();
    }
    
    @Nullable
    public static b b() {
        return b.a;
    }
    
    public void c() {
        try {
            if (this.g() != null && !this.g().isClosed()) {
                PlHideProBungee.f().getLogger().severe("Error SQL: Could open a connection");
                PlHidePro.b().a("Error SQL: Could open a connection");
                return;
            }
            Class.forName("org.sqlite.JDBC");
            this.b = DriverManager.getConnection("jdbc:sqlite:" + PlHideProBungee.f().getDataFolder().getPath() + "/data.db", "", "");
        }
        catch (final SQLException | ClassNotFoundException ex) {
            ((Throwable)ex).printStackTrace();
        }
    }
    
    public void d() {
        try {
            if (!this.g().isClosed()) {
                try {
                    this.b.close();
                }
                catch (final SQLException ex) {
                    ex.printStackTrace();
                }
            }
        }
        catch (final SQLException ex2) {
            ex2.printStackTrace();
        }
    }
    
    private void e() {
        this.a("DELETE FROM plugin_commands_info WHERE DATE<='" + Date.valueOf(LocalDate.now().minusDays(30L)) + "'");
    }
    
    private void f() {
        try {
            final ResultSet executeQuery = this.g().prepareStatement("SELECT PLUGIN, COMMAND FROM plugin_commands_info").executeQuery();
            if (!executeQuery.isClosed()) {
                do {
                    eu.nononitas.plhidepro.c.b.a(executeQuery.getString(1), executeQuery.getString(2));
                } while (executeQuery.next());
            }
        }
        catch (final SQLException ex) {
            ex.printStackTrace();
        }
    }
    
    private void a(final String s) {
        final LinkedList list = new LinkedList();
        list.add(s);
        this.a(list);
    }
    
    private void a(final List<String> list) {
        try {
            final Iterator<String> iterator = list.iterator();
            while (iterator.hasNext()) {
                this.g().prepareStatement(iterator.next()).executeUpdate();
            }
        }
        catch (final SQLException ex) {
            ex.printStackTrace();
        }
    }
    
    public void a(final String s, final List<String> list) {
        final LinkedList list2 = new LinkedList();
        for (final String s2 : list) {
            list2.add("INSERT or REPLACE INTO plugin_commands_info VALUES (\"" + s + "\",\"" + s2 + "\",\"" + Date.valueOf(LocalDate.now()) + "\"," + (s + s2).hashCode() + ");");
        }
        this.a(list2);
    }
    
    public void a(final HashMap<String, List<String>> hashMap) {
        hashMap.forEach(this::a);
    }
    
    private Connection g() {
        return this.b;
    }
}
