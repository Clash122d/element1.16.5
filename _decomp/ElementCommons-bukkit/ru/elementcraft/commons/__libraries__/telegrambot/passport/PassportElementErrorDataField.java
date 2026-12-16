// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.passport;

public class PassportElementErrorDataField extends PassportElementError
{
    private static final long serialVersionUID = 0L;
    private final String field_name;
    private final String data_hash;
    
    public PassportElementErrorDataField(final String type, final String fieldName, final String dataHash, final String message) {
        super("data", type, message);
        this.field_name = fieldName;
        this.data_hash = dataHash;
    }
}
