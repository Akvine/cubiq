package ru.akvine.cubiq.registry;

import java.util.Map;

/**
 * Абстрактный реестр для доступа к Spring-бинам по типизированному ключу.
 * <p>
 * <p>
 * Spring собирает зарегистрированные бины соответствующего типа в коллекцию,
 * после чего она преобразуется в {@link Map}, где ключ используется для
 * идентификации конкретного бина, а значение представляет собой сам бин.
 * Фасад предоставляет единый механизм получения бина по заданному ключу.
 *
 * @param <K> тип ключа, по которому идентифицируется бин
 * @param <V> тип бинов, доступных через фасад
 **/
public abstract class Registry<K, V> {
    protected final Map<K, V> map;

    protected Registry(Map<K, V> map) {
        this.map = map;
    }

    /**
     * Возвращает бин, соответствующий указанному ключу.
     *
     * @param key ключ для поиска соответствующего бина
     * @return бин, зарегистрированный под указанным ключом
     * @throws IllegalArgumentException если бин с указанным ключом не поддерживается приложением
     **/
    public V get(K key) {
        if (map.containsKey(key)) {
            return map.get(key);
        }

        throw new IllegalArgumentException("Handler with key = [" + key + "] is not supported by app!");
    }
}
