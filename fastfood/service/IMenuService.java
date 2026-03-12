package fastfood.service;

import fastfood.model.MenuItem;

public interface IMenuService {
    void create(MenuItem item);
    void update(String id,MenuItem updateItem);
    void delete(String id);
    void displayAll();
}
