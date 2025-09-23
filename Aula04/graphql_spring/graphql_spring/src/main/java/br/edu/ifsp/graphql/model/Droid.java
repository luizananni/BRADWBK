package br.edu.ifsp.graphql.model;

import java.util.ArrayList;
import java.util.List;

public class Droid implements Character {
    private String id;
    private String name;
    private List<Character> friends;
    private List<Episode> appearsIn;
    private String primaryFunction;

    public Droid() {
        this.friends = new ArrayList<>();
        this.appearsIn = new ArrayList<>();
    }

    @Override
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Override
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public List<Character> getFriends() {
        return friends;
    }

    public void setFriends(List<Character> friends) {
        this.friends = friends;
    }

    @Override
    public List<Episode> getAppearsIn() {
        return appearsIn;
    }

    public void setAppearsIn(List<Episode> appearsIn) {
        this.appearsIn = appearsIn;
    }

    public String getPrimaryFunction() {
        return primaryFunction;
    }

    public void setPrimaryFunction(String primaryFunction) {
        this.primaryFunction = primaryFunction;
    }
}