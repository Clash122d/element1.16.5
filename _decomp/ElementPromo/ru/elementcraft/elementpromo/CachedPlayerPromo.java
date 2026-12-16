// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpromo;

import lombok.Generated;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.elementpromo.repository.entity.PromoEntity;
import java.util.List;
import java.util.concurrent.ConcurrentMap;
import java.util.UUID;

public class CachedPlayerPromo
{
    private final UUID uuid;
    private ConcurrentMap<String, Promo> promos;
    
    public void recreatePromos(final List<PromoEntity> promoEntityList) {
        final ConcurrentMap<String, Promo> promos = new ConcurrentHashMap<String, Promo>();
        for (final PromoEntity promo : promoEntityList) {
            promos.put(promo.getName(), new Promo(promo.getName(), promo.getUntil()));
        }
        this.promos = promos;
    }
    
    public void addPromo(final Promo promo) {
        this.promos.put(promo.name(), promo);
    }
    
    public Promo getPromo(final String name) {
        if (this.promos == null) {
            return new Promo("", System.currentTimeMillis());
        }
        return this.promos.get(name);
    }
    
    public Collection<Promo> getAllPromos() {
        if (this.promos == null) {
            return List.of(new Promo("", System.currentTimeMillis()));
        }
        return this.promos.values();
    }
    
    @Generated
    public CachedPlayerPromo(final UUID uuid) {
        this.promos = null;
        this.uuid = uuid;
    }
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public ConcurrentMap<String, Promo> getPromos() {
        return this.promos;
    }
    
    @Generated
    public void setPromos(final ConcurrentMap<String, Promo> promos) {
        this.promos = promos;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CachedPlayerPromo)) {
            return false;
        }
        final CachedPlayerPromo other = (CachedPlayerPromo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$uuid = this.getUuid();
        final Object other$uuid = other.getUuid();
        Label_0065: {
            if (this$uuid == null) {
                if (other$uuid == null) {
                    break Label_0065;
                }
            }
            else if (this$uuid.equals(other$uuid)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$promos = this.getPromos();
        final Object other$promos = other.getPromos();
        if (this$promos == null) {
            if (other$promos == null) {
                return true;
            }
        }
        else if (this$promos.equals(other$promos)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof CachedPlayerPromo;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $uuid = this.getUuid();
        result = result * 59 + (($uuid == null) ? 43 : $uuid.hashCode());
        final Object $promos = this.getPromos();
        result = result * 59 + (($promos == null) ? 43 : $promos.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "CachedPlayerPromo(uuid=" + String.valueOf(this.getUuid()) + ", promos=" + String.valueOf(this.getPromos());
    }
}
