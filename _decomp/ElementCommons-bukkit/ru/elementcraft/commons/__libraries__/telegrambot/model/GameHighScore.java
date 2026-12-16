// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.io.Serializable;

public class GameHighScore implements Serializable
{
    private static final long serialVersionUID = 0L;
    private Integer position;
    private User user;
    private Integer score;
    
    public Integer position() {
        return this.position;
    }
    
    public User user() {
        return this.user;
    }
    
    public Integer score() {
        return this.score;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final GameHighScore that = (GameHighScore)o;
        Label_0062: {
            if (this.position != null) {
                if (this.position.equals(that.position)) {
                    break Label_0062;
                }
            }
            else if (that.position == null) {
                break Label_0062;
            }
            return false;
        }
        if (this.user != null) {
            if (this.user.equals(that.user)) {
                return (this.score != null) ? this.score.equals(that.score) : (that.score == null);
            }
        }
        else if (that.user == null) {
            return (this.score != null) ? this.score.equals(that.score) : (that.score == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.position != null) ? this.position.hashCode() : 0;
        result = 31 * result + ((this.user != null) ? this.user.hashCode() : 0);
        result = 31 * result + ((this.score != null) ? this.score.hashCode() : 0);
        return result;
    }
    
    @Override
    public String toString() {
        return "GameHighScore{position=" + this.position + ", user=" + this.user + ", score=" + this.score + '}';
    }
}
