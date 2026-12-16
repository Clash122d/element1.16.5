// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.io.Serializable;

public class Game implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String title;
    private String description;
    private PhotoSize[] photo;
    private String text;
    private MessageEntity[] text_entities;
    private Animation animation;
    
    public String title() {
        return this.title;
    }
    
    public String description() {
        return this.description;
    }
    
    public PhotoSize[] photo() {
        return this.photo;
    }
    
    public String text() {
        return this.text;
    }
    
    public MessageEntity[] textEntities() {
        return this.text_entities;
    }
    
    public Animation animation() {
        return this.animation;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Game game = (Game)o;
        Label_0062: {
            if (this.title != null) {
                if (this.title.equals(game.title)) {
                    break Label_0062;
                }
            }
            else if (game.title == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.description != null) {
                if (this.description.equals(game.description)) {
                    break Label_0095;
                }
            }
            else if (game.description == null) {
                break Label_0095;
            }
            return false;
        }
        if (!Arrays.equals(this.photo, game.photo)) {
            return false;
        }
        if (this.text != null) {
            if (this.text.equals(game.text)) {
                return Arrays.equals(this.text_entities, game.text_entities) && ((this.animation != null) ? this.animation.equals(game.animation) : (game.animation == null));
            }
        }
        else if (game.text == null) {
            return Arrays.equals(this.text_entities, game.text_entities) && ((this.animation != null) ? this.animation.equals(game.animation) : (game.animation == null));
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.title != null) ? this.title.hashCode() : 0;
        result = 31 * result + ((this.description != null) ? this.description.hashCode() : 0);
        result = 31 * result + Arrays.hashCode(this.photo);
        result = 31 * result + ((this.text != null) ? this.text.hashCode() : 0);
        result = 31 * result + Arrays.hashCode(this.text_entities);
        result = 31 * result + ((this.animation != null) ? this.animation.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "Game{title='" + this.title + '\'' + ", description='" + this.description + '\'' + ", photo=" + Arrays.toString(this.photo) + ", text='" + this.text + '\'' + ", text_entities=" + Arrays.toString(this.text_entities) + ", animation=" + this.animation + '}';
    }
}
