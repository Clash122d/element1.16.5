// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.engine;

import ru.elementcraft.commons.__libraries__.h2.message.DbException;

public final class Setting extends DbObject
{
    private int intValue;
    private String stringValue;
    
    public Setting(final Database database, final int n, final String s) {
        super(database, n, s, 10);
    }
    
    @Override
    public String getSQL(final int n) {
        return this.getName();
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        return sb.append(this.getName());
    }
    
    public void setIntValue(final int intValue) {
        this.intValue = intValue;
    }
    
    public int getIntValue() {
        return this.intValue;
    }
    
    public void setStringValue(final String stringValue) {
        this.stringValue = stringValue;
    }
    
    public String getStringValue() {
        return this.stringValue;
    }
    
    @Override
    public String getCreateSQL() {
        final StringBuilder sb = new StringBuilder("SET ");
        this.getSQL(sb, 0).append(' ');
        if (this.stringValue != null) {
            sb.append(this.stringValue);
        }
        else {
            sb.append(this.intValue);
        }
        return sb.toString();
    }
    
    @Override
    public int getType() {
        return 6;
    }
    
    @Override
    public void removeChildrenAndResources(final SessionLocal sessionLocal) {
        this.database.removeMeta(sessionLocal, this.getId());
        this.invalidate();
    }
    
    @Override
    public void checkRename() {
        throw DbException.getUnsupportedException("RENAME");
    }
}
