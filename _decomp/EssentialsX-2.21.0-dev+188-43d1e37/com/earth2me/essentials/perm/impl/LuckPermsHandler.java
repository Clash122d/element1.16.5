// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.perm.impl;

import net.luckperms.api.context.ImmutableContextSet;
import net.luckperms.api.context.ContextSet;
import java.util.Iterator;
import net.luckperms.api.context.ContextConsumer;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.Bukkit;
import net.luckperms.api.context.ContextCalculator;
import java.util.function.Supplier;
import com.earth2me.essentials.User;
import java.util.function.Function;
import com.earth2me.essentials.Essentials;
import net.luckperms.api.LuckPerms;

public class LuckPermsHandler extends ModernVaultHandler
{
    private LuckPerms luckPerms;
    private Essentials ess;
    private CombinedCalculator calculator;
    
    @Override
    public void registerContext(final String context, final Function<User, Iterable<String>> calculator, final Supplier<Iterable<String>> suggestions) {
        if (this.calculator == null) {
            this.calculator = new CombinedCalculator();
            this.luckPerms.getContextManager().registerCalculator((ContextCalculator)this.calculator);
        }
        this.calculator.calculators.add(new Calculator(context, (Function)calculator, (Supplier)suggestions));
    }
    
    @Override
    public void unregisterContexts() {
        if (this.calculator != null) {
            this.luckPerms.getContextManager().unregisterCalculator((ContextCalculator)this.calculator);
            this.calculator = null;
        }
    }
    
    @Override
    public boolean tryProvider(final Essentials ess) {
        final RegisteredServiceProvider<LuckPerms> provider = (RegisteredServiceProvider<LuckPerms>)Bukkit.getServicesManager().getRegistration((Class)LuckPerms.class);
        if (provider != null) {
            this.luckPerms = (LuckPerms)provider.getProvider();
            this.ess = ess;
        }
        return this.luckPerms != null && super.tryProvider(ess);
    }
    
    private static final class Calculator
    {
        private final String id;
        private final Function<User, Iterable<String>> function;
        private final Supplier<Iterable<String>> suggestions;
        
        private Calculator(final String id, final Function<User, Iterable<String>> function, final Supplier<Iterable<String>> suggestions) {
            this.id = id;
            this.function = function;
            this.suggestions = suggestions;
        }
    }
    
    private class CombinedCalculator implements ContextCalculator<Player>
    {
        private final Set<Calculator> calculators;
        
        private CombinedCalculator() {
            this.calculators = new HashSet<Calculator>();
        }
        
        public void calculate(final Player target, final ContextConsumer consumer) {
            if (!LuckPermsHandler.this.ess.getUsers().getAllUserUUIDs().contains(target.getUniqueId())) {
                return;
            }
            final User user = LuckPermsHandler.this.ess.getUsers().loadUncachedUser(target.getUniqueId());
            if (user == null) {
                return;
            }
            for (final Calculator calculator : this.calculators) {
                calculator.function.apply(user).forEach(value -> consumer.accept(calculator.id, value));
            }
        }
        
        public ContextSet estimatePotentialContexts() {
            final ImmutableContextSet.Builder builder = ImmutableContextSet.builder();
            for (final Calculator calculator : this.calculators) {
                calculator.suggestions.get().forEach(value -> builder.add(calculator.id, value));
            }
            return (ContextSet)builder.build();
        }
    }
}
