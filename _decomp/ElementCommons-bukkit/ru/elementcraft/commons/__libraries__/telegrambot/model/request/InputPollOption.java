// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model.request;

import java.util.Arrays;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.MessageEntity;
import java.io.Serializable;

public class InputPollOption implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String text;
    private String text_parse_mode;
    private MessageEntity[] text_entities;
    
    public InputPollOption(final String text) {
        this.text = text;
    }
    
    public InputPollOption textParseMode(final String textParseMode) {
        this.text_parse_mode = textParseMode;
        return this;
    }
    
    public InputPollOption textEntities(final MessageEntity... entities) {
        this.text_entities = entities;
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof InputPollOption)) {
            return false;
        }
        final InputPollOption that = (InputPollOption)o;
        return Objects.equals(this.text, that.text) && Objects.equals(this.text_parse_mode, that.text_parse_mode) && Arrays.equals(this.text_entities, that.text_entities);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.text, this.text_parse_mode, this.text_entities);
    }
    
    @Override
    public String toString() {
        return "InputPollOption{text='" + this.text + '\'' + ", text_parse_mode='" + this.text_parse_mode + '\'' + ", text_entities=" + Arrays.toString(this.text_entities) + '}';
    }
}
