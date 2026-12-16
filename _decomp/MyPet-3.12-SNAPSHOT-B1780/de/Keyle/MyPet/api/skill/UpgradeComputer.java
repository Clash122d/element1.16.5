// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.skill;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import de.Keyle.MyPet.api.skill.modifier.UpgradeModifier;
import java.util.List;

public class UpgradeComputer<T>
{
    List<UpgradeModifier<T>> upgrades;
    List<UpgradeCallback<T>> callbacks;
    T currentValue;
    T baseValue;
    
    public UpgradeComputer(final T baseValue) {
        this.upgrades = new LinkedList<UpgradeModifier<T>>();
        this.callbacks = new LinkedList<UpgradeCallback<T>>();
        this.baseValue = baseValue;
        this.currentValue = this.baseValue;
    }
    
    public T getValue() {
        return this.currentValue;
    }
    
    public void addUpgrade(final UpgradeModifier<T> upgrade) {
        if (upgrade != null) {
            this.currentValue = upgrade.modify(this.currentValue);
            this.upgrades.add(upgrade);
            if (this.callbacks.size() > 0) {
                for (final UpgradeCallback<T> callback : this.callbacks) {
                    callback.run(this.currentValue, CallbackReason.Add);
                }
            }
        }
    }
    
    public void addUpgrades(final Collection<UpgradeModifier<T>> upgrades) {
        if (upgrades != null && upgrades.size() > 0) {
            for (final UpgradeModifier<T> upgrade : upgrades) {
                this.currentValue = upgrade.modify(this.currentValue);
                this.upgrades.add(upgrade);
            }
            if (this.callbacks.size() > 0) {
                for (final UpgradeCallback<T> callback : this.callbacks) {
                    callback.run(this.currentValue, CallbackReason.Add);
                }
            }
        }
    }
    
    public void removeUpgrade(final UpgradeModifier<T> upgrade) {
        if (upgrade != null) {
            final int last = this.upgrades.lastIndexOf(upgrade);
            this.upgrades.remove(last);
            this.currentValue = this.baseValue;
            for (final UpgradeModifier<T> u : this.upgrades) {
                this.currentValue = u.modify(this.currentValue);
            }
            if (this.callbacks.size() > 0) {
                for (final UpgradeCallback<T> callback : this.callbacks) {
                    callback.run(this.currentValue, CallbackReason.Remove);
                }
            }
        }
    }
    
    public void removeUpgrades(final Collection<UpgradeModifier<T>> upgrades) {
        if (upgrades != null && upgrades.size() > 0) {
            for (final UpgradeModifier<T> upgrade : upgrades) {
                final int last = this.upgrades.lastIndexOf(upgrade);
                this.upgrades.remove(last);
            }
            this.currentValue = this.baseValue;
            for (final UpgradeModifier<T> u : this.upgrades) {
                this.currentValue = u.modify(this.currentValue);
            }
            if (this.callbacks.size() > 0) {
                for (final UpgradeCallback<T> callback : this.callbacks) {
                    callback.run(this.currentValue, CallbackReason.Remove);
                }
            }
        }
    }
    
    public void removeAllUpgrades() {
        this.upgrades.clear();
        this.currentValue = this.baseValue;
        if (this.callbacks != null) {
            for (final UpgradeCallback<T> callback : this.callbacks) {
                callback.run(this.currentValue, CallbackReason.Remove);
            }
        }
    }
    
    public void addCallback(final UpgradeCallback<T> callback) {
        this.callbacks.add(callback);
    }
    
    public void removeCallback(final UpgradeCallback<T> callback) {
        this.callbacks.remove(callback);
    }
    
    @Override
    public String toString() {
        return "" + this.currentValue;
    }
    
    public enum CallbackReason
    {
        Add, 
        Remove;
    }
    
    public interface UpgradeCallback<T>
    {
        void run(final T p0, final CallbackReason p1);
    }
}
