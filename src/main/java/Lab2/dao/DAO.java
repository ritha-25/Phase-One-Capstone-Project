package Lab2.dao;

import java.util.List;

public interface DAO<T> {

    boolean create(T t);

    boolean update(T t);

    boolean delete(String id);

    T getById(String id);

    List<T> getAll();
}