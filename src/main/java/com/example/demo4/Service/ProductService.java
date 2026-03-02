package com.example.demo4.Service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.example.demo4.Model.Product;

@Service
public class ProductService {

    private List<Product> list = new ArrayList<>();
    private int autoId = 1;

    public List<Product> getAll() {
        return list;
    }

    public void add(Product p) {
        p.setId(autoId++);
        list.add(p);
    }

    public void delete(int id) {
        list.removeIf(p -> p.getId() == id);
    }

    public Product findById(int id) {
        return list.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void update(Product p) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == p.getId()) {
                list.set(i, p);
                return;
            }
        }
    }
}