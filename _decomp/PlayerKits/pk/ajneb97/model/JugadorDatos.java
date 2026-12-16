// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.model;

import java.util.ArrayList;

public class JugadorDatos
{
    private String player;
    private String uuid;
    private ArrayList<KitJugador> kits;
    
    public JugadorDatos(final String player, final String uuid, final ArrayList<KitJugador> kits) {
        this.player = player;
        this.uuid = uuid;
        this.kits = kits;
    }
    
    public String getPlayer() {
        return this.player;
    }
    
    public void setPlayer(final String player) {
        this.player = player;
    }
    
    public String getUuid() {
        return this.uuid;
    }
    
    public void setUuid(final String uuid) {
        this.uuid = uuid;
    }
    
    public ArrayList<KitJugador> getKits() {
        return this.kits;
    }
    
    public void setKits(final ArrayList<KitJugador> kits) {
        this.kits = kits;
    }
}
