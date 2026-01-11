package com.blockrealm.utilities.database;

import java.sql.Timestamp;
import com.blockrealm.utilities.utils.Group;

public class PlayerData {
    private final String uuid;
    private final String name;
    private final Timestamp firstLogin;
    private final Group group;
    private final Timestamp lastLogin;
    private final int visibilityState;
    private final int level;
    private final int experience;
    private final String language;

    
    private final boolean allowTell;
    private final boolean allowParty;
    private final boolean allowFriend;
    private final boolean bloodEnabled;
    private final boolean autoplayEnabled;
    private final boolean musicEnabled;
    private final String currentHat;
    private final String currentClothes;
    private final String currentCape;
    private final String currentMedal;
    private final String currentParticle;
    private final String currentPet;
    private final String currentPetName;
    private final String currentMorph;
    private final String currentMiniature;

    public PlayerData(String uuid, String name, Timestamp firstLogin, Timestamp lastLogin,
            Group group, int visibilityState, int level, int experience, String language) {
        this(uuid, name, firstLogin, lastLogin, group, visibilityState, level, experience, language, true, true, true,
                true, true, true, null, null, null, null, null, null, null, null, null);
    }

    public PlayerData(String uuid, String name, Timestamp firstLogin, Timestamp lastLogin,
            Group group, int visibilityState, int level, int experience, String language,
            boolean allowTell, boolean allowParty, boolean allowFriend, boolean bloodEnabled, boolean autoplayEnabled,
            boolean musicEnabled) {
        this(uuid, name, firstLogin, lastLogin, group, visibilityState, level, experience, language, allowTell,
                allowParty, allowFriend, bloodEnabled, autoplayEnabled, musicEnabled, null, null, null, null, null,
                null, null, null, null);
    }

    public PlayerData(String uuid, String name, Timestamp firstLogin, Timestamp lastLogin,
            Group group, int visibilityState, int level, int experience, String language,
            boolean allowTell, boolean allowParty, boolean allowFriend, boolean bloodEnabled, boolean autoplayEnabled,
            boolean musicEnabled, String currentHat, String currentClothes, String currentCape, String currentMedal,
            String currentParticle, String currentPet, String currentPetName, String currentMorph,
            String currentMiniature) {
        this.uuid = uuid;
        this.name = name;
        this.firstLogin = firstLogin;
        this.lastLogin = lastLogin;
        this.group = group;
        this.visibilityState = visibilityState;
        this.level = level;
        this.experience = experience;
        this.language = language;
        this.allowTell = allowTell;
        this.allowParty = allowParty;
        this.allowFriend = allowFriend;
        this.bloodEnabled = bloodEnabled;
        this.autoplayEnabled = autoplayEnabled;
        this.musicEnabled = musicEnabled;
        this.currentHat = currentHat;
        this.currentClothes = currentClothes;
        this.currentCape = currentCape;
        this.currentMedal = currentMedal;
        this.currentParticle = currentParticle;
        this.currentPet = currentPet;
        this.currentPetName = currentPetName;
        this.currentMorph = currentMorph;
        this.currentMiniature = currentMiniature;
    }

    public String getUuid() {
        return uuid;
    }

    public String getName() {
        return name;
    }

    public Timestamp getFirstLogin() {
        return firstLogin;
    }

    public Timestamp getLastLogin() {
        return lastLogin;
    }

    public Group getGroup() {
        return group;
    }

    public int getVisibilityState() {
        return visibilityState;
    }

    public int getLevel() {
        return level;
    }

    public int getExperience() {
        return experience;
    }

    public String getLanguage() {
        return language;
    }

    public boolean isAllowTell() {
        return allowTell;
    }

    public boolean isAllowParty() {
        return allowParty;
    }

    public boolean isAllowFriend() {
        return allowFriend;
    }

    public boolean isBloodEnabled() {
        return bloodEnabled;
    }

    public boolean isAutoplayEnabled() {
        return autoplayEnabled;
    }

    public boolean isMusicEnabled() {
        return musicEnabled;
    }

    public String getCurrentHat() {
        return currentHat;
    }

    public String getCurrentClothes() {
        return currentClothes;
    }

    public String getCurrentCape() {
        return currentCape;
    }

    public String getCurrentMedal() {
        return currentMedal;
    }

    public String getCurrentParticle() {
        return currentParticle;
    }

    public String getCurrentPet() {
        return currentPet;
    }

    public String getCurrentPetName() {
        return currentPetName;
    }

    public String getCurrentMorph() {
        return currentMorph;
    }

    public String getCurrentMiniature() {
        return currentMiniature;
    }
}
