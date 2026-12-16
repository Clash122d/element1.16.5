// 
// Decompiled by Procyon v0.6.0
// 

package ru.abstractcoder.abstractcooldown.cooldown;

class CooldownImpl implements Cooldown
{
    private final long time;
    
    CooldownImpl(final long time) {
        this.time = time;
    }
    
    @Override
    public boolean isExpire() {
        return this.time < System.currentTimeMillis();
    }
    
    @Override
    public long getTimeLeft() {
        if (this.isExpire()) {
            return -1L;
        }
        return this.time - System.currentTimeMillis();
    }
}
