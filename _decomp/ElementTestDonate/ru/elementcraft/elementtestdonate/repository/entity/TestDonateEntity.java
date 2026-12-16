// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementtestdonate.repository.entity;

import lombok.Generated;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Column;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Id;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Table;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Entity;

@Entity(name = "element_test_donate_players")
@Table(name = "element_test_donate_players")
public class TestDonateEntity
{
    @Id
    @Column(name = "uuid", nullable = false)
    private UUID uuid;
    @Column(name = "address", nullable = false)
    private String address;
    @Column(name = "button_type", nullable = false)
    private String buttonType;
    @Column(name = "last_group_name")
    private String lastGroupName;
    @Column(name = "group_name", nullable = false)
    private String groupName;
    @Column(name = "test_started")
    private Long testStartedTime;
    @Column(name = "until_time")
    private Long untilTime;
    @Column(name = "test_finish_time")
    private Long testFinishTime;
    @Column(name = "last_call_action_time")
    private Long lastCallActionTime;
    @Column(name = "call_action_count", nullable = false)
    private Integer callActionCount;
    @Column(name = "bought_time")
    private Long boughtTime;
    @Column(name = "bought_group")
    private String boughtGroup;
    
    @Generated
    public UUID getUuid() {
        return this.uuid;
    }
    
    @Generated
    public String getAddress() {
        return this.address;
    }
    
    @Generated
    public String getButtonType() {
        return this.buttonType;
    }
    
    @Generated
    public String getLastGroupName() {
        return this.lastGroupName;
    }
    
    @Generated
    public String getGroupName() {
        return this.groupName;
    }
    
    @Generated
    public Long getTestStartedTime() {
        return this.testStartedTime;
    }
    
    @Generated
    public Long getUntilTime() {
        return this.untilTime;
    }
    
    @Generated
    public Long getTestFinishTime() {
        return this.testFinishTime;
    }
    
    @Generated
    public Long getLastCallActionTime() {
        return this.lastCallActionTime;
    }
    
    @Generated
    public Integer getCallActionCount() {
        return this.callActionCount;
    }
    
    @Generated
    public Long getBoughtTime() {
        return this.boughtTime;
    }
    
    @Generated
    public String getBoughtGroup() {
        return this.boughtGroup;
    }
    
    @Generated
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    @Generated
    public void setAddress(final String address) {
        this.address = address;
    }
    
    @Generated
    public void setButtonType(final String buttonType) {
        this.buttonType = buttonType;
    }
    
    @Generated
    public void setLastGroupName(final String lastGroupName) {
        this.lastGroupName = lastGroupName;
    }
    
    @Generated
    public void setGroupName(final String groupName) {
        this.groupName = groupName;
    }
    
    @Generated
    public void setTestStartedTime(final Long testStartedTime) {
        this.testStartedTime = testStartedTime;
    }
    
    @Generated
    public void setUntilTime(final Long untilTime) {
        this.untilTime = untilTime;
    }
    
    @Generated
    public void setTestFinishTime(final Long testFinishTime) {
        this.testFinishTime = testFinishTime;
    }
    
    @Generated
    public void setLastCallActionTime(final Long lastCallActionTime) {
        this.lastCallActionTime = lastCallActionTime;
    }
    
    @Generated
    public void setCallActionCount(final Integer callActionCount) {
        this.callActionCount = callActionCount;
    }
    
    @Generated
    public void setBoughtTime(final Long boughtTime) {
        this.boughtTime = boughtTime;
    }
    
    @Generated
    public void setBoughtGroup(final String boughtGroup) {
        this.boughtGroup = boughtGroup;
    }
    
    @Generated
    public TestDonateEntity() {
    }
    
    @Generated
    public TestDonateEntity(final UUID uuid, final String address, final String buttonType, final String lastGroupName, final String groupName, final Long testStartedTime, final Long untilTime, final Long testFinishTime, final Long lastCallActionTime, final Integer callActionCount, final Long boughtTime, final String boughtGroup) {
        this.uuid = uuid;
        this.address = address;
        this.buttonType = buttonType;
        this.lastGroupName = lastGroupName;
        this.groupName = groupName;
        this.testStartedTime = testStartedTime;
        this.untilTime = untilTime;
        this.testFinishTime = testFinishTime;
        this.lastCallActionTime = lastCallActionTime;
        this.callActionCount = callActionCount;
        this.boughtTime = boughtTime;
        this.boughtGroup = boughtGroup;
    }
    
    @Generated
    @Override
    public String toString() {
        return "TestDonateEntity(uuid=" + String.valueOf(this.getUuid()) + ", address=" + this.getAddress() + ", buttonType=" + this.getButtonType() + ", lastGroupName=" + this.getLastGroupName() + ", groupName=" + this.getGroupName() + ", testStartedTime=" + this.getTestStartedTime() + ", untilTime=" + this.getUntilTime() + ", testFinishTime=" + this.getTestFinishTime() + ", lastCallActionTime=" + this.getLastCallActionTime() + ", callActionCount=" + this.getCallActionCount() + ", boughtTime=" + this.getBoughtTime() + ", boughtGroup=" + this.getBoughtGroup();
    }
}
