package ctci.ch03_stacks_queues;

import java.util.LinkedList;

/**
 * CTCI 3.6 — Animal Shelter
 * <p>
 * An animal shelter, which holds only dogs and cats, operates on a strictly
 * "first in, first out" basis. People must adopt either the "oldest" (based on arrival time)
 * of all animals at the shelter, or they can select whether they would prefer a dog or a cat
 * (and will receive the oldest animal of that type).
 */
public class P06_AnimalShelter {

    public abstract static class Animal {
        private int order;
        protected final String name;

        protected Animal(String name) {
            this.name = name;
        }

        public void setOrder(int order) {
            this.order = order;
        }

        public int getOrder() {
            return order;
        }

        public String getName() {
            return name;
        }

        public boolean isOlderThan(Animal other) {
            return this.order < other.getOrder();
        }
    }

    public static class Dog extends Animal {
        public Dog(String name) {
            super(name);
        }
    }

    public static class Cat extends Animal {
        public Cat(String name) {
            super(name);
        }
    }

    /**
     * Separate Queues for Dogs and Cats with Monotonic Timestamp Ordering.
     * <p>
     * Time Complexity: O(1) for enqueue, dequeueAny, dequeueDog, dequeueCat.
     * Space Complexity: O(N) where N is the number of animals in the shelter.
     */
    public static class AnimalQueue {
        private final LinkedList<Dog> dogs = new LinkedList<>();
        private final LinkedList<Cat> cats = new LinkedList<>();
        private int order = 0;

        public void enqueue(Animal a) {
            a.setOrder(order++);
            if (a instanceof Dog dog) {
                dogs.addLast(dog);
            } else if (a instanceof Cat cat) {
                cats.addLast(cat);
            }
        }

        public Animal dequeueAny() {
            if (dogs.isEmpty() && cats.isEmpty()) {
                return null;
            }
            if (dogs.isEmpty()) {
                return dequeueCat();
            }
            if (cats.isEmpty()) {
                return dequeueDog();
            }
            Dog dog = dogs.peek();
            Cat cat = cats.peek();
            return dog.isOlderThan(cat) ? dequeueDog() : dequeueCat();
        }

        public Dog dequeueDog() {
            return dogs.pollFirst();
        }

        public Cat dequeueCat() {
            return cats.pollFirst();
        }

        public int size() {
            return dogs.size() + cats.size();
        }
    }

    public static void main(String[] args) {
        AnimalQueue shelter = new AnimalQueue();
        shelter.enqueue(new Cat("Whiskers"));
        shelter.enqueue(new Dog("Rex"));
        shelter.enqueue(new Cat("Mittens"));
        shelter.enqueue(new Dog("Buddy"));

        System.out.println("dequeueAny: " + shelter.dequeueAny().getName()); // Whiskers
        System.out.println("dequeueDog: " + shelter.dequeueDog().getName()); // Rex
        System.out.println("dequeueCat: " + shelter.dequeueCat().getName()); // Mittens
    }
}
