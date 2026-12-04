package com.hitms.lms;

import java.util.HashMap;
import java.util.Map;

public class LibraryService {

    private Map<String, String> members = new HashMap<>();

    public void addMember(String id, String name) {
        members.put(id, name);
    }

    public String findMemberById(String memberId) {
        return members.get(memberId);
    }
}