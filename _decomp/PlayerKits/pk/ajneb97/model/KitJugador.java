// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.model;

public class KitJugador
{
    private boolean oneTime;
    private long cooldown;
    private boolean buyed;
    private String nombre;
    
    public KitJugador(final String nombre, final boolean oneTime, final long cooldown, final boolean buyed) {
        this.nombre = nombre;
        this.oneTime = oneTime;
        this.cooldown = cooldown;
        this.buyed = buyed;
    }
    
    public String getNombre() {
        return this.nombre;
    }
    
    public void setNombre(final String nombre) {
        this.nombre = nombre;
    }
    
    public boolean isOneTime() {
        return this.oneTime;
    }
    
    public void setOneTime(final boolean oneTime) {
        this.oneTime = oneTime;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final long cooldown) {
        this.cooldown = cooldown;
    }
    
    public boolean isBuyed() {
        return this.buyed;
    }
    
    public void setBuyed(final boolean buyed) {
        this.buyed = buyed;
    }
}
