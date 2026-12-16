// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementlastcmd.repository.entity;

import lombok.Generated;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CollectionTable;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FetchType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ElementCollection;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.ColumnDefault;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "last_cmd")
@Table(name = "last_cmd")
public class LastCommandEntity
{
    @Id
    @Column(name = "name", nullable = false)
    private String name;
    @ColumnDefault("0")
    @Column(name = "time_added", nullable = false)
    private Long timeAdded;
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "last_cmd_commands")
    private Set<String> commands;
    
    public LastCommandEntity(final String name, final long timeAdded) {
        this(name, timeAdded, new HashSet<String>());
    }
    
    public LastCommandEntity(final String name, final long timeAdded, final Set<String> commands) {
        this.commands = new HashSet<String>();
        this.name = name;
        this.timeAdded = timeAdded;
        this.commands = commands;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public Long getTimeAdded() {
        return this.timeAdded;
    }
    
    @Generated
    public Set<String> getCommands() {
        return this.commands;
    }
    
    @Generated
    public void setName(final String name) {
        this.name = name;
    }
    
    @Generated
    public void setTimeAdded(final Long timeAdded) {
        this.timeAdded = timeAdded;
    }
    
    @Generated
    public void setCommands(final Set<String> commands) {
        this.commands = commands;
    }
    
    @Generated
    public LastCommandEntity() {
        this.commands = new HashSet<String>();
    }
}
