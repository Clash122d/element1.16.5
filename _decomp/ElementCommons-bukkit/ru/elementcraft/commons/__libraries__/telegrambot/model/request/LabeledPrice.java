// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.io.Serializable;

public class LabeledPrice implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String label;
    private Integer amount;
    
    public LabeledPrice(final String label, final Integer amount) {
        this.label = label;
        this.amount = amount;
    }
}
