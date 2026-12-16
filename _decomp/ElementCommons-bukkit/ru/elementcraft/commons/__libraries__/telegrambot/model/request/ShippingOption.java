// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class ShippingOption implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String id;
    private String title;
    private LabeledPrice[] prices;
    
    public ShippingOption(final String id, final String title, final LabeledPrice... prices) {
        this.id = id;
        this.title = title;
        this.prices = prices;
    }
}
