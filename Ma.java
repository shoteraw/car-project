public class Ma {
    public static void main(String[] args) {
        Cache<Integer> cache = new Cache<>(3);

        System.out.println("Добавляем элементы: 1, 2, 3");
        cache.add(1);
        cache.add(2);
        cache.add(3);
        System.out.println(cache);

        System.out.println("Добавляем 4 (1 удалится, т.к. кэш размером 3):");
        cache.add(4);
        System.out.println(cache);

        System.out.println("Первый элемент: " + cache.getFirst());
        System.out.println("Последний элемент: " + cache.getLast());

        System.out.println("Элемент по индексу 1: " + cache.getItemByIndex(1));

        System.out.println("Существует ли элемент 2? " + cache.exists(2));
        System.out.println("Удаляем элемент 2: " + cache.remove(2));
        System.out.println("После удаления: " + cache);
    }
}
