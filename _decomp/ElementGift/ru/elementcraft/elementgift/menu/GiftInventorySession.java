// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementgift.menu;

import lombok.Generated;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;

public class GiftInventorySession extends InventorySessionImpl
{
    private final String menu;
    private final int elements;
    private final int items;
    private boolean given;
    
    @Generated
    public String getMenu() {
        return this.menu;
    }
    
    @Generated
    public int getElements() {
        return this.elements;
    }
    
    @Generated
    public int getItems() {
        return this.items;
    }
    
    @Generated
    public boolean isGiven() {
        return this.given;
    }
    
    @Generated
    public void setGiven(final boolean given) {
        this.given = given;
    }
    
    @Generated
    public String toString() {
        return "GiftInventorySession(menu=" + this.getMenu() + ", elements=" + this.getElements() + ", items=" + this.getItems() + ", given=" + this.isGiven();
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof GiftInventorySession)) {
            return false;
        }
        final GiftInventorySession other = (GiftInventorySession)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getElements() != other.getElements()) {
            return false;
        }
        if (this.getItems() != other.getItems()) {
            return false;
        }
        if (this.isGiven() != other.isGiven()) {
            return false;
        }
        final Object this$menu = this.getMenu();
        final Object other$menu = other.getMenu();
        if (this$menu == null) {
            if (other$menu == null) {
                return true;
            }
        }
        else if (this$menu.equals(other$menu)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof GiftInventorySession;
    }
    
    @Generated
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getElements();
        result = result * 59 + this.getItems();
        result = result * 59 + (this.isGiven() ? 79 : 97);
        final Object $menu = this.getMenu();
        result = result * 59 + (($menu == null) ? 43 : $menu.hashCode());
        return result;
    }
    
    @Generated
    public GiftInventorySession(final String menu, final int elements, final int items) {
        this.given = false;
        this.menu = menu;
        this.elements = elements;
        this.items = items;
    }
}
