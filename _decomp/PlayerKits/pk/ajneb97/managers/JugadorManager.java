// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.managers;

import org.bukkit.entity.Player;
import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import pk.ajneb97.model.KitJugador;
import pk.ajneb97.mysql.MySQL;
import pk.ajneb97.model.JugadorDatos;
import java.util.ArrayList;
import pk.ajneb97.PlayerKits;

public class JugadorManager
{
    private PlayerKits plugin;
    private ArrayList<JugadorDatos> jugadores;
    
    public JugadorManager(final PlayerKits plugin) {
        this.plugin = plugin;
        this.cargarJugadores();
    }
    
    public void cargarJugadores() {
        this.jugadores = new ArrayList<JugadorDatos>();
        if (MySQL.isEnabled(this.plugin.getConfig())) {
            return;
        }
        final FileConfiguration config = this.plugin.getPlayers();
        if (config.contains("Players")) {
            for (final String key : config.getConfigurationSection("Players").getKeys(false)) {
                final ArrayList<KitJugador> kits = new ArrayList<KitJugador>();
                final String player = config.getString("Players." + key + ".name");
                for (final String kit : config.getConfigurationSection("Players." + key).getKeys(false)) {
                    if (!kit.equals("name")) {
                        boolean isBuyed = false;
                        boolean isOneTime = false;
                        long cooldown = 0L;
                        if (config.contains("Players." + key + "." + kit + ".buyed")) {
                            isBuyed = config.getBoolean("Players." + key + "." + kit + ".buyed");
                        }
                        if (config.contains("Players." + key + "." + kit + ".one_time")) {
                            isOneTime = config.getBoolean("Players." + key + "." + kit + ".one_time");
                        }
                        if (config.contains("Players." + key + "." + kit + ".cooldown")) {
                            cooldown = config.getLong("Players." + key + "." + kit + ".cooldown");
                        }
                        kits.add(new KitJugador(kit, isOneTime, cooldown, isBuyed));
                    }
                }
                final JugadorDatos j = new JugadorDatos(player, key, kits);
                this.jugadores.add(j);
            }
        }
    }
    
    public void guardarJugadores() {
        if (MySQL.isEnabled(this.plugin.getConfig())) {
            return;
        }
        final FileConfiguration players = this.plugin.getPlayers();
        for (final JugadorDatos j : this.jugadores) {
            final String uuid = j.getUuid();
            final String name = j.getPlayer();
            players.set("Players." + uuid + ".name", (Object)name);
            for (final KitJugador kit : j.getKits()) {
                final String nombreKit = kit.getNombre();
                players.set("Players." + uuid + "." + nombreKit + ".cooldown", (Object)kit.getCooldown());
                players.set("Players." + uuid + "." + nombreKit + ".buyed", (Object)kit.isBuyed());
                players.set("Players." + uuid + "." + nombreKit + ".one_time", (Object)kit.isOneTime());
            }
        }
        this.plugin.savePlayers();
    }
    
    public void agregarJugadorDatos(final JugadorDatos jugador) {
        this.jugadores.add(jugador);
    }
    
    public void removerJugadorDatos(final String jugador) {
        for (int i = 0; i < this.jugadores.size(); ++i) {
            if (this.jugadores.get(i).getPlayer().equals(jugador)) {
                this.jugadores.remove(i);
            }
        }
    }
    
    public JugadorDatos getJugadorPorUUID(final String uuid) {
        for (final JugadorDatos j : this.jugadores) {
            if (j.getUuid().equals(uuid)) {
                return j;
            }
        }
        return null;
    }
    
    public JugadorDatos getJugadorPorNombre(final String nombre) {
        for (final JugadorDatos j : this.jugadores) {
            if (j.getPlayer().equals(nombre)) {
                return j;
            }
        }
        return null;
    }
    
    public ArrayList<JugadorDatos> getJugadores() {
        return this.jugadores;
    }
    
    public boolean isBuyed(final Player jugador, final String kit) {
        final JugadorDatos j = this.getJugadorPorUUID(jugador.getUniqueId().toString());
        if (j == null) {
            return false;
        }
        for (final KitJugador k : j.getKits()) {
            if (k.getNombre().equals(kit) && k.isBuyed()) {
                return true;
            }
        }
        return false;
    }
    
    public boolean isOneTime(final Player jugador, final String kit) {
        final JugadorDatos j = this.getJugadorPorUUID(jugador.getUniqueId().toString());
        if (j == null) {
            return false;
        }
        for (final KitJugador k : j.getKits()) {
            if (k.getNombre().equals(kit) && k.isOneTime()) {
                return true;
            }
        }
        return false;
    }
    
