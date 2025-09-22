package Repositorio;

import java.lang.reflect.Method;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class InMemoryRepository<T> {
    protected Map<Long, T> data = new HashMap<>();
    protected AtomicLong idGenerator = new AtomicLong();

    public T save(T entity) {
        long id = idGenerator.incrementAndGet();
        try {
            Method setIdMethod = entity.getClass().getMethod("setId", Long.class);
            setIdMethod.invoke(entity, id);
            System.out.println(entity.getClass().getName() + " id: " + id);
        } catch (Exception e) {
            e.printStackTrace();
        }
        data.put(id, entity);
        return entity;
    }

    public Optional<T> findById(Long id) {
        return Optional.ofNullable(data.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(data.values());
    }

    public Optional<T> update(Long id, T updatedEntity) {
        if (!data.containsKey(id)) {
            return Optional.empty();
        }
        try {
            Method setIdMethod = updatedEntity.getClass().getMethod("setId", Long.class);
            setIdMethod.invoke(updatedEntity, id);
            data.put(id, updatedEntity);
            return Optional.of(updatedEntity);
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    public Optional<T> delete(Long id) {
        return Optional.ofNullable(data.remove(id));
    }

    public List<T> findByField(String fieldName, Object value) {
        List<T> results = new ArrayList<>();
        try {
            for (T entity : data.values()) {
                Method getFieldMethod = entity.getClass().getMethod("get" + fieldName.substring(0, 1).toUpperCase() + fieldName.substring(1));
                Object fieldValue = getFieldMethod.invoke(entity);
                if (fieldValue != null && fieldValue.equals(value)) {
                    results.add(entity);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return results;
    }
}
