// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ForumTopic;

public class CreateForumTopicResponse extends BaseResponse
{
    private ForumTopic result;
    
    public ForumTopic forumTopic() {
        return this.result;
    }
    
    CreateForumTopicResponse() {
    }
    
    @Override
    public String toString() {
        return "CreateForumTopicResponse{result=" + this.result + '}';
    }
}
