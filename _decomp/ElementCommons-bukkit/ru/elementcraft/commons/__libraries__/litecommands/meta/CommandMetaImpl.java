// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.meta;

import java.util.function.Function;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Collection;
import java.util.Arrays;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.litecommands.command.amount.AmountValidator;
import java.util.Set;

class CommandMetaImpl extends MetaData implements CommandMeta
{
    private final Set<String> permissions;
    private final Set<String> excludedPermissions;
    private AmountValidator amountValidator;
    
    CommandMetaImpl() {
        this.permissions = new HashSet<String>();
        this.excludedPermissions = new HashSet<String>();
        this.amountValidator = AmountValidator.NONE;
    }
    
    @Override
    public CommandMetaImpl addPermission(final String... permissions) {
        this.permissions.addAll(Arrays.asList(permissions));
        return this;
    }
    
    @Override
    public CommandMetaImpl addPermission(final Collection<String> permissions) {
        this.permissions.addAll(permissions);
        return this;
    }
    
    @Override
    public CommandMetaImpl removePermission(final String... permissions) {
        final List<String> list = Arrays.asList(permissions);
        final Set<String> permissions2 = this.permissions;
        Objects.requireNonNull(permissions2);
        list.forEach(permissions2::remove);
        return this;
    }
    
    @Override
    public CommandMetaImpl removePermission(final Collection<String> permissions) {
        this.permissions.removeAll(permissions);
        return this;
    }
    
    @Override
    public CommandMetaImpl clearPermissions() {
        this.permissions.clear();
        return this;
    }
    
    @Override
    public Collection<String> getPermissions() {
        return (Collection<String>)Collections.unmodifiableSet((Set<?>)this.permissions);
    }
    
    @Override
    public CommandMetaImpl addExcludedPermission(final String... permissions) {
        this.excludedPermissions.addAll(Arrays.asList(permissions));
        return this;
    }
    
    @Override
    public CommandMetaImpl addExcludedPermission(final Collection<String> permissions) {
        this.excludedPermissions.addAll(permissions);
        return this;
    }
    
    @Override
    public CommandMetaImpl removeExcludedPermission(final String... permissions) {
        final List<String> list = Arrays.asList(permissions);
        final Set<String> excludedPermissions = this.excludedPermissions;
        Objects.requireNonNull(excludedPermissions);
        list.forEach(excludedPermissions::remove);
        return this;
    }
    
    @Override
    public CommandMetaImpl removeExcludedPermission(final Collection<String> permissions) {
        this.excludedPermissions.removeAll(permissions);
        return this;
    }
    
    @Override
    public CommandMetaImpl clearExcludedPermissions() {
        this.excludedPermissions.clear();
        return this;
    }
    
    @Override
    public Collection<String> getExcludedPermissions() {
        return (Collection<String>)Collections.unmodifiableSet((Set<?>)this.excludedPermissions);
    }
    
    @Override
    public CommandMetaImpl setAmountValidator(final AmountValidator validator) {
        this.amountValidator = validator;
        return this;
    }
    
    @Override
    public CommandMetaImpl applyAmountValidator(final Function<AmountValidator, AmountValidator> edit) {
        this.amountValidator = edit.apply(this.amountValidator);
        return this;
    }
    
    @Override
    public AmountValidator getAmountValidator() {
        return this.amountValidator;
    }
    
    @Override
    public <T> CommandMetaImpl set(final MetaKey<T> key, final T value) {
        super.set(key, value);
        return this;
    }
    
    @Override
    public CommandMetaImpl apply(final Meta meta) {
        super.apply(meta);
        return this;
    }
    
    @Override
    public CommandMetaImpl applyCommandMeta(final CommandMeta meta) {
        this.amountValidator = this.amountValidator.and(meta.getAmountValidator());
        this.permissions.addAll(meta.getPermissions());
        this.excludedPermissions.addAll(meta.getExcludedPermissions());
        this.apply(meta);
        return this;
    }
}
