package com.example.rainstar.service;

import com.example.rainstar.beans.Celebrity;
import com.example.rainstar.dao.IDataAccess;
import java.util.ArrayList;
import java.util.List;

public class CelebrityService implements IDataAccess<Celebrity> {
    private List<Celebrity> celebrityList;
    private static CelebrityService manager;

    private CelebrityService() {
        celebrityList = new ArrayList<>();
        initData();
    }

    public static synchronized CelebrityService getManager() {
        if (manager == null) manager = new CelebrityService();
        return manager;
    }

    private void initData() {
        celebrityList.add(new Celebrity("Zendaya", "https://api.dicebear.com/7.x/avataaars/png?seed=Zendaya", 4.9f));
        celebrityList.add(new Celebrity("Cillian Murphy", "https://api.dicebear.com/7.x/avataaars/png?seed=Cillian", 4.8f));
        celebrityList.add(new Celebrity("Margot Robbie", "https://api.dicebear.com/7.x/avataaars/png?seed=Margot", 4.6f));
        celebrityList.add(new Celebrity("Pedro Pascal", "https://api.dicebear.com/7.x/avataaars/png?seed=Pedro", 4.7f));
    }

    @Override public void add(Celebrity item) { celebrityList.add(item); }
    @Override public List<Celebrity> getAll() { return celebrityList; }
    @Override public Celebrity findByIndex(int id) {
        for (Celebrity c : celebrityList) if (c.getCelebrityId() == id) return c;
        return null;
    }
    @Override public void update(Celebrity item) {
        Celebrity c = findByIndex(item.getCelebrityId());
        if (c != null) {
            c.setFullName(item.getFullName());
            c.setStarRating(item.getStarRating());
        }
    }
    @Override public boolean remove(Celebrity item) { return celebrityList.remove(item); }
}
