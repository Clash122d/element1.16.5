// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

import java.util.Iterator;
import me.yic.xc_libs.redis.jedis.params.IParams;
import java.util.Collection;
import me.yic.xc_libs.redis.jedis.args.RawableFactory;
import me.yic.xc_libs.redis.jedis.commands.ProtocolCommand;
import java.util.ArrayList;
import me.yic.xc_libs.redis.jedis.args.Rawable;

public class CommandArguments implements Iterable<Rawable>
{
    private final ArrayList<Rawable> args;
    private boolean blocking;
    
    private CommandArguments() {
        throw new InstantiationError();
    }
    
    public CommandArguments(final ProtocolCommand command) {
        (this.args = new ArrayList<Rawable>()).add(command);
    }
    
    public ProtocolCommand getCommand() {
        return this.args.get(0);
    }
    
    public CommandArguments add(final Object arg) {
        if (arg instanceof Rawable) {
            this.args.add((Rawable)arg);
        }
        else if (arg instanceof byte[]) {
            this.args.add(RawableFactory.from((byte[])arg));
        }
        else if (arg instanceof String) {
            this.args.add(RawableFactory.from((String)arg));
        }
        else if (arg instanceof Boolean) {
            this.args.add(RawableFactory.from(Integer.toString((int)(((boolean)arg) ? 1 : 0))));
        }
        else {
            if (arg == null) {
                throw new IllegalArgumentException("null is not a valid argument.");
            }
            this.args.add(RawableFactory.from(String.valueOf(arg)));
        }
        return this;
    }
    
    public CommandArguments addObjects(final Object... args) {
        for (final Object arg : args) {
            this.add(arg);
        }
        return this;
    }
    
    public CommandArguments addObjects(final Collection args) {
        args.forEach(arg -> this.add(arg));
        return this;
    }
    
    @Deprecated
    public CommandArguments addObjects(final int[] ints) {
        for (final int i : ints) {
            this.add(i);
        }
        return this;
    }
    
    public CommandArguments key(final Object key) {
        if (key instanceof Rawable) {
            final Rawable raw = (Rawable)key;
            this.processKey(raw.getRaw());
            this.args.add(raw);
        }
        else if (key instanceof byte[]) {
            final byte[] raw2 = (byte[])key;
            this.processKey(raw2);
            this.args.add(RawableFactory.from(raw2));
        }
        else {
            if (!(key instanceof String)) {
                throw new IllegalArgumentException("\"" + key.toString() + "\" is not a valid argument.");
            }
            final String raw3 = (String)key;
            this.processKey(raw3);
            this.args.add(RawableFactory.from(raw3));
        }
        return this;
    }
    
    public final CommandArguments keys(final Object... keys) {
        for (final Object key : keys) {
            this.key(key);
        }
        return this;
    }
    
    public final CommandArguments addParams(final IParams params) {
        params.addParams(this);
        return this;
    }
    
    protected CommandArguments processKey(final byte[] key) {
        return this;
    }
    
    protected final CommandArguments processKeys(final byte[]... keys) {
        for (final byte[] key : keys) {
            this.processKey(key);
        }
        return this;
    }
    
    protected CommandArguments processKey(final String key) {
        return this;
    }
    
    protected final CommandArguments processKeys(final String... keys) {
        for (final String key : keys) {
            this.processKey(key);
        }
        return this;
    }
    
    public int size() {
        return this.args.size();
    }
    
    @Override
    public Iterator<Rawable> iterator() {
        return this.args.iterator();
    }
    
    public boolean isBlocking() {
        return this.blocking;
    }
    
    public CommandArguments blocking() {
        this.blocking = true;
        return this;
    }
}
