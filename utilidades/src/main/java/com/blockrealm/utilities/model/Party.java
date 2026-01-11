package com.blockrealm.utilities.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class Party {

    private UUID leader;
    private final List<UUID> members;
    private boolean publicParty;

    public Party(UUID leader) {
        this.leader = leader;
        this.members = new ArrayList<>();
        this.members.add(leader);
        this.publicParty = false;
    }

    public UUID getLeader() {
        return leader;
    }

    public void setLeader(UUID leader) {
        this.leader = leader;
    }

    public List<UUID> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public void addMember(UUID member) {
        if (!members.contains(member)) {
            members.add(member);
        }
    }

    public void removeMember(UUID member) {
        members.remove(member);
    }

    public boolean isPublic() {
        return publicParty;
    }

    public void setPublic(boolean publicParty) {
        this.publicParty = publicParty;
    }

    public boolean isMember(UUID uuid) {
        return members.contains(uuid);
    }
}
