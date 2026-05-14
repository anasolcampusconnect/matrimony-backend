package com.app.matrimony.entity;

import lombok.Getter;

@Getter
public enum Raasi {

    I_DONT_KNOW("I Don't Know"),

    DHANU("Dhanu(ధనుస్సు)"),

    KANYA("Kanya(కన్య)"),

    KARKA("Karka(కార్కాటకం)"),

    KUMBHA("Kumbha(కుంభం)"),

    MAKARA("Makara(మకరం)"),

    MEENA("Meena(మీనం)"),

    MESHA("Mesha(మేషం)"),

    MITHUNA("Mithuna(మిధునం)"),

    SIMHA("Simha(సింహం)"),

    TULA("Tula(తులా)"),

    VRISHABHA("Vrishabha(వృషభం)"),

    VRISHCHIKA("Vrishchika(వృశ్చికం)");

    private final String displayName;

    Raasi(String displayName) {
        this.displayName = displayName;
    }
}