// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97;

import pk.ajneb97.managers.InventarioManager;
import org.bukkit.entity.Player;

public class InventarioJugador
{
    private Player jugador;
    private int pagina;
    private InventarioManager inventarioManager;
    private String tipoInventario;
    
    public InventarioJugador(final Player jugador, final int pagina, final InventarioManager inventarioManager, final String tipoInventario) {
        this.jugador = jugador;
        this.pagina = pagina;
        this.inventarioManager = inventarioManager;
        this.tipoInventario = tipoInventario;
    }
    
    public String getTipoInventario() {
        return this.tipoInventario;
    }
    
    public void setTipoInventario(final String tipoInventario) {
        this.tipoInventario = tipoInventario;
    }
    
    public Player getJugador() {
        return this.jugador;
    }
    
    public void setJugador(final Player jugador) {
        this.jugador = jugador;
    }
    
    public int getPagina() {
        return this.pagina;
    }
    
    public void setPagina(final int pagina) {
        this.pagina = pagina;
    }
    
    public InventarioManager getInventarioManager() {
        return this.inventarioManager;
    }
    
    public void setInventarioManager(final InventarioManager inventarioManager) {
        this.inventarioManager = inventarioManager;
    }
}
