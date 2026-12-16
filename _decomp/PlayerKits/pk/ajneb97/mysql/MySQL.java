// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.mysql;

import java.sql.ResultSet;
import org.bukkit.plugin.Plugin;
import pk.ajneb97.model.JugadorDatos;
import pk.ajneb97.model.KitJugador;
import java.util.ArrayList;
import org.bukkit.Bukkit;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.SQLException;
import pk.ajneb97.PlayerKits;
import org.bukkit.configuration.file.FileConfiguration;

public class MySQL
{
    public static boolean isEnabled(final FileConfiguration config) {
        return config.getString("Config.mysql_database.enabled").equals("true");
    }
    
    public static void createTable(final PlayerKits plugin) {
        try {
            Throwable t = null;
            try {
                final Connection connection = plugin.getConnection();
                try {
                    final PreparedStatement statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS playerkits_data (`UUID` varchar(200), `PLAYER_NAME` varchar(50), `KIT_NAME` varchar(50), `BUYED` INT(5), `ONE_TIME` INT(5), `COOLDOWN` LONG )");
                    statement.executeUpdate();
                }
                finally {
                    if (connection != null) {
                        connection.close();
                    }
                }
            }
            finally {
                if (t == null) {
                    final Throwable exception;
                    t = exception;
                }
                else {
                    final Throwable exception;
                    if (t != exception) {
                        t.addSuppressed(exception);
                    }
                }
            }
        }
        catch (final SQLException e) {
            e.printStackTrace();
        }
    }
    
