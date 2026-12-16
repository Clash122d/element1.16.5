// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.command.dml;

import ru.elementcraft.commons.__libraries__.h2.engine.DbObject;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.h2.value.ValueVarchar;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.mvstore.db.Store;
import ru.elementcraft.commons.__libraries__.h2.engine.Database;
import java.util.TreeMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.h2.expression.ExpressionColumn;
import ru.elementcraft.commons.__libraries__.h2.table.Column;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;
import ru.elementcraft.commons.__libraries__.h2.expression.Expression;
import ru.elementcraft.commons.__libraries__.h2.result.ResultInterface;
import ru.elementcraft.commons.__libraries__.h2.engine.SessionLocal;
import ru.elementcraft.commons.__libraries__.h2.result.LocalResult;
import ru.elementcraft.commons.__libraries__.h2.command.Prepared;

public class Explain extends Prepared
{
    private Prepared command;
    private LocalResult result;
    private boolean executeCommand;
    
    public Explain(final SessionLocal sessionLocal) {
        super(sessionLocal);
    }
    
    public void setCommand(final Prepared command) {
        this.command = command;
    }
    
    public Prepared getCommand() {
        return this.command;
    }
    
    @Override
    public void prepare() {
        this.command.prepare();
    }
    
    public void setExecuteCommand(final boolean executeCommand) {
        this.executeCommand = executeCommand;
    }
    
    @Override
    public ResultInterface queryMeta() {
        return this.query(-1L);
    }
    
    @Override
    protected void checkParameters() {
        if (this.executeCommand) {
            super.checkParameters();
        }
    }
    
    @Override
    public ResultInterface query(final long n) {
        final Database database = this.session.getDatabase();
        this.result = new LocalResult(this.session, new Expression[] { new ExpressionColumn(database, new Column("PLAN", TypeInfo.TYPE_VARCHAR)) }, 1, 1);
        final int n2 = 8;
        if (n >= 0L) {
            String str;
            if (this.executeCommand) {
                Store store = null;
                if (database.isPersistent()) {
                    store = database.getStore();
                    store.statisticsStart();
                }
                if (this.command.isQuery()) {
                    this.command.query(n);
                }
                else {
                    this.command.update();
                }
                str = this.command.getPlanSQL(n2);
                Map<String, Integer> statisticsEnd = null;
                if (store != null) {
                    statisticsEnd = store.statisticsEnd();
                }
                if (statisticsEnd != null) {
                    int i = 0;
                    final Iterator<Map.Entry<String, Integer>> iterator = statisticsEnd.entrySet().iterator();
                    while (iterator.hasNext()) {
                        i += ((Map.Entry<K, Integer>)iterator.next()).getValue();
                    }
                    if (i > 0) {
                        final TreeMap treeMap = new TreeMap(statisticsEnd);
                        final StringBuilder sb = new StringBuilder();
                        if (treeMap.size() > 1) {
                            sb.append("total: ").append(i).append('\n');
                        }
                        for (final Map.Entry entry : treeMap.entrySet()) {
                            final int intValue = (int)entry.getValue();
                            final int j = (int)(100L * intValue / i);
                            sb.append((String)entry.getKey()).append(": ").append(intValue);
                            if (treeMap.size() > 1) {
                                sb.append(" (").append(j).append("%)");
                            }
                            sb.append('\n');
                        }
                        str = str + "\n/*\n" + sb.toString() + "*/";
                    }
                }
            }
            else {
                str = this.command.getPlanSQL(n2);
            }
            this.add(str);
        }
        this.result.done();
        return this.result;
    }
    
    private void add(final String s) {
        this.result.addRow(ValueVarchar.get(s));
    }
    
    @Override
    public boolean isQuery() {
        return true;
    }
    
    @Override
    public boolean isTransactional() {
        return true;
    }
    
    @Override
    public boolean isReadOnly() {
        return this.command.isReadOnly();
    }
    
    @Override
    public int getType() {
        return this.executeCommand ? 86 : 60;
    }
    
    @Override
    public void collectDependencies(final HashSet<DbObject> set) {
        this.command.collectDependencies(set);
    }
}
