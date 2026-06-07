package com.example.rainstar.dao;
import java.util.List;

public interface IDataAccess<T> {
    void add(T item);
    void update(T item);
    boolean remove(T item);
    T findByIndex(int id);
    List<T> getAll();
}