    public static void getJugadorByUUID(final String uuid, final PlayerKits plugin, final MySQLJugadorCallback callback) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                final ArrayList<KitJugador> kitsJugador = new ArrayList<KitJugador>();
                String nombre = null;
                try {
                    Throwable t = null;
                    try {
                        final Connection connection = plugin.getConnection();
                        try {
                            final PreparedStatement statement = connection.prepareStatement("SELECT * FROM playerkits_data WHERE uuid=?");
                            statement.setString(1, uuid);
                            final ResultSet resultado = statement.executeQuery();
                            while (resultado.next()) {
                                final int buyed = resultado.getInt("BUYED");
                                boolean buyedBool = false;
                                if (buyed == 1) {
                                    buyedBool = true;
                                }
                                final int oneTime = resultado.getInt("ONE_TIME");
                                boolean oneTimeBool = false;
                                if (oneTime == 1) {
                                    oneTimeBool = true;
                                }
                                final long cooldown = resultado.getLong("COOLDOWN");
                                final String kit = resultado.getString("KIT_NAME");
                                kitsJugador.add(new KitJugador(kit, oneTimeBool, cooldown, buyedBool));
                                nombre = resultado.getString("PLAYER_NAME");
                            }
                        }
                        finally {
                            if (connection != null) {
                                connection.close();
                            }
                        }
                    }
                    finally {
                        if (t == null) {
                            final Throwable exception;
                            t = exception;
                        }
                        else {
                            final Throwable exception;
                            if (t != exception) {
                                t.addSuppressed(exception);
                            }
                        }
                    }
                }
                catch (final SQLException e) {
                    e.printStackTrace();
                }
                if (kitsJugador.size() >= 1) {
                    final JugadorDatos j = new JugadorDatos(nombre, uuid, kitsJugador);
                    Bukkit.getScheduler().runTask((Plugin)plugin, (Runnable)new Runnable() {
                        @Override
                        public void run() {
                            callback.alTerminar(j);
                        }
                    });
                }
                else {
                    Bukkit.getScheduler().runTask((Plugin)plugin, (Runnable)new Runnable() {
                        @Override
                        public void run() {
                            callback.alTerminar(null);
                        }
                    });
                }
            }
        });
    }
    
    public static void getJugadorByName(final String nombre, final PlayerKits plugin, final MySQLJugadorCallback callback) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                final ArrayList<KitJugador> kitsJugador = new ArrayList<KitJugador>();
                String uuid = null;
                try {
                    Throwable t = null;
                    try {
                        final Connection connection = plugin.getConnection();
                        try {
                            final PreparedStatement statement = connection.prepareStatement("SELECT * FROM playerkits_data WHERE player_name=?");
                            statement.setString(1, nombre);
                            final ResultSet resultado = statement.executeQuery();
                            while (resultado.next()) {
                                final int buyed = resultado.getInt("BUYED");
                                boolean buyedBool = false;
                                if (buyed == 1) {
                                    buyedBool = true;
                                }
                                final int oneTime = resultado.getInt("ONE_TIME");
                                boolean oneTimeBool = false;
                                if (oneTime == 1) {
                                    oneTimeBool = true;
                                }
                                final long cooldown = resultado.getLong("COOLDOWN");
                                final String kit = resultado.getString("KIT_NAME");
                                kitsJugador.add(new KitJugador(kit, oneTimeBool, cooldown, buyedBool));
                                uuid = resultado.getString("UUID");
                            }
                        }
                        finally {
                            if (connection != null) {
                                connection.close();
                            }
                        }
                    }
                    finally {
                        if (t == null) {
                            final Throwable exception;
                            t = exception;
                        }
                        else {
                            final Throwable exception;
                            if (t != exception) {
                                t.addSuppressed(exception);
                            }
                        }
                    }
                }
                catch (final SQLException e) {
                    e.printStackTrace();
                }
                if (kitsJugador.size() >= 1) {
                    final JugadorDatos j = new JugadorDatos(nombre, uuid, kitsJugador);
                    Bukkit.getScheduler().runTask((Plugin)plugin, (Runnable)new Runnable() {
                        @Override
                        public void run() {
                            callback.alTerminar(j);
                        }
                    });
                }
                else {
                    Bukkit.getScheduler().runTask((Plugin)plugin, (Runnable)new Runnable() {
                        @Override
                        public void run() {
                            callback.alTerminar(null);
                        }
                    });
                }
            }
        });
    }
    
    public static void reiniciarKitJugador(final PlayerKits plugin, final String name, final String nombreKit) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    Throwable t = null;
                    try {
                        final Connection connection = plugin.getConnection();
                        try {
                            final PreparedStatement insert = connection.prepareStatement("DELETE FROM playerkits_data WHERE (player_name=? AND kit_name=?)");
                            insert.setString(1, name);
                            insert.setString(2, nombreKit);
                            insert.executeUpdate();
                        }
                        finally {
                            if (connection != null) {
                                connection.close();
                            }
                        }
                    }
                    finally {
                        if (t == null) {
                            final Throwable exception;
                            t = exception;
                        }
                        else {
                            final Throwable exception;
                            if (t != exception) {
                                t.addSuppressed(exception);
                            }
                        }
                    }
                }
                catch (final SQLException e) {
                    e.printStackTrace();
                }
            }
        });
    }
    
    public static void crearKitJugador(final PlayerKits plugin, final String name, final String uuid, final KitJugador kitJugador) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (kitJugador == null) {
                    try {
                        Throwable t = null;
                        try {
                            final Connection connection = plugin.getConnection();
                            try {
                                final PreparedStatement insert = connection.prepareStatement("INSERT INTO playerkits_data (UUID,PLAYER_NAME,KIT_NAME,BUYED,ONE_TIME,COOLDOWN) VALUE (?,?,?,?,?,?)");
                                insert.setString(1, uuid);
                                insert.setString(2, name);
                                insert.setString(3, "name");
                                insert.setInt(4, 0);
                                insert.setInt(5, 0);
                                insert.setLong(6, 0L);
                                insert.executeUpdate();
                            }
                            finally {
                                if (connection != null) {
                                    connection.close();
                                }
                            }
                        }
                        finally {
                            if (t == null) {
                                final Throwable exception;
                                t = exception;
                            }
                            else {
                                final Throwable exception;
                                if (t != exception) {
                                    t.addSuppressed(exception);
                                }
                            }
                        }
                    }
                    catch (final SQLException e) {
                        e.printStackTrace();
                    }
                    return;
                }
                int resultado = 0;
                try {
                    Throwable t2 = null;
                    try {
                        final Connection connection2 = plugin.getConnection();
                        try {
                            final PreparedStatement statement = connection2.prepareStatement("UPDATE playerkits_data SET buyed=?, one_time=?, cooldown=?, player_name=? WHERE (uuid=? AND kit_name=?)");
                            statement.setInt(1, kitJugador.isBuyed() ? 1 : 0);
                            statement.setInt(2, kitJugador.isOneTime() ? 1 : 0);
                            statement.setLong(3, kitJugador.getCooldown());
                            statement.setString(4, name);
                            statement.setString(5, uuid);
                            statement.setString(6, kitJugador.getNombre());
                            resultado = statement.executeUpdate();
                        }
                        finally {
                            if (connection2 != null) {
                                connection2.close();
                            }
                        }
                    }
                    finally {
                        if (t2 == null) {
                            final Throwable exception2;
                            t2 = exception2;
                        }
                        else {
                            final Throwable exception2;
                            if (t2 != exception2) {
                                t2.addSuppressed(exception2);
                            }
                        }
                    }
                }
                catch (final SQLException e2) {
                    e2.printStackTrace();
                }
                if (resultado == 0) {
                    try {
                        Throwable t3 = null;
                        try {
                            final Connection connection2 = plugin.getConnection();
                            try {
                                final PreparedStatement insert2 = connection2.prepareStatement("INSERT INTO playerkits_data (UUID,PLAYER_NAME,KIT_NAME,BUYED,ONE_TIME,COOLDOWN) VALUE (?,?,?,?,?,?)");
                                insert2.setString(1, uuid);
                                insert2.setString(2, name);
                                insert2.setString(3, kitJugador.getNombre());
                                insert2.setInt(4, kitJugador.isBuyed() ? 1 : 0);
                                insert2.setInt(5, kitJugador.isOneTime() ? 1 : 0);
                                insert2.setLong(6, kitJugador.getCooldown());
                                insert2.executeUpdate();
                            }
                            finally {
                                if (connection2 != null) {
                                    connection2.close();
                                }
                            }
                        }
                        finally {
                            if (t3 == null) {
                                final Throwable exception3;
                                t3 = exception3;
                            }
                            else {
                                final Throwable exception3;
                                if (t3 != exception3) {
                                    t3.addSuppressed(exception3);
                                }
                            }
                        }
                    }
                    catch (final SQLException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        });
    }
    
    public static void actualizarNombre(final PlayerKits plugin, final String name, final String uuid) {
        Bukkit.getScheduler().runTaskAsynchronously((Plugin)plugin, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    Throwable t = null;
                    try {
                        final Connection connection = plugin.getConnection();
                        try {
                            final PreparedStatement statement = connection.prepareStatement("UPDATE playerkits_data SET player_name=? WHERE (uuid=?)");
                            statement.setString(1, name);
                            statement.setString(2, uuid);
                            statement.executeUpdate();
                        }
                        finally {
                            if (connection != null) {
                                connection.close();
                            }
                        }
                    }
                    finally {
                        if (t == null) {
                            final Throwable exception;
                            t = exception;
                        }
                        else {
                            final Throwable exception;
                            if (t != exception) {
                                t.addSuppressed(exception);
                            }
                        }
                    }
                }
                catch (final SQLException e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
