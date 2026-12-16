// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Effects;

import org.bukkit.util.Vector;
import net.Zrips.CMILib.Items.CMIMaterial;
import org.bukkit.Color;

public class CMIEffect
{
    private CMIEffectManager.CMIParticle particle;
    private Color color;
    private CMIMaterial material;
    private Vector offset;
    private int size;
    private int amount;
    private float speed;
    
    public CMIEffect(final CMIEffectManager.CMIParticle particle) {
        this.color = Color.fromBGR(0, 0, 200);
        this.material = null;
        this.offset = new Vector();
        this.size = 1;
        this.amount = 1;
        this.speed = 0.0f;
        this.particle = particle;
    }
    
    public CMIEffectManager.CMIParticle getParticle() {
        if (this.particle == null) {
            this.particle = CMIEffectManager.CMIParticle.COLOURED_DUST;
        }
        return this.particle;
    }
    
    public void setParticle(final CMIEffectManager.CMIParticle particle) {
        this.particle = particle;
    }
    
    public Color getColor() {
        return this.color;
    }
    
    public void setColor(final Color color) {
        this.color = color;
    }
    
    public Vector getOffset() {
        return this.offset;
    }
    
    public void setOffset(final Vector offset) {
        this.offset = offset;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    public float getSpeed() {
        return this.speed;
    }
    
    public void setSpeed(final float speed) {
        this.speed = speed;
    }
    
    public int getSize() {
        return this.size;
    }
    
    public void setSize(final int size) {
        this.size = size;
    }
    
    public CMIMaterial getMaterial() {
        return this.material;
    }
    
    public void setMaterial(final CMIMaterial material) {
        this.material = material;
    }
}
