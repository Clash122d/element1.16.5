// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.builddata;

import net.skinsrestorer.shadow.jbannotations.ApiStatus;

@ApiStatus.Internal
public class BuildData
{
    public static final String VERSION = "15.0.13";
    public static final String DESCRIPTION = "Ability to restore/change skins on servers!";
    public static final String URL = "https://skinsrestorer.net";
    public static final String COMMIT = "8e4c6e289e04613fea6eae08d1e18d75a27b9427";
    public static final String BRANCH = "unknown";
    public static final String BUILD_TIME = "05 May 2024 18:30:43";
    public static final String CI_NAME = "jenkins";
    public static final String CI_BUILD_NUMBER = "1028";
    public static final String COMMIT_SHORT;
    public static final String[] LOCALES;
    
    private BuildData() {
    }
    
    private static String[] supportedLocales() {
        final String values = "locale.json|locale_bg.json|locale_fi.json|locale_af.json|locale_en_PT.json|locale_pt.json|locale_fil.json|locale_es.json|locale_hi.json|locale_zh_tw.json|locale_ca.json|locale_sk.json|locale_uk.json|locale_fa.json|locale_tr.json|locale_bs.json|locale_ko.json|locale_zh_cn.json|locale_zh_hk.json|locale_az.json|locale_no.json|locale_de.json|locale_br.json|locale_id.json|locale_it.json|locale_lv.json|locale_cs.json|locale_de_AT.json|locale_ja.json|locale_cy.json|locale_hr.json|locale_sr.json|locale_nl.json|locale_pl.json|locale_eo.json|locale_ro.json|locale_ba.json|locale_et.json|locale_de_CH.json|locale_ar.json|locale_vi.json|locale_lol.json|locale_fr.json|locale_tt.json|locale_el.json|locale_da.json|locale_ru.json|locale_hu.json|locale_lt.json|locale_be.json|locale_fo.json|locale_sr_Latn.json|locale_ast.json|locale_sl.json|locale_es_AR.json|locale_sv.json|locale_pt_BR.json|locale_he.json";
        return values.split("\\|");
    }
    
    static {
        COMMIT_SHORT = "8e4c6e289e04613fea6eae08d1e18d75a27b9427".substring(0, 7);
        LOCALES = supportedLocales();
    }
}
