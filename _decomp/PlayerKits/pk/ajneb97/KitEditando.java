// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97;

import org.bukkit.entity.Player;

public class KitEditando
{
    private Player jugador;
    private String kit;
    private String paso;
    private String tipoDisplay;
    
    public KitEditando(final Player jugador, final String kit, final String tipoDisplay) {
        this.jugador = jugador;
        this.kit = kit;
        this.tipoDisplay = tipoDisplay;
        this.paso = "";
    }
    
    public Player getJugador() {
        return this.jugador;
    }
    
    public void setJugador(final Player jugador) {
        this.jugador = jugador;
    }
    
    public String getKit() {
        return this.kit;
    }
    
    public void setKit(final String kit) {
        this.kit = kit;
    }
    
    public void setPaso(final String paso) {
        this.paso = paso;
    }
    
    public String getPaso() {
        return this.paso;
    }
    
    public String getTipoDisplay() {
        return this.tipoDisplay;
    }
    
    public void setTipoDisplay(final String tipoDisplay) {
        this.tipoDisplay = tipoDisplay;
    }
}
