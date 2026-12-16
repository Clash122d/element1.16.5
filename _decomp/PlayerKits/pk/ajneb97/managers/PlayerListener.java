// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.managers;

import java.util.Iterator;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.event.EventHandler;
import java.util.ArrayList;
import pk.ajneb97.model.KitJugador;
import pk.ajneb97.model.JugadorDatos;
import org.bukkit.entity.Player;
import pk.ajneb97.mysql.MySQLJugadorCallback;
import pk.ajneb97.mysql.MySQL;
import org.bukkit.event.player.PlayerJoinEvent;
import pk.ajneb97.PlayerKits;
import org.bukkit.event.Listener;

public class PlayerListener implements Listener
{
    private PlayerKits plugin;
    
    public PlayerListener(final PlayerKits plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void alEntrar(final PlayerJoinEvent event) {
        final Player jugador = event.getPlayer();
        final JugadorManager jManager = this.plugin.getJugadorManager();
        if (MySQL.isEnabled(this.plugin.getConfig())) {
            MySQL.actualizarNombre(this.plugin, jugador.getName(), jugador.getUniqueId().toString());
            MySQL.getJugadorByUUID(jugador.getUniqueId().toString(), this.plugin, new MySQLJugadorCallback() {
                @Override
                public void alTerminar(final JugadorDatos j) {
                    jManager.removerJugadorDatos(jugador.getName());
                    if (j != null) {
                        jManager.agregarJugadorDatos(j);
                    }
                    else {
                        MySQL.crearKitJugador(PlayerListener.this.plugin, jugador.getName(), jugador.getUniqueId().toString(), null);
                        jManager.agregarJugadorDatos(new JugadorDatos(jugador.getName(), jugador.getUniqueId().toString(), new ArrayList<KitJugador>()));
                        PlayerListener.this.darKitInicial(jugador);
                    }
                }
            });
        }
        else {
            JugadorDatos j = jManager.getJugadorPorUUID(jugador.getUniqueId().toString());
            if (j == null) {
                j = new JugadorDatos(jugador.getName(), jugador.getUniqueId().toString(), new ArrayList<KitJugador>());
                jManager.agregarJugadorDatos(j);
                this.darKitInicial(jugador);
            }
            else {
                j.setPlayer(jugador.getName());
            }
        }
    }
    
    public void darKitInicial(final Player jugador) {
        final FileConfiguration kitConfig = this.plugin.getKits();
        if (kitConfig.contains("Kits")) {
            for (final String key : kitConfig.getConfigurationSection("Kits").getKeys(false)) {
                if (kitConfig.contains("Kits." + key + ".first_join") && kitConfig.getString("Kits." + key + ".first_join").equals("true")) {
                    KitManager.claimKit(jugador, key, this.plugin, false, false, false);
                }
            }
        }
    }
}
