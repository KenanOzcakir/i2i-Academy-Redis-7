package com.example;

import com.google.gson.Gson;
import redis.clients.jedis.Jedis;

public class App {

    // How many dummy people I want to insert
    private static final int TOTAL = 10000;

    public static void main(String[] args) {

        // Gson is my helper to convert a Person <-> JSON string
        Gson gson = new Gson();

        // I connect to the Redis running in Docker.
        // My Java program runs on my own machine (not inside a container),
        // so here "localhost" is correct - the container maps port 6379 to my machine.
        // try-with-resources makes sure the connection closes automatically at the end.
        try (Jedis jedis = new Jedis("localhost", 6379)) {

            // Quick check that Redis is actually answering
            System.out.println("Connected to Redis. Ping response: " + jedis.ping());

            // ---------- INSERT ----------
            System.out.println("Inserting " + TOTAL + " Person objects...");

            for (int i = 1; i <= TOTAL; i++) {
                // I build a dummy Person. The name is just "Person" + number.
                Person p = new Person(i, "Person" + i, 20 + (i % 50));

                // I turn the Person object into a JSON string, for example:
                // {"id":1,"name":"Person1","age":21}
                String json = gson.toJson(p);

                // I store it in Redis with a unique key like "person:1", "person:2"...
                // The value is the JSON string above.
                jedis.set("person:" + i, json);
            }

            System.out.println("Insertion done.");

            // ---------- RETRIEVE ----------
            System.out.println("Retrieving " + TOTAL + " Person objects back from Redis...");

            int retrievedCount = 0;
            for (int i = 1; i <= TOTAL; i++) {
                // I read the JSON string back using the same key
                String json = jedis.get("person:" + i);

                // I convert the JSON string back into a Person object
                Person p = gson.fromJson(json, Person.class);

                if (p != null) {
                    retrievedCount++;
                }

                // I only print the first 5 so the console doesn't get flooded
                if (i <= 5) {
                    System.out.println("Retrieved -> " + p);
                }
            }

            System.out.println("Total objects retrieved: " + retrievedCount);
            System.out.println("Done! Everything worked.");
        }
    }
}
