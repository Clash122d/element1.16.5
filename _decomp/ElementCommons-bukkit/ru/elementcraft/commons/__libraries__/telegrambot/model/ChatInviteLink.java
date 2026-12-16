// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.model;

import java.util.Objects;
import java.io.Serializable;

public class ChatInviteLink implements Serializable
{
    private static final long serialVersionUID = 0L;
    private String invite_link;
    private User creator;
    private Boolean creates_join_request;
    private Boolean is_primary;
    private Boolean is_revoked;
    private String name;
    private Integer expire_date;
    private Integer member_limit;
    private Integer pending_join_request_count;
    
    public String inviteLink() {
        return this.invite_link;
    }
    
    public User creator() {
        return this.creator;
    }
    
    public Boolean createsJoinRequest() {
        return this.creates_join_request;
    }
    
    public Boolean isPrimary() {
        return this.is_primary;
    }
    
    public Boolean isRevoked() {
        return this.is_revoked;
    }
    
    public String name() {
        return this.name;
    }
    
    public Integer expireDate() {
        return this.expire_date;
    }
    
    public Integer memberLimit() {
        return this.member_limit;
    }
    
    public Integer pendingJoinRequestCount() {
        return this.pending_join_request_count;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ChatInviteLink that = (ChatInviteLink)o;
        return Objects.equals(this.invite_link, that.invite_link) && Objects.equals(this.creator, that.creator) && Objects.equals(this.creates_join_request, that.creates_join_request) && Objects.equals(this.is_primary, that.is_primary) && Objects.equals(this.is_revoked, that.is_revoked) && Objects.equals(this.name, that.name) && Objects.equals(this.expire_date, that.expire_date) && Objects.equals(this.member_limit, that.member_limit) && Objects.equals(this.pending_join_request_count, that.pending_join_request_count);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.invite_link, this.creator, this.creates_join_request, this.is_primary, this.is_revoked, this.name, this.expire_date, this.member_limit, this.pending_join_request_count);
    }
    
    @Override
    public String toString() {
        return "ChatInviteLink{invite_link='" + this.invite_link + '\'' + ", creator=" + this.creator + ", creates_join_request=" + this.creates_join_request + ", is_primary=" + this.is_primary + ", is_revoked=" + this.is_revoked + ", name=" + this.name + ", expire_date=" + this.expire_date + ", member_limit=" + this.member_limit + ", pending_join_request_count=" + this.pending_join_request_count + '}';
    }
}
