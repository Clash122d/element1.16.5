// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Arrays;
import java.io.Serializable;

public class Poll implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String id;
    private String question;
    private MessageEntity[] question_entities;
    private PollOption[] options;
    private Integer total_voter_count;
    private Boolean is_closed;
    private Boolean is_anonymous;
    private Type type;
    private Boolean allows_multiple_answers;
    private Integer correct_option_id;
    private String explanation;
    private MessageEntity[] explanation_entities;
    private Integer open_period;
    private Integer close_date;
    
    public String id() {
        return this.id;
    }
    
    public String question() {
        return this.question;
    }
    
    public MessageEntity[] questionEntities() {
        return this.question_entities;
    }
    
    public PollOption[] options() {
        return this.options;
    }
    
    public Integer totalVoterCount() {
        return this.total_voter_count;
    }
    
    public Boolean isClosed() {
        return this.is_closed;
    }
    
    public Boolean isAnonymous() {
        return this.is_anonymous;
    }
    
    public Type type() {
        return this.type;
    }
    
    public Boolean allowsMultipleAnswers() {
        return this.allows_multiple_answers;
    }
    
    public Integer correctOptionId() {
        return this.correct_option_id;
    }
    
    public String explanation() {
        return this.explanation;
    }
    
    public MessageEntity[] explanationEntities() {
        return this.explanation_entities;
    }
    
    public Integer openPeriod() {
        return this.open_period;
    }
    
    public Integer closeDate() {
        return this.close_date;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Poll poll = (Poll)o;
        Label_0062: {
            if (this.id != null) {
                if (this.id.equals(poll.id)) {
                    break Label_0062;
                }
            }
            else if (poll.id == null) {
                break Label_0062;
            }
            return false;
        }
        Label_0095: {
            if (this.question != null) {
                if (this.question.equals(poll.question)) {
                    break Label_0095;
                }
            }
            else if (poll.question == null) {
                break Label_0095;
            }
            return false;
        }
        if (!Arrays.equals(this.question_entities, poll.question_entities)) {
            return false;
        }
        if (!Arrays.equals(this.options, poll.options)) {
            return false;
        }
        Label_0160: {
            if (this.total_voter_count != null) {
                if (this.total_voter_count.equals(poll.total_voter_count)) {
                    break Label_0160;
                }
            }
            else if (poll.total_voter_count == null) {
                break Label_0160;
            }
            return false;
        }
        Label_0193: {
            if (this.is_closed != null) {
                if (this.is_closed.equals(poll.is_closed)) {
                    break Label_0193;
                }
            }
            else if (poll.is_closed == null) {
                break Label_0193;
            }
            return false;
        }
        Label_0226: {
            if (this.is_anonymous != null) {
                if (this.is_anonymous.equals(poll.is_anonymous)) {
                    break Label_0226;
                }
            }
            else if (poll.is_anonymous == null) {
                break Label_0226;
            }
            return false;
        }
        if (this.type != poll.type) {
            return false;
        }
        Label_0272: {
            if (this.allows_multiple_answers != null) {
                if (this.allows_multiple_answers.equals(poll.allows_multiple_answers)) {
                    break Label_0272;
                }
            }
            else if (poll.allows_multiple_answers == null) {
                break Label_0272;
            }
            return false;
        }
        Label_0305: {
            if (this.correct_option_id != null) {
                if (this.correct_option_id.equals(poll.correct_option_id)) {
                    break Label_0305;
                }
            }
            else if (poll.correct_option_id == null) {
                break Label_0305;
            }
            return false;
        }
        Label_0338: {
            if (this.explanation != null) {
                if (this.explanation.equals(poll.explanation)) {
                    break Label_0338;
                }
            }
            else if (poll.explanation == null) {
                break Label_0338;
            }
            return false;
        }
        if (!Arrays.equals(this.explanation_entities, poll.explanation_entities)) {
            return false;
        }
        if (this.open_period != null) {
            if (this.open_period.equals(poll.open_period)) {
                return (this.close_date != null) ? this.close_date.equals(poll.close_date) : (poll.close_date == null);
            }
        }
        else if (poll.open_period == null) {
            return (this.close_date != null) ? this.close_date.equals(poll.close_date) : (poll.close_date == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return (this.id != null) ? this.id.hashCode() : 0;
    }
    
    @Override
    public String toString() {
        return "Poll{id='" + this.id + '\'' + ", question='" + this.question + '\'' + ", options=" + Arrays.toString(this.options) + ", question_entities=" + Arrays.toString(this.question_entities) + ", total_voter_count=" + this.total_voter_count + ", is_closed=" + this.is_closed + ", is_anonymous=" + this.is_anonymous + ", type=" + this.type + ", allows_multiple_answers=" + this.allows_multiple_answers + ", correct_option_id=" + this.correct_option_id + ", explanation='" + this.explanation + '\'' + ", explanation_entities=" + Arrays.toString(this.explanation_entities) + ", open_period=" + this.open_period + ", close_date=" + this.close_date + '}';
    }
    
    public enum Type
    {
        quiz, 
        regular;
    }
}
