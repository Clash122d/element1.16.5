// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.reaction;

public class ReactionTypePaid extends ReactionType
{
    public static final String PAID_TYPE = "paid";
    
    public ReactionTypePaid() {
        super("paid");
    }
    
    @Override
    public String toString() {
        return "ReactionTypePaid{type='" + this.type() + '\'' + '}';
    }
}