    public long getCooldown(final Player jugador, final String kit) {
        final JugadorDatos j = this.getJugadorPorUUID(jugador.getUniqueId().toString());
        if (j == null) {
            return 0L;
        }
        for (final KitJugador k : j.getKits()) {
            if (k.getNombre().equals(kit)) {
                return k.getCooldown();
            }
        }
        return 0L;
    }
    
    public void setBuyed(final Player jugador, final String kit) {
        JugadorDatos j = this.getJugadorPorUUID(jugador.getUniqueId().toString());
        if (j == null) {
            j = new JugadorDatos(jugador.getName(), jugador.getUniqueId().toString(), new ArrayList<KitJugador>());
            this.agregarJugadorDatos(j);
        }
        boolean listo = false;
        for (final KitJugador k : j.getKits()) {
            if (k.getNombre().equals(kit)) {
                k.setBuyed(true);
                listo = true;
                if (MySQL.isEnabled(this.plugin.getConfig())) {
                    MySQL.crearKitJugador(this.plugin, jugador.getName(), j.getUuid(), k);
                    break;
                }
                break;
            }
        }
        if (!listo) {
            final KitJugador kitNuevo = new KitJugador(kit, false, 0L, true);
            j.getKits().add(kitNuevo);
            if (MySQL.isEnabled(this.plugin.getConfig())) {
                MySQL.crearKitJugador(this.plugin, jugador.getName(), j.getUuid(), kitNuevo);
            }
        }
    }
    
    public void setOneTime(final Player jugador, final String kit) {
        JugadorDatos j = this.getJugadorPorUUID(jugador.getUniqueId().toString());
        if (j == null) {
            j = new JugadorDatos(jugador.getName(), jugador.getUniqueId().toString(), new ArrayList<KitJugador>());
            this.agregarJugadorDatos(j);
        }
        boolean listo = false;
        for (final KitJugador k : j.getKits()) {
            if (k.getNombre().equals(kit)) {
                k.setOneTime(true);
                listo = true;
                if (MySQL.isEnabled(this.plugin.getConfig())) {
                    MySQL.crearKitJugador(this.plugin, jugador.getName(), j.getUuid(), k);
                    break;
                }
                break;
            }
        }
        if (!listo) {
            final KitJugador kitNuevo = new KitJugador(kit, true, 0L, false);
            j.getKits().add(kitNuevo);
            if (MySQL.isEnabled(this.plugin.getConfig())) {
                MySQL.crearKitJugador(this.plugin, jugador.getName(), j.getUuid(), kitNuevo);
            }
        }
    }
    
    public void setCooldown(final Player jugador, final String kit, final long millis) {
        JugadorDatos j = this.getJugadorPorUUID(jugador.getUniqueId().toString());
        if (j == null) {
            j = new JugadorDatos(jugador.getName(), jugador.getUniqueId().toString(), new ArrayList<KitJugador>());
            this.agregarJugadorDatos(j);
        }
        boolean listo = false;
        for (final KitJugador k : j.getKits()) {
            if (k.getNombre().equals(kit)) {
                k.setCooldown(millis);
                listo = true;
                if (MySQL.isEnabled(this.plugin.getConfig())) {
                    MySQL.crearKitJugador(this.plugin, jugador.getName(), j.getUuid(), k);
                    break;
                }
                break;
            }
        }
        if (!listo) {
            final KitJugador kitNuevo = new KitJugador(kit, false, millis, false);
            j.getKits().add(kitNuevo);
            if (MySQL.isEnabled(this.plugin.getConfig())) {
                MySQL.crearKitJugador(this.plugin, jugador.getName(), j.getUuid(), kitNuevo);
            }
        }
    }
    
    public boolean reiniciarKit(final String jugador, final String kit) {
        final JugadorDatos j = this.getJugadorPorNombre(jugador);
        if (j == null) {
            return false;
        }
        final ArrayList<KitJugador> kits = j.getKits();
        for (int i = 0; i < kits.size(); ++i) {
            if (kits.get(i).getNombre().equals(kit)) {
                kits.remove(i);
                if (MySQL.isEnabled(this.plugin.getConfig())) {
                    MySQL.reiniciarKitJugador(this.plugin, jugador, kit);
                }
                return true;
            }
        }
        return false;
    }
}
