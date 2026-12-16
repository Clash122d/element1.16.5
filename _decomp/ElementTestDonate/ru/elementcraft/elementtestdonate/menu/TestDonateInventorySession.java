// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.menu;

import lombok.Generated;
import ru.elementcraft.elementtestdonate.ButtonClickType;
import ru.boomearo.menuinv.api.session.InventorySessionImpl;

public class TestDonateInventorySession extends InventorySessionImpl
{
    private ButtonClickType buttonClickType;
    
    @Generated
    public ButtonClickType getButtonClickType() {
        return this.buttonClickType;
    }
    
    @Generated
    public void setButtonClickType(final ButtonClickType buttonClickType) {
        this.buttonClickType = buttonClickType;
    }
    
    @Generated
    public String toString() {
        return "TestDonateInventorySession(buttonClickType=" + String.valueOf(this.getButtonClickType());
    }
    
    @Generated
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TestDonateInventorySession)) {
            return false;
        }
        final TestDonateInventorySession other = (TestDonateInventorySession)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$buttonClickType = this.getButtonClickType();
        final Object other$buttonClickType = other.getButtonClickType();
        if (this$buttonClickType == null) {
            if (other$buttonClickType == null) {
                return true;
            }
        }
        else if (this$buttonClickType.equals(other$buttonClickType)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof TestDonateInventorySession;
    }
    
    @Generated
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $buttonClickType = this.getButtonClickType();
        result = result * 59 + (($buttonClickType == null) ? 43 : $buttonClickType.hashCode());
        return result;
    }
    
    @Generated
    public TestDonateInventorySession() {
        this.buttonClickType = ButtonClickType.FIRST;
    }
}
