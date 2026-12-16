// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.objects;

import java.util.ArrayList;

public class PlayerWorldProperties extends WorldProperties
{
    private final CashTransferProperties cashTransferProperties;
    
    public PlayerWorldProperties(final ArrayList<String> worlds, final MoneyProperties moneyProperties, final CCommandProperties cCommandProperties, final CItemProperties cItemProperties, final CashTransferProperties cashTransferProperties, final CExpProperties cExpProperties) {
        super(worlds, moneyProperties, cCommandProperties, cItemProperties, cExpProperties);
        this.cashTransferProperties = cashTransferProperties;
    }
    
    public CashTransferProperties getCashTransferProperties() {
        return this.cashTransferProperties;
    }
}
