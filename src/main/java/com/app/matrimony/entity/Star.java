package com.app.matrimony.entity;

import lombok.Getter;

@Getter
public enum Star {

    I_DONT_KNOW("I Don't Know"),

    ANURADHA("Anuradha(అనురాధ)"),

    ARUDRA("Arudra(ఆర్ద్ర)"),

    ASHLESHA("Ashlesha(ఆశ్లేష)"),

    ASHWINI("Ashwini(అశ్విని)"),

    BHARANI("Bharani(భరణి)"),

    CHITRA("Chitra(చిత్త)"),

    DHANISHTA("Dhanishta(ధనిష్ట)"),

    HASTA("Hasta(హస్త)"),

    JYESHTHA("Jyeshtha(జ్యేష్ట)"),

    KRITTIKA("Krittika(కృత్తిక)"),

    MAGHA("Magha(మఘ)"),

    MRIGASHIRA("Mrigashira(మృగశిర)"),

    MULA("Mula(మూల)"),

    PUNARVASU("Punarvasu(పునర్వసు)"),

    PURVA_ASHADHA("Purva Ashadha(పూర్వాషాఢ)"),

    PURVA_BHADRAPADA("Purva Bhadrapada(పూర్వాభాద్ర)"),

    PURVA_PHALGUNI("Purva Phalguni(పూర్వ ఫల్గుని)"),

    PUSHYA("Pushya(పుష్యమి)"),

    REVATHI("Revathi(రేవతి)"),

    ROHINI("Rohini(రోహిణి)"),

    SHATABHISHA("Shatabhisha(శతభిష)"),

    SHRAVANA("Shravana(శ్రవణ)"),

    SWATI("Swati(స్వాతి)"),

    UTTARA_ASHADHA("Uttara Ashadha(ఉత్తరాషాఢ)"),

    UTTARA_BHADRAPADA("Uttara Bhadrapada(ఉత్తరాభాద్ర)"),

    UTTARA_PHALGUNI("Uttara Phalguni(ఉత్తర ఫల్గుని)"),

    VISHAKHA("Vishakha(విశాఖ)");

    private final String displayName;

    Star(String displayName) {
        this.displayName = displayName;
    }
}